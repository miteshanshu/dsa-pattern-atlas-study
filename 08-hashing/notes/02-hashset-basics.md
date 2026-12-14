# HashSet Basics

[Hashing chapter](../README.md) | [Repository](../../README.md)

## Keep one representative for each equal value

A set answers whether a value is present. It does not attach a separate payload to that value and it does not remember how many times the same value arrived. If I insert `Aa`, `BB` and `Aa` again, the set contains two distinct values. The third arrival changes nothing.

That sounds simple, but I need to define "same" before choosing storage. Two separate String objects with equal text count as one element. Two unequal strings may have the same hash. Hashing chooses a place to search; equality decides whether the element is there. A matching hash is never enough to prove membership.

Read the [mapping note](01-hashmap-basics.md) first. The original map from that row already owns collision chains and growth. The set implementation here wraps that unchanged map with a single Boolean marker value. This is a new behavioral contract over the same bucket mechanics, not a second copied hash-table implementation. A [linear-set baseline](../src/main/java/atlas/hashing/SetMembership.java) makes the cost of repeated searching visible.

![Diagram: 02-hashset-basics](../diagrams/02-hashset-basics.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add Aa: absent<br/>Return true, size 1"] --> B["Add BB: same hash<br/>Unequal key, size 2"]
 B --> C["Add another Aa<br/>Equal key, return false"]
 C --> D["Remove Aa only<br/>BB must remain present"]
 D --> E["Contains BB is true<br/>Collision is not equality"]
```

</details>

## Two source patterns, different questions

[Uniqueness tracking](../../patterns/set-uniqueness-tracking.md) asks whether the next arrival changes the collection of seen values. The Boolean returned by `add` is exactly that state transition. When it returns true, this equality class was absent immediately before this call. When it returns false, an equal value was already present.

[Membership checking](../../patterns/set-membership-checking.md) builds an index from one collection and answers queries about it. A query must not insert its value. If `Z` is absent, asking about `Z` twice must return false twice and leave the set unchanged.

These patterns often share a set but have different outputs. Deduplication can emit the first occurrence of each value while scanning the input. Batch membership emits one Boolean per query, including repeated queries. Neither output is the set's iteration order. A set can support both tasks without promising insertion order or sorted order.

## Start with a linear equality scan

The baseline keeps a list of distinct values. To add x, search the list with equality. If an equal value exists, return false. Otherwise append x and return true. To query x, return whether that search succeeds. To remove x, delete its matching representative if present and report whether anything changed.

This representation is already correct. It supports null by using Objects.equals. Its cost is the limitation. With d distinct stored values, an un successful query can compare against all d. Inserting n different values performs a growing series of scans and can require quadratic equality work. Removing from the middle also shifts the list's later references. A snapshot copies d references and takes linear time and output space.

For tiny collections or a small number of queries, this simple baseline can be reasonable. A hash set adds structure to avoid repeatedly searching unrelated values. It cannot remove the need to compare colliding candidates.

## Hash buckets narrow the candidate group

The chained implementation computes a hash from the element, mixes its bits using the existing map, and selects one bucket. Each chain stores the original keys. Querying checks candidates in that chain with both cached hash and equality. Two unequal keys with the same hash remain separate nodes. Repeating an equal key finds the old node instead of adding a second one.

The map stores Boolean.TRUE for every present key. The set never exposes that marker as user data. `add(x)` returns the opposite of the map's previous-presence flag. `remove(x)` returns the map's previous-presence flag. `contains(x)` uses containsKey, not a nullable value test. The original map allows null values, but this wrapper only writes a non-null marker. The explicit presence result still makes the delegation clear.

The invariant is one map key for each equality class currently in the set, with the marker attached to every key. Initially there are none. An absent insertion creates one key and returns true. A repeated insertion replaces only the same marker, leaves the representative count unchanged and returns false. A successful removal deletes exactly that key. A query changes nothing. The earlier map's collision and resize invariants therefore carry through without changing its source.

Equal elements must have equal hash codes, and equality must behave consistently while the elements are stored. If user-defined equals or hashCode violates that contract, a hash-based index cannot repair the definition by searching every unrelated bucket.

## Read the collision ledger with actual values

Java strings `Aa` and `BB` have the same hash code but are not equal. The compiled [demo](../src/main/java/atlas/hashing/SetMembershipDemo.java) starts with four buckets. Adding Aa returns true and creates one representative. Adding BB returns true and keeps both keys in the same bucket. Adding a newly allocated String containing Aa returns false. Size remains two.

The current chain layout is BB followed by Aa because the original map inserts a new node at the chain head. That layout is an observation of this implementation, not a promise about set order. Querying BB returns true. Removing Aa returns true and reconnects the chain without deleting BB. Querying BB still returns true. A collision is shared search space, not shared identity.

The separate [worked ledger](../worked-examples/set-collision-and-first-occurrence.md) traces every Boolean, size and bucket snapshot. If I instead process BB, Aa, BB, C through firstOccurrences, the result is BB, Aa, C. This order comes from appending successful arrivals during the input scan. It does not come from walking buckets afterward.

## Runnable original Java 17

The compiled class below uses the unchanged MappingLookup library from the previous row. Compile from the repository root with Maven so both classes are available. This is not a standalone judge class; the practice solutions have separate self-contained native forms.

```java
package atlas.hashing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Equality-based membership, with the earlier map owning bucket mechanics. */
public final class SetMembership {
    private SetMembership() { }
    private static <E> List<E> frozen(List<? extends E> values) {
        return Collections.unmodifiableList(new ArrayList<>(values));
    }
    public record State<E>(int capacity, int size, List<List<E>> buckets) {
        public State {
            List<List<E>> detached = new ArrayList<>();
            for (List<E> bucket : buckets) detached.add(frozen(bucket));
            buckets = frozen(detached);
        }
    }
    /** Equality must remain stable; null is a permitted element. */
    public static final class LinearSet<E> {
        private final List<E> values = new ArrayList<>();
        public int size() { return values.size(); }
        public boolean contains(E value) {
            for (E old : values) if (Objects.equals(value, old)) return true;
            return false;
        }
        public boolean add(E value) {
            if (contains(value)) return false;
            values.add(value);
            return true;
        }
        public boolean remove(E value) {
            for (int i = 0; i < values.size(); i++) {
                if (Objects.equals(value, values.get(i))) {
                    values.remove(i);
                    return true;
                }
            }
            return false;
        }
        public List<E> snapshot() { return frozen(values); }
    }
    /** No iteration order, synchronization or worst-case constant-time promise. */
    public static final class ChainedSet<E> {
        private final MappingLookup.ChainedMap<E, Boolean> map;
        public ChainedSet() { this(4); }
        public ChainedSet(int capacity) { map = new MappingLookup.ChainedMap<>(capacity); }
        public int size() { return map.size(); }
        public int capacity() { return map.capacity(); }
        public boolean contains(E value) { return map.containsKey(value); }
        public boolean add(E value) { return !map.put(value, Boolean.TRUE).present(); }
        public boolean remove(E value) { return map.remove(value).present(); }
        public State<E> snapshot() {
            var state = map.snapshot();
            List<List<E>> buckets = new ArrayList<>();
            for (var bucket : state.buckets()) {
                List<E> elements = new ArrayList<>();
                for (var entry : bucket) elements.add(entry.key());
                buckets.add(elements);
            }
            return new State<>(state.capacity(), state.size(), buckets);
        }
        /** Delegates an expensive diagnostic, never part of ordinary operation cost. */
        public boolean invariantHolds() { return map.invariantHolds(); }
    }
    /** Output order comes from the input traversal, not the set's bucket order. */
    public static <E> List<E> firstOccurrences(List<? extends E> input) {
        Objects.requireNonNull(input, "input");
        ChainedSet<E> seen = new ChainedSet<>();
        List<E> result = new ArrayList<>();
        for (E value : input) if (seen.add(value)) result.add(value);
        return frozen(result);
    }
    /** Return one answer per query, including repeated and null queries. */
    public static <E> List<Boolean> membership(List<? extends E> values, List<? extends E> queries) {
        Objects.requireNonNull(values, "values");
        Objects.requireNonNull(queries, "queries");
        ChainedSet<E> index = new ChainedSet<>();
        for (E value : values) index.add(value);
        List<Boolean> result = new ArrayList<>();
        for (E query : queries) result.add(index.contains(query));
        return frozen(result);
    }
    public enum Action { ADD, REMOVE, CONTAINS }
    public record Operation(Action action, String element) {
        public Operation { Objects.requireNonNull(action, "action"); }
    }
    public record Step(Operation operation, boolean result, State<String> after) { }
    /** Owns the set; snapshots cost capacity plus live size per recorded step. */
    public static List<Step> trace(List<Operation> operations) {
        Objects.requireNonNull(operations, "operations");
        if (operations.size() > 48) throw new IllegalArgumentException("at most48operations");
        List<Operation> commands = List.copyOf(operations);
        ChainedSet<String> set = new ChainedSet<>();
        List<Step> result = new ArrayList<>();
        for (Operation op : commands) {
            boolean answer = switch (op.action()) {
                case ADD -> set.add(op.element());
                case REMOVE -> set.remove(op.element());
                case CONTAINS -> set.contains(op.element());
            };
            result.add(new Step(op, answer, set.snapshot()));
        }
        return List.copyOf(result);
    }
}
```

Run `mvn -pl 08-hashing -am test` from the repository root. After compilation, run `java -cp 08-hashing/target/classes atlas.hashing.SetMembershipDemo`. The demo reports real bucket states for the Aa/BB collision, first-arrival output and repeated membership queries.

## Account for hashing, collisions and growth separately

Let d be the number of distinct live elements and C the allocated bucket count. The wrapper adds constant control work to an existing map operation. Under the usual assumption of well-dispersed hashes and bounded hash/equality cost, basic operations have expected constant work, with insertion amortized across geometric growth. That is not worst-case constant latency. A growth insertion walks existing buckets and moves links. It can take O(C+d). If all live keys collide, one search can inspect d candidates and a batch of distinct insertions can take quadratic work.

Those bounds also depend on user code. Hashing a long object and comparing long equal prefixes are not automatically constant-time operations. State the key model rather than hiding it inside the word "hashing". The original map caches hashes when moving nodes, so resizing does not call user hashCode again. It never shrinks, and its maximum bucket count is explicit. At the cap it can still store more nodes in the existing buckets, so a permanently bounded load factor is not a universal promise.

Construction initializes the chosen bucket array and costs O(C). A snapshot walks C buckets and d entries, builds detached lists and costs O(C+d) time and returned space. The set snapshot first obtains a map snapshot and then translates it, still the same asymptotic cost but with extra copies. The diagnostic delegates a bucket traversal and pairwise equality checks. It is intentionally expensive and is not included in the ordinary-operation claim.

For n source values and q membership queries, the indexed approach takes expected amortized O(n+q) hash-table work under the stated assumptions. It stores up to d distinct keys plus C buckets and returns q Booleans. A collision-heavy worst case is larger. firstOccurrences uses the same expected insertion bound and additionally returns d references. Its encounter-ordered result is not free storage.

## Null and snapshots need an explicit policy

Both original set forms here accept null as one possible element. A second null insertion returns false. Removing null reports whether it was present. The snapshot helper deliberately uses an unmodifiable copy that permits null instead of List.copyOf, which would reject null elements. Read-only list structure and null acceptance are separate choices.

The snapshots detach bucket lists and list structure. They do not clone the caller's element objects. If a stored mutable object's fields change, an old snapshot still holds that same object reference. Calling it a deep immutable copy would be wrong. Mutating equality or hash fields while an object is stored can also make later lookup fail or allow inconsistent membership. Remove a key while its old identity is still usable, change it outside the set, then reinsert, or prefer immutable keys.

The implementation is sequential and unsynchronized. `if (!contains(x)) add(x)` is not an atomic operation in a concurrent program. Even a single wrapper add is not a synchronization guarantee. Choose a collection with the required concurrent contract rather than using this teaching implementation for shared mutable state.

## Java HashSet is a contract, not our exact internal class

The Java 17 HashSet API allows null and gives no guarantee about iteration order or its stability over time. It documents basic constant performance conditional on proper dispersion. Iteration takes time proportional to size plus backing capacity, so oversized capacity can make an apparently small set expensive to traverse. A set does not become sorted because its output happened to look ordered in one run.

HashSet is not synchronized. Its iterator's fail-fast behavior is best effort, not a reliable concurrency detector or correctness mechanism. The original teaching set does not expose an iterator at all. Do not infer library iterator behavior from our detached snapshots.

The Set interface defines uniqueness through equality. Other Set implementations can have different null restrictions and ordering or comparison rules. Choosing TreeSet also introduces ordering requirements, not merely a cosmetic change in printed output. A bitmap or direct-address array avoids collisions only when a bounded key universe and its memory cost fit the problem.

## Know when a set discards needed information

A plain set answers presence, not frequency. In a sliding window containing two copies of 7, removing one outgoing 7 must not erase the other. A set alone cannot represent that remaining multiplicity. Use a frequency map or another invariant that retains counts. This example points toward later frequency-counting rows; it does not complete them.

A set of values also loses original indices unless they are stored elsewhere. It cannot answer "which occurrence came first?" after the fact. Keep output as successful arrivals are processed, or use a map from value to the index needed by the query. The [storage comparison](../comparisons/set-presence-counts-and-order.md) separates Boolean presence, counts, order and direct-address storage.

Hash equality alone cannot be used as a compressed exact set. If I store only the hash of Aa, BB would appear present even before insertion. A probabilistic filter has a different error contract and is not a drop-in replacement for exact membership.

## Practice and revision

The [practice route](../problem-sets/hashset-basics-practice.md) compares Easy 705 Design HashSet, Medium 128 Longest Consecutive Sequence and Hard 41 First Missing Positive. The first permits direct addressing because its key universe is bounded. The second needs start detection so a long consecutive run is not scanned from every interior value. The third is a useful boundary: a HashSet baseline uses linear extra space and fails the required constant-auxiliary-space constraint. Its final solution places usable values in their own array slots instead.

For an interview explanation, answer "what defines duplicate?" before naming hashCode. Equality defines it; a hash narrows the search. Explain why a collision must preserve both original keys, why repeated add returns false, why membership does not insert, and where encounter order comes from in firstOccurrences.

Try empty input, all equal values, distinct colliding strings, null repeated twice, removing an absent key, removing one colliding representative, all signed integer extremes, and a key whose equality fields are mutated after insertion. The last case demonstrates a violated key contract, not a feature the set promises to support. The automated tests compare both original policies against an independent linear model and keep diagnostics outside production cost claims.

The related source rows for duplicate finding, longest consecutive sequence and later frequency techniques remain separate coverage obligations. Practice use and cross-links do not mark those rows complete.

## Interview questions I should be able to explain

Why can Aa and BB both survive one bucket? Their hash narrows the candidate group, but equality distinguishes the original keys. Why does a second add return false? The equality class already has a representative, so cardinality does not change.

Where does first-occurrence order come from? The input loop appends only successful arrivals; it never reconstructs input order from buckets. Why is add wrong for a membership query? It changes an absent query into a stored element, so later answers can change.

When is a set not enough? Counts need multiplicity, index questions need saved positions, and First Missing Positive rejects the set baseline's extra storage. Why is a read-only snapshot not deeply immutable? Its lists are detached, but element objects are shared references. Why is expected constant work not a worst-case latency guarantee? Collisions, user key costs and occasional growth have separate costs.
