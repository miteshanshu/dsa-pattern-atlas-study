# HashMap Basics

[Hashing](../README.md) | [Repository](../../README.md) | Source inventory

## Start with the question I want to answer

Suppose an item ID should lead to its current price. A list of `(ID, price)` pairs can store the information, but every lookup may scan the list. A map states a different contract: one key identifies at most one current value. Inserting another value for an equal key replaces that association. Two different keys may still have the same value.

This source row names two techniques. [Key-Value Mapping](../../patterns/key-value-mapping.md) decides what information belongs under each key. [Direct Lookup](../../patterns/hash-direct-lookup.md) uses a key to restrict where I search. A map is the logical association. Hashing is one implementation. A balanced search tree is another. A hash code is not a unique ID, and a hash bucket is not the value itself.

Read [arrays](../../04-arrays/README.md), [cost analysis](../../02-time-and-space-complexity/README.md) and [binary search](../../06-searching-algorithms/README.md) first. Linked chains below need references and careful endpoint updates, but the main idea does not depend on knowing the whole later linked-list chapter.

![Diagram: 01-hashmap-basics](../diagrams/01-hashmap-basics.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Put Aa to 7, BB to 3<br/>Both hash to bucket zero"] --> B["Chain BB:3 then Aa:7<br/>Unequal keys stay separate"]
 B --> C["Put Aa to null<br/>Skip BB, replace Aa only"]
 C --> D["Get Aa: present with null<br/>Size remains two"]
 D --> E["Remove BB at chain head<br/>Aa stays reachable"]
```

</details>

## Define key identity before choosing storage

A Java map uses equality to decide whether two keys describe the same association. For strings, two separate objects with equal characters are equal keys. Reference identity alone would be the wrong rule for a name-to-record lookup. Arrays do not automatically compare their contents with `equals`; a raw array is often a poor choice when I mean a content-based composite key.

If `a.equals(b)` is true, their hash codes must match. The reverse is false. Unequal keys may share a hash code, and distinct hash codes may still lead to the same bucket. The map must check equality after locating a candidate bucket. Replacing one equal key must not increase the number of associations.

The key must keep a stable equality and hash meaning while stored. If a mutable key changes its hash-relevant field, lookup may search a different bucket from the one holding its node. Resizing is not a repair strategy. I remove a key before changing its identity, or use an immutable key. Mutable values are allowed when their changes do not redefine key identity. A snapshot that copies references does not freeze those objects.

## A linear baseline makes the contract visible

The [original library](../src/main/java/atlas/hashing/MappingLookup.java) includes a `LinearMap`. `get` scans the entries until equality matches. `put` replaces an existing value or appends a new entry. `remove` finds and removes one association. This is useful as a small reference implementation and an independent oracle for a hashed implementation.

With `n` mappings, a lookup may inspect all `n` keys. Replacement, missing insertion and removal are also linear in the worst case. Array-list removal can shift the following entries, and append can resize its backing storage. Calling the container a map does not make these operations constant time. Storage is linear in the number of associations, apart from reserved array capacity.

A sorted list can use binary search for lookup but may shift many entries on insertion or removal. A bounded direct-address array can give true constant-time access for small dense integer keys, at the cost of storage for the whole key universe. A hash map is useful when the key universe is large or sparse and exact-key lookup matters more than key order. The [comparison](../../comparisons/mapping-storage-and-query.md) keeps these alternatives separate.

## Restrict the search to one bucket

Our `ChainedMap` uses an array of bucket heads. Each node holds a cached mixed hash, a key, its value and a next reference. Its capacity is a power of two. The bucket index is `mixedHash & (capacity - 1)`, so even a negative hash code becomes a valid index. Do not write `Math.abs(hash) % capacity`: `Math.abs(Integer.MIN_VALUE)` is still negative.

For a non-null key, the mixer is `h ^ (h >>> 16)`. This brings information from high bits into the low bits used by the mask. It does not create randomness or guarantee a good distribution. Null has hash zero. Java's actual HashMap has its own implementation details and collision handling. This educational map is not a copy of that implementation and does not claim its tree-bin behavior.

To get a key, compute its mixed hash and bucket. Traverse only that chain. A node matches when its cached hash matches and the key is equal. Matching hashes alone are insufficient. An empty bucket or exhausted chain proves absence because every stored equal key must hash to the same bucket under the key contract.

The invariant is precise: every node is in the bucket selected by its cached hash, each equal-key class has at most one node, and `size` equals the number of nodes. Lookup is correct because any equal key has the same hash and therefore cannot be in an unsearched bucket. The final equality check rejects collisions.

## Put and remove without losing associations

`put` first searches for an equal key. If found, it changes only that node's value and returns the previous mapping. It does not grow the table just because a replacement occurs at the load threshold. If absent, it allocates a new node, grows the bucket array if needed, recomputes the bucket under the new capacity and links the node at the front. Only then does it increment size.

For removal, keep both the current node and its predecessor. Removing a chain head changes the bucket's head reference. Removing a middle or last node changes the predecessor's next reference. Save the removed value, detach the node and decrement size exactly once. A missing removal changes nothing.

The code invokes key hashing and equality before a structural change. Growth uses cached hashes and pointer moves, not fresh calls to caller-defined `hashCode`. It allocates the larger bucket array before relinking old nodes. This avoids an allocation halfway through the relinking loop. This is not a general transaction or out-of-memory recovery guarantee, and concurrent access is not supported.

## Presence is not the same as a non-null value

Java HashMap permits a null key and null values. Its `get` returns null for both a missing key and a key explicitly mapped to null. Use `containsKey` when that distinction matters. Other Map implementations may reject null, so do not turn one HashMap policy into a rule for every map.

Our library makes the distinction explicit with `Lookup<V>(present, value)`. After `put("Aa", null)`, `get("Aa")` returns `(true, null)`. A missing key returns `(false, null)`. `put` and `remove` use the same result shape to report the previous association. An `Optional<V>` alone cannot represent a present null value.

`putIfAbsent`, `computeIfAbsent` and `merge` have their own documented null behavior. They are not automatic replacements for a presence test. For example, Java's `computeIfAbsent` may call its function when an existing mapping holds null. The practice solutions use non-null stored indices, lists and nodes where a null result can safely mean no such mapping.

## Growth is a separate cost

The constructor rounds a positive requested capacity up to a power of two, with a teaching limit of `2^20` buckets. The ordinary threshold is `capacity - capacity/4`, with a minimum of one. For powers of two at least four this is exactly three quarters of capacity. Capacities one and two use the stated small-table exception. A new distinct key grows the table when the current size has reached that threshold.

Doubling changes the mask. Every old node must be assigned to a bucket under the new capacity. Leaving nodes in their former buckets would break lookup. Growth scans the old bucket array, moves each node once and initializes a new array. Its cost is `O(C+n)`, where `C` is the old capacity. It may reverse chain order, which is allowed because this map promises no iteration order.

Before the teaching maximum is reached, geometric capacities make total resizing work linear in the number of distinct insertions plus initial reserved capacity. That is an amortized statement about resizing, not a worst-case statement about each insertion. Hash collisions still have their own cost. At the maximum bucket count the map stops growing, so its load factor can rise. Constant expected chain length is no longer supported merely by the resizing policy. This limit is explicit rather than hidden behind an unbounded-space claim.

Removal does not shrink the table. After a large fill and drain, reserved capacity remains large. Total map storage is `O(C+n)`, not necessarily `O(n)` in the current size. This is a useful tradeoff to notice before describing a long-lived cache as small because it presently has few entries.

## Dry run with a real collision

Java strings `"Aa"` and `"BB"` both have hash code 2112. With four buckets, their mixed hash is also 2112 and their bucket is zero. Insert `("Aa",7)`, then `("BB",3)`. The chain is now `BB:3` followed by `Aa:7`, and size is two.

Put `("Aa",null)`. Lookup skips `BB` because the strings are unequal, finds `Aa` and replaces seven with null. Size stays two. Getting `Aa` returns `(true,null)`. Removing `BB` updates the bucket head to `Aa`, returns `(true,3)` and leaves size one. A lookup for `"Cc"` can enter that same bucket but still return absence after equality checks.

The [worked ledger](../../worked-examples/mapping-collision-ledger.md) records these exact states and a separate resize. Run `java -cp 08-hashing/target/classes atlas.hashing.MappingLookupDemo` after a Maven build to print an owned trace. The trace accepts at most 48 operations, copies its command list and retains detached bucket lists. Keys and values themselves are not cloned.

## Runnable original Java 17

The full class below is the compiled source, not an abbreviated sketch. Run the demo after the Maven build.

```java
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
```

## Keep expected, amortized and worst-case claims separate

Let `b` be the searched chain length. Ignoring the caller's key hashing/equality costs, a basic non-growing lookup, replacement or removal costs `O(1+b)`. With a well-dispersed hash and bounded load, the usual expected chain length is constant. With deliberately colliding keys, `b` can be `n`, so one operation is linear. The deterministic mixer alone does not prove an expected-time bound over arbitrary inputs.

A resizing insertion costs `O(C+n)` in addition to its search. Geometric growth amortizes these rebuild costs while the capacity limit has not stopped growth. This does not amortize away a quadratic sequence of collision-chain searches. String hashing and equality may themselves depend on key length; the unit-cost key assumption must be stated for a simple `O(1)` claim.

A structural snapshot scans all buckets and nodes and stores copied lists, so its time and storage are `O(C+n)`. The diagnostic invariant checker also compares each key against previously visited keys to catch duplicates, so it can do `O(n^2+C)` work. Neither runs inside an ordinary map operation. A trace of `m` whole-map snapshots costs the sum of their snapshot sizes, not merely `O(m)`.

Java HashMap's API similarly makes constant-time basic performance conditional on good dispersion and documents view traversal in terms of capacity plus size. It is unsynchronized. Its best-effort fail-fast iterators are bug detectors, not a synchronization plan. Our map exposes snapshots instead of a live iterator and gives no thread-safety promise.

## Recognise what the lookup must return

A Two Sum scan maps a previously seen value to its index. It queries the complement before inserting the current value so it cannot reuse the same element. Duplicate values still work because an earlier equal value has a different index. Compute the complement in a long before checking whether it fits an int. This is an application of mapping, not completion of the later dedicated Two Sum source row.

A time-based store maps a key to an ordered version history. Hashing answers which history to search, but a timestamp query still needs an upper-bound search within that history. The official input guarantees that all set timestamps increase. Our native class checks that precondition before changing state. A map from key to only its latest value would lose the older answers.

An AllOne structure maps a string directly to its owned node in an ordered list of count buckets. Adjacent increments and decrements move the node to an adjacent count bucket. The first and last buckets supply extrema. A map of key to count alone needs a scan for minimum and maximum. The original implementation uses intrusive key lists inside buckets, avoiding a claim that finding the first entry in an arbitrary sparse hash set is worst-case constant time.

## Edges and mistakes worth checking

Check an empty map, null key, null value, absent lookup, replacement through a separate equal key, full hash collisions, negative hash codes and `Integer.MIN_VALUE`. Remove chain heads, middle nodes and tails. Cross a resize threshold and verify every old mapping remains reachable. Replacing a key at the threshold should not trigger new growth in this implementation.

Do not compare strings with `==`, treat a hash collision as equality, return a default value that may also be stored, or assume iteration follows insertion order. Do not use a hash map for predecessor, successor or range queries without another index. A bounded array can be better for dense small integer keys; a tree can be better when sorted operations matter. Caching mutable key references is a correctness decision, not just a performance decision.

## Practice and revision

The [practice route](../problem-sets/hashmap-basics-practice.md) separates Easy Two Sum, Medium Time Based Key-Value Store and Hard All O'one Data Structure. Each has a separate original native Java solution and explanation. Current statement metadata and starters are retained. No online acceptance or personal solving claim is made.

Before choosing a map, say what equal keys mean, what one value must retain, how absence is represented and whether order is needed. Before claiming constant time, state the hash-distribution assumption, key cost, load policy and resize qualification. Before trusting a custom table, test replacement and collision deletion against a simple independent model.

Why must equal keys have equal hashes? Why can unequal keys share one? What does a present null mapping look like? Which lookup proof fails after a mutable key changes identity? Why does resizing recompute bucket indices? Why does a map to counts not solve AllOne by itself? These questions check the reasoning behind the code rather than memorized method names.

## Sources and scope

The source ledger records Java 17 HashMap, Map and Object contracts, Open Data Structures' chaining analysis, academic hashing/resizing explanations and current official practice statements. The textbook uses a randomized hash family for its expectation proof. Our deterministic educational spread does not inherit that guarantee. Code and explanations here are original. Later source rows for frequency counting, Two Sum, collisions, rolling hashes and composite keys remain separate coverage work.
