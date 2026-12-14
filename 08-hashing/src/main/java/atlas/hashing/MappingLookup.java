package atlas.hashing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Separate chaining for learning, not a replacement for java.util.HashMap. */
public final class MappingLookup {
    private MappingLookup() { }

    /** Presence and value are separate because a stored value may be null. */
    public record Lookup<V>(boolean present, V value) { }
    public record Entry<K, V>(K key, V value) { }
    public record State<K, V>(int capacity, int size, List<List<Entry<K, V>>> buckets) {
        public State {
            List<List<Entry<K, V>>> copy = new ArrayList<>();
            for (List<Entry<K, V>> bucket : buckets) copy.add(List.copyOf(bucket));
            buckets = List.copyOf(copy);
        }
    }

    /** A linear-scan mapping baseline. Keys must keep stable equality. */
    public static final class LinearMap<K, V> {
        private final List<Entry<K, V>> entries = new ArrayList<>();
        public int size() { return entries.size(); }
        public Lookup<V> get(K key) {
            for (Entry<K, V> entry : entries)
                if (Objects.equals(key, entry.key())) return new Lookup<>(true, entry.value());
            return new Lookup<>(false, null);
        }
        public Lookup<V> put(K key, V value) {
            for (int i = 0; i < entries.size(); i++) {
                Entry<K, V> old = entries.get(i);
                if (Objects.equals(key, old.key())) {
                    entries.set(i, new Entry<>(old.key(), value));
                    return new Lookup<>(true, old.value());
                }
            }
            entries.add(new Entry<>(key, value));
            return new Lookup<>(false, null);
        }
        public Lookup<V> remove(K key) {
            for (int i = 0; i < entries.size(); i++) {
                Entry<K, V> old = entries.get(i);
                if (Objects.equals(key, old.key())) {
                    entries.remove(i);
                    return new Lookup<>(true, old.value());
                }
            }
            return new Lookup<>(false, null);
        }
    }

    /**
     * Null keys and values allowed. No iteration-order or synchronization promise.
     * Snapshots detach structure, not the caller's key/value objects.
     * Keys need stable equals/hashCode with equal keys having equal hashes.
     */
    public static final class ChainedMap<K, V> {
        public static final int MAX_CAPACITY = 1 << 20;
        private static final class Node<K, V> {
            final int hash;
            final K key;
            V value;
            Node<K, V> next;
            Node(int hash, K key, V value, Node<K, V> next) {
                this.hash = hash; this.key = key; this.value = value; this.next = next;
            }
        }
        private Node<K, V>[] table;
        private int size;
        private int threshold;

