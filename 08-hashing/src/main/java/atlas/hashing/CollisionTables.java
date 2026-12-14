package atlas.hashing;

/** Two collision policies with the same signed-int key/value contract. */
public final class CollisionTables {
    private CollisionTables() { }
    public static final int MAX_CAPACITY = 1 << 20;
    public record Lookup(boolean present, int value) { }
    public interface IntMap {
        int size();
        Lookup get(int key);
        Lookup put(int key, int value);
        Lookup remove(int key);
    }
    private static final Lookup ABSENT = new Lookup(false, 0);
    private static int capacity(int requested) {
        if (requested < 2 || requested > MAX_CAPACITY)
            throw new IllegalArgumentException("capacity out of range");
        int n = 2;
        while (n < requested) n <<= 1;
        return n;
    }
    // Deliberately simple: collisions are visible, not concealed by a mixer.
    private static int home(int key, int capacity) { return key & (capacity - 1); }

    public static final class Chained implements IntMap {
        private static final class Node {
            final int key;
            int value;
            Node next;
            Node(int key, int value, Node next) {
                this.key = key; this.value = value; this.next = next;
            }
        }
        private Node[] buckets;
        private int size;
        public Chained() { this(4); }
        public Chained(int requestedCapacity) { buckets = new Node[CollisionTables.capacity(requestedCapacity)]; }
        public int size() { return size; }
        public int capacity() { return buckets.length; }
        public Lookup get(int key) {
            for (Node n = buckets[home(key, buckets.length)]; n != null; n = n.next)
                if (n.key == key) return new Lookup(true, n.value);
            return ABSENT;
        }
        public Lookup put(int key, int value) {
            int at = home(key, buckets.length);
            for (Node n = buckets[at]; n != null; n = n.next) {
                if (n.key == key) {
                    int old = n.value; n.value = value;
                    return new Lookup(true, old);
                }
            }
            Node added = new Node(key, value, null);
            if (size >= buckets.length && buckets.length < MAX_CAPACITY) grow();
            if (size == Integer.MAX_VALUE) throw new IllegalStateException("size exhausted");
            at = home(key, buckets.length);
            added.next = buckets[at]; buckets[at] = added; size++;
            return ABSENT;
        }
        private void grow() {
            Node[] larger = new Node[buckets.length << 1];
            for (Node first : buckets) {
                Node n = first;
                while (n != null) {
                    Node next = n.next;
                    int at = home(n.key, larger.length);
                    n.next = larger[at]; larger[at] = n; n = next;
                }
            }
            buckets = larger;
        }
        public Lookup remove(int key) {
            int at = home(key, buckets.length);
            Node previous = null;
            for (Node n = buckets[at]; n != null; n = n.next) {
                if (n.key == key) {
                    if (previous == null) buckets[at] = n.next;
                    else previous.next = n.next;
                    size--; return new Lookup(true, n.value);
                }
                previous = n;
            }
            return ABSENT;
        }
        public int[] chainLengths() {
            int[] lengths = new int[buckets.length];
            for (int i = 0; i < buckets.length; i++)
                for (Node n = buckets[i]; n != null; n = n.next) lengths[i]++;
            return lengths;
        }
    }

    public static final class LinearProbing implements IntMap {
        private static final byte EMPTY = 0, LIVE = 1, DELETED = 2;
        private int[] keys, values;
        private byte[] states;
        private int size, used;
        public LinearProbing() { this(4); }
        public LinearProbing(int requestedCapacity) { allocate(CollisionTables.capacity(requestedCapacity)); }
        private void allocate(int n) { keys = new int[n]; values = new int[n]; states = new byte[n]; }
        public int size() { return size; }
        public int capacity() { return keys.length; }
        public int tombstones() { return used - size; }
        private int find(int key) {
            int at = home(key, keys.length);
            for (int seen = 0; seen < keys.length; seen++, at = (at + 1) & (keys.length - 1)) {
                if (states[at] == EMPTY) return -1;
                if (states[at] == LIVE && keys[at] == key) return at;
            }
            return -1;
        }
        public Lookup get(int key) {
            int at = find(key);
            return at == -1 ? ABSENT : new Lookup(true, values[at]);
        }
        public Lookup put(int key, int value) {
            int oldAt = find(key);
            if (oldAt != -1) {
                int old = values[oldAt]; values[oldAt] = value;
                return new Lookup(true, old);
            }
            if (size >= keys.length / 2) {
                if (keys.length == MAX_CAPACITY)
                    throw new IllegalStateException("teaching capacity limit reached");
                rehash(keys.length << 1);
            } else if (used >= keys.length - keys.length / 4) {
                // Distinct live/used thresholds leave room after tombstone cleanup.
                rehash(keys.length);
            }
            insertAbsent(key, value);
            return ABSENT;
        }
        private void insertAbsent(int key, int value) {
            int at = home(key, keys.length), firstDeleted = -1;
            for (int seen = 0; seen < keys.length; seen++, at = (at + 1) & (keys.length - 1)) {
                if (states[at] == DELETED && firstDeleted == -1) firstDeleted = at;
                if (states[at] == EMPTY) {
                    int target = firstDeleted == -1 ? at : firstDeleted;
                    if (states[target] == EMPTY) used++;
                    states[target] = LIVE; keys[target] = key; values[target] = value; size++;
                    return;
                }
            }
            throw new IllegalStateException("no terminating empty slot");
        }
        private void rehash(int n) {
            int[] oldKeys = keys, oldValues = values;
            byte[] oldStates = states;
            // Allocate every new array before publishing any replacement.
            int[] newKeys = new int[n], newValues = new int[n];
            byte[] newStates = new byte[n];
            keys = newKeys; values = newValues; states = newStates; size = 0; used = 0;
            for (int i = 0; i < oldKeys.length; i++)
                if (oldStates[i] == LIVE) insertAbsent(oldKeys[i], oldValues[i]);
        }
        public Lookup remove(int key) {
            int at = find(key);
            if (at == -1) return ABSENT;
            int old = values[at]; states[at] = DELETED; size--;
            return new Lookup(true, old);
        }
        public String[] slots() {
            String[] copy = new String[keys.length];
            for (int i = 0; i < keys.length; i++)
                copy[i] = states[i] == EMPTY ? "empty" : states[i] == DELETED ? "deleted"
                        : keys[i] + "=" + values[i];
            return copy;
        }
    }
}
