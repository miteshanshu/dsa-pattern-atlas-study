# Hash collisions

[Hashing](../README.md) | [Repository](../../README.md)

A collision means two different keys reach the same hash or table position. It does not mean the keys are equal, and it does not permit overwriting one with the other. I use hashing to choose where to search, then equality to decide whether I found the key.

This source row has two techniques: Chaining and Open Addressing. I compare them under the same signed-int key/value contract. The earlier [mapping lesson](01-hashmap-basics.md) has a generic map model. This lesson studies collisions, deletion and occupancy directly, rather than treating the table as an unexplained O(1) box.

## Recognition and preconditions

Use a hash table for exact-key lookup when sorted traversal or range queries are not required. A good candidate repeats membership, update and removal operations over a changing collection. Hashing alone does not answer nearest-key, range or minimum-value queries.

All int keys and values are valid here, including 0, -1 and both integer extremes. The [CollisionTables library](../src/main/java/atlas/hashing/CollisionTables.java) separates presence from value using Lookup. An absent result has present=false; its placeholder value must not be read as a stored answer. Put and remove return the previous presence/value, and updating an existing key does not increase size. Neither table is synchronized or promises iteration order.

Capacity requests from 2 through 2^20 round upward to a power of two. The home index is `key & (capacity - 1)`. That mask handles signed extremes, but deliberately exposes low-bit collisions. It is not a random hash family or a defense against chosen keys. For capacity 8, keys 7, 15 and 23 all start at 7. Growing can separate some keys, but keys sharing the relevant low bits can still collide.

## Visual explanation