        public ChainedMap() { this(4); }
        @SuppressWarnings("unchecked")
        public ChainedMap(int requestedCapacity) {
            if (requestedCapacity < 1 || requestedCapacity > MAX_CAPACITY)
                throw new IllegalArgumentException("capacity must be between 1 and " + MAX_CAPACITY);
            int capacity = 1;
            while (capacity < requestedCapacity) capacity <<= 1;
            table = (Node<K, V>[]) new Node<?, ?>[capacity];
            threshold = limit(capacity);
        }
        private static int limit(int capacity) {
            return capacity == MAX_CAPACITY ? Integer.MAX_VALUE : Math.max(1, capacity - capacity / 4);
        }
        private static int hash(Object key) {
            int h = key == null ? 0 : key.hashCode();
            return h ^ (h >>> 16);
        }
        private static int index(int hash, int capacity) { return hash & (capacity - 1); }
        public int size() { return size; }
        public int capacity() { return table.length; }
        public Lookup<V> get(K key) {
            int h = hash(key);
            for (Node<K, V> n = table[index(h, table.length)]; n != null; n = n.next)
                if (n.hash == h && Objects.equals(key, n.key)) return new Lookup<>(true, n.value);
            return new Lookup<>(false, null);
        }
        public boolean containsKey(K key) { return get(key).present(); }
        public Lookup<V> put(K key, V value) {
            int h = hash(key);
            int bucket = index(h, table.length);
            for (Node<K, V> n = table[bucket]; n != null; n = n.next) {
                if (n.hash == h && Objects.equals(key, n.key)) {
                    V previous = n.value;
                    n.value = value;
                    return new Lookup<>(true, previous);
                }
            }
            if (size == Integer.MAX_VALUE) throw new IllegalStateException("mapping count exhausted");
            // Allocate the new node before changing the current structure.
            Node<K, V> added = new Node<>(h, key, value, null);
            if (size >= threshold) grow();
            bucket = index(h, table.length);
            added.next = table[bucket];
            table[bucket] = added;
            size++;
            return new Lookup<>(false, null);
        }
        @SuppressWarnings("unchecked")
        private void grow() {
            if (table.length == MAX_CAPACITY) return;
            Node<K, V>[] larger = (Node<K, V>[]) new Node<?, ?>[table.length << 1];
            // Cached hashes avoid calling user code while moving links.
            for (Node<K, V> first : table) {
                Node<K, V> n = first;
                while (n != null) {
                    Node<K, V> next = n.next;
                    int bucket = index(n.hash, larger.length);
                    n.next = larger[bucket];
                    larger[bucket] = n;
                    n = next;
                }
            }
            table = larger;
            threshold = limit(table.length);
        }
        public Lookup<V> remove(K key) {
            int h = hash(key);
            int bucket = index(h, table.length);
            Node<K, V> previous = null;
            for (Node<K, V> n = table[bucket]; n != null; n = n.next) {
                if (n.hash == h && Objects.equals(key, n.key)) {
                    if (previous == null) table[bucket] = n.next;
                    else previous.next = n.next;
                    n.next = null;
                    size--;
                    return new Lookup<>(true, n.value);
                }
                previous = n;
            }
            return new Lookup<>(false, null);
        }
        public State<K, V> snapshot() {
            List<List<Entry<K, V>>> buckets = new ArrayList<>();
            for (Node<K, V> first : table) {
                List<Entry<K, V>> bucket = new ArrayList<>();
                for (Node<K, V> n = first; n != null; n = n.next)
                    bucket.add(new Entry<>(n.key, n.value));
                buckets.add(bucket);
            }
            return new State<>(table.length, size, buckets);
        }
        /** Linear traversal plus pairwise equality checks, not a normal map operation. */
        public boolean invariantHolds() {
            List<Node<K, V>> all = new ArrayList<>();
            for (int i = 0; i < table.length; i++) {
                for (Node<K, V> n = table[i]; n != null; n = n.next) {
                    if (all.size() >= size || index(n.hash, table.length) != i || hash(n.key) != n.hash)
                        return false;
                    for (Node<K, V> old : all) if (Objects.equals(old.key, n.key)) return false;
                    all.add(n);
                }
            }
            return all.size() == size && (table.length & (table.length - 1)) == 0;
        }
    }

    public enum Action { PUT, GET, REMOVE }
    public record Operation(Action action, String key, Integer value) {
        public Operation { Objects.requireNonNull(action, "action"); }
    }
    public record Step(Operation operation, Lookup<Integer> result, State<String, Integer> after) { }

    /** Owns the map. Bounded count does not bound the cost of each whole-map snapshot. */
    public static List<Step> trace(List<Operation> operations) {
        Objects.requireNonNull(operations, "operations");
        if (operations.size() > 48) throw new IllegalArgumentException("at most 48 operations");
        List<Operation> commands = List.copyOf(operations);
        ChainedMap<String, Integer> map = new ChainedMap<>();
        List<Step> result = new ArrayList<>();
        for (Operation op : commands) {
            Lookup<Integer> answer = switch (op.action()) {
                case PUT -> map.put(op.key(), op.value());
                case GET -> map.get(op.key());
                case REMOVE -> map.remove(op.key());
            };
            result.add(new Step(op, answer, map.snapshot()));
        }
        return List.copyOf(result);
    }
}