![Diagram: 16 hash collisions](../diagrams/16-hash-collisions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Different keys 7,15,23<br/>same home 7 in capacity 8"] --> B["Hash narrows a location<br/>equality decides identity"]
 B ~~~ C["Chaining alternative<br/>bucket 7 holds three nodes<br/>search the selected chain"]
 C ~~~ D["Probing alternative<br/>slots 7,0,1 hold three keys<br/>stop only at true empty"]
```

</details>

[Editable source](../diagrams/16-hash-collisions.mmd).

## Baseline before hashing

A list of key/value pairs needs no collision policy. Search each pair by equality. Put replaces the matching value or appends a new pair. Remove deletes only the matching pair. Search, update and removal take O(n) worst-case time; retained mapping storage is O(n). This independent baseline is useful for tests and small collections.

A direct-address array is another alternative when the universe is small and known. It spends O(U) space for U possible keys and can perform lookup without collisions. It cannot directly allocate one practical slot for every possible signed-int key under this general contract. Do not call direct addressing the same algorithm as hashing.

## Chaining

Each bucket points to a linked list. Every live key occurs once, in the bucket chosen by its home function. Search scans that chain. Put searches for an equal key before allocating a new entry. Removal reconnects the predecessor to the successor, handling a head separately. A collision only adds another unequal key to the same chain.

The invariant proves correctness: a key can exist only in its home chain, and every node in that chain is checked by equality. Updating preserves its position and size. Adding a new absent key preserves uniqueness. Unlinking one node leaves every other node reachable. Growing recomputes each node's bucket using the new capacity; merely copying bucket positions would be wrong.

This implementation grows before an absent insertion when live size has reached capacity. It does not shrink. At the explicit maximum bucket capacity it keeps accepting mappings into longer chains, subject to memory and int size limits. That behavior differs from the probing table's declared half-full limit.

## Open addressing with linear probing

All live records sit in the arrays themselves. Search starts at home, moves one slot at a time and wraps with the mask. Each slot has one of three states: EMPTY, LIVE or DELETED. Only LIVE holds a mapping. EMPTY proves that an absent key could not have crossed that point. DELETED proves no such thing, because a key may have passed through the slot before the earlier occupant was removed.

Every probe is explicitly bounded by capacity. A valid table also retains a true empty slot, so ordinary unsuccessful search terminates earlier. Put first searches for an existing key. Only after proving absence does it choose storage. The insertion walk remembers the first tombstone but continues to a true empty slot, then inserts in the remembered tombstone if one exists. This avoids a duplicate when an equal live key lies beyond a tombstone.

## Exact Java implementation

These are alternatives with a common interface, not consecutive stages.

```java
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
```

## Occupancy, growth and cleanup

Live size counts mappings. Used counts LIVE plus DELETED slots. Removing decreases size but not used. Reusing a tombstone increases size but not used. Occupying a previously EMPTY slot increases both. Treating these counts as interchangeable hides long unsuccessful probes after many deletions.

Before a new absent insertion, live size at least half capacity triggers doubling. Otherwise used occupancy at least three quarters triggers a same-capacity rehash that discards tombstones. Distinct thresholds matter: cleaning whenever used reaches half could rebuild after nearly every delete/insert near half-live occupancy. After our cleanup, used equals live size, which is below half. At least a constant fraction of capacity must become used again before the next same-size cleanup. At capacity 2 the integer thresholds are rounded by the exact code, not a floating-point formula.

At maximum capacity, an absent insertion at the live half threshold is rejected before changing mappings. Updating an existing key is still allowed because it needs no extra slot. A table is a finite resource, not an unlimited dictionary. Actual allocation can also fail; no guarantee of surviving arbitrary memory exhaustion is claimed.

A rehash scans old capacity and reinserts live entries. It allocates every replacement array before publishing them. Old and new arrays coexist temporarily. Collision-heavy reinsertion can still be quadratic: n keys with one home position need 1+2+...+n probes. Calling all rehashes O(n) unconditionally would conceal this worst case.

## Dry run

At capacity 8, put (7,10), (15,20), (23,30). They occupy slots 7,0,1. Remove 7, leaving a tombstone at 7. Searching for 23 must pass 7 and 0 to find slot 1. Updating 23 to 31 must update that existing slot, not create a duplicate at 7. Inserting 31 then reuses slot 7. The live size is 3, used is 3, and no tombstones remain.

The [worked ledger](../worked-examples/collision-slot-ledger.md) includes the actual compiled demo output, wrapped probes and the chain alternative. Search order and snapshot layout are observations, not insertion-order promises.

## Complexity and assumptions

Let n be live size, m capacity and alpha=n/m. Chaining costs O(1+chainLength) per operation, O(n) worst case, with O(n+m) retained storage. With suitably distributed keys, expected lookup is O(1+alpha). Growth adds amortized work under that same distribution model. At the maximum capacity, alpha can grow; the earlier bound does not disappear.

Linear probing can inspect O(m) slots per search or non-resizing insertion. Suitable dispersion and occupancy bounded away from 1 support expected constant probe counts, but this deterministic low-bit mask does not promise that for arbitrary inputs. Maintenance is amortized across enough insertions/deletions under suitable distribution, not a worst-case constant-time guarantee per call. A growth or cleanup can take O(m+n squared) worst case because collisions make reinsertion expensive. Retained arrays use O(m); rehash adds O(m) temporary arrays, with old/new capacities within a constant factor. Returned slot strings cost O(m) entries and their text, and chainLengths costs O(m) output plus O(n+m) traversal. They are diagnostic snapshots, not constant-time map operations.

The official HashMap contract makes its dispersion assumptions explicit. Our small teaching tables do not claim Java HashMap's implementation choices or collision mitigation.

## Failure modes and alternatives

Do not equate hash equality with key equality, use Math.abs on an arbitrary hash as a safe index, stop at a tombstone, erase a removed slot to EMPTY, insert immediately at the first tombstone before checking duplicates, forget wraparound, copy old indices during growth, or count a value update as a new key. Linear probing has primary clustering. Quadratic probing and double hashing change probe routes and require their own coverage/capacity arguments; they are comparisons, not implemented guarantees here.

Separate chaining is easier to unlink but allocates nodes. Probing has contiguous arrays but requires state and occupancy care. A sorted map is an alternative when ordered operations matter. A cryptographic hash or stronger randomized hashing is a different requirement from this educational collision policy.

## Practice and revision

The [practice route](../problem-sets/collision-practice.md) separates direct implementation from applications. Easy 705 implements a set without library hash tables. Medium 380 combines hashing with dense random access. Hard 432 combines a key index with ordered count buckets. Those last two use a hash table, but are not simply alternative collision policies.

Explain why unequal keys may share a hash while equal keys must share one. State what true EMPTY proves that DELETED does not. Why must insertion search beyond its first tombstone? What changes size versus used? Why does changing capacity require reinsertion? What prevents infinite search? Why does a deterministic mask need a performance caveat even after tests pass? Distinguish expected time, amortized maintenance and worst-case cost.

Continue with [chaining ownership](../patterns/collision-chain-ownership.md), [probe reachability](../patterns/collision-probe-reachability.md), [cost assumptions](../comparisons/collision-costs-and-assumptions.md), [deletion strategies](../comparisons/collision-deletion-and-identity.md) and the ledger. Rolling Hash, Custom Hashing and Count Equal Prefix States remain later unfinished source rows.
