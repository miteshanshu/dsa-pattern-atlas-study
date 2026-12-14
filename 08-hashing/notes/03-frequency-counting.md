# Frequency Counting

A set answers whether a value exists. A frequency table answers how many copies exist. For `[-2, 3, -2, 0, 3, -2]`, the counts are -2 three times, 0 once and 3 twice. There are six occurrences but only three distinct values. Those are different quantities.

[Hashing chapter](../README.md) | [Repository](../../README.md) | [Practice](../problem-sets/frequency-counting-practice.md)

This is source row 08.03. Its mapped techniques are HashMap and Frequency Array. Read the dedicated [HashMap counting](../../patterns/hashmap-frequency-counting.md) and [Frequency Array](../../patterns/frequency-array-counting.md) guides. Begin with [map lookup](01-hashmap-basics.md), [set membership](02-hashset-basics.md) and [arrays](../../04-arrays/README.md). Later dedicated source rows remain separate work.

## Start with repeated scans

For each input value, scan the whole input and count equal values. Store that answer for the value. Seeing the same value again repeats work, but replacing its answer does not change correctness. The library's `repeatedScan` implements this simple baseline. It makes exactly n squared integer comparisons for n inputs, even when every value is equal. Its result has d entries for d distinct values.

Sorting a copy is another baseline. Equal values become adjacent, so one pass can count runs after comparison sorting. It costs O(n log n) comparisons plus the copy and output. Sorting the caller's input would change its order. A sorted copy or a tree is useful when key order matters. Hashing does not supply that order.

## The counting invariant

Before processing anything, every value has count zero. After processing the first i values, `count(x)` equals the number of positions in that prefix whose value equals x. For the next value x, increase only its count by one. All other counts remain unchanged. That proves the invariant by induction.

The total of all counts equals i. The number of positive counts equals the number of distinct values. Neither fact requires sorted keys. A count table cannot recover the original sequence or positions. Keep those separately when the question needs them.

## HashMap and Frequency Array are alternatives

A map stores observed keys. Missing means zero. A bounded frequency array uses an offset to turn a declared key range into indices. For the declared range -2 through 3, the index of key x is `x - (-2)`. Key -2 uses slot zero and key 3 uses slot five. Zero-filled unused slots still consume space.

The number of inputs does not determine the key domain width. Two values at the signed integer extremes are only two inputs, but an array spanning their domain would need 4294967296 slots. Compute differences in long before checking bounds. Do not use absolute value to turn negative keys into indices. It merges different keys and fails for the minimum signed integer.

![Diagram: 03-frequency-counting](../diagrams/03-frequency-counting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Empty histogram<br/>Total 0, distinct 0"] --> B["Read -2<br/>Count -2 is 1"]
 B --> C["Read 3<br/>Count 3 is 1"]
 C --> D["Read -2 again<br/>Count -2 is 2"]
 D --> E["Three occurrences<br/>Two distinct keys"]
```

</details>

The [representation comparison](../comparisons/frequency-storage-and-retained-information.md) separates storage choices. They are alternatives, not sequential stages.

## Follow one complete history

Start empty. Add -2, then 3, then -2. The counts are -2 two and 3 one, total three, distinct two. Adding 0 creates one new positive count. Adding 3 again changes its count but not distinct. Adding -2 again gives total six and distinct three.

Remove two copies of -2. Its count becomes one, total four, distinct stays three. Trying to remove four copies of 3 fails because only two exist. No count or total changes on refusal. Removing the last copy of a key removes its sparse entry or zeros its dense slot and decreases distinct once.

## Library contract

[FrequencyCounting.java](../src/main/java/atlas/hashing/FrequencyCounting.java) keeps two implementations. `Sparse<E>` accepts null as an ordinary key and requires stable equality and hashing. Counts are never null. `Dense` accepts only keys in its declared inclusive range. Even an out-of-domain query throws. Both accept only positive copy amounts. Missing keys inside the supported domain have count zero.

The counters support weighted additions so long-count overflow can be tested without billions of stored occurrences. Count and total additions are checked before ordinary state mutation. Overflow throws ArithmeticException. Invalid amounts and dense domains throw IllegalArgumentException. Unavailable removal returns false without mutation. Resource exhaustion, concurrent mutation and exceptions or mutation inside user-defined key methods are outside this ordinary failure contract.

Dense allows at most one million slots. This is an explicit library allocation policy, not a mathematical limit or a promise that every environment can allocate that storage. Constructors allocate and zero storage. Neither implementation is synchronized. No operation promises real-time latency.

Observation methods make detached copies of the map structure or entry list. Generic key objects are shared. Changing a key can invalidate live lookup and affect what an old snapshot displays. The backing array is never returned.

## Java implementation

The full compiled library is below. Observation methods and input validation are part of its stated contract.

```java
package atlas.hashing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Exact multiplicities. No order, concurrency or bounded-latency promise. */
public final class FrequencyCounting {
    private FrequencyCounting() { }
    private static void positive(long copies) {
        if (copies <= 0) throw new IllegalArgumentException("copies must be positive");
    }
    /** Equality and hashing of keys must stay stable. Null is a valid key. */
    public static final class Sparse<E> {
        private final Map<E, Long> counts = new HashMap<>();
        private long total;
        public long count(E key) { return counts.getOrDefault(key, 0L); }
        public long total() { return total; }
        public int distinct() { return counts.size(); }
        public long add(E key) { return add(key, 1); }
        public long add(E key, long copies) {
            positive(copies);
            long nextCount = Math.addExact(count(key), copies);
            long nextTotal = Math.addExact(total, copies);
            counts.put(key, nextCount);
            total = nextTotal;
            return nextCount;
        }
        /** Refuse an unavailable multiplicity without changing any count. */
        public boolean remove(E key, long copies) {
            positive(copies);
            long old = count(key);
            if (old < copies) return false;
            if (old == copies) counts.remove(key);
            else counts.put(key, old - copies);
            total -= copies;
            return true;
        }
        /** Detached map structure; key objects themselves are not cloned. */
        public Map<E, Long> snapshot() {
            return Collections.unmodifiableMap(new HashMap<>(counts));
        }
    }
    public record Entry(int key, long count) { }
    /** Domain is min through min+slots-1; the allocation limit is explicit. */
    public static final class Dense {
        public static final int MAX_SLOTS = 1_000_000;
        private final int min;
        private final long[] counts;
        private long total;
        private int distinct;
        public Dense(int min, int slots) {
            if (slots <= 0 || slots > MAX_SLOTS
                    || (long) min + slots - 1 > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("invalid or oversized domain");
            }
            this.min = min;
            counts = new long[slots];
        }
        private int index(int key) {
            long offset = (long) key - min;
            if (offset < 0 || offset >= counts.length) {
                throw new IllegalArgumentException("key outside declared domain");
            }
            return (int) offset;
        }
        public int min() { return min; }
        public int slots() { return counts.length; }
        public long total() { return total; }
        public int distinct() { return distinct; }
        public long count(int key) { return counts[index(key)]; }
        public long add(int key) { return add(key, 1); }
        public long add(int key, long copies) {
            positive(copies);
            int i = index(key);
            long nextCount = Math.addExact(counts[i], copies);
            long nextTotal = Math.addExact(total, copies);
            if (counts[i] == 0) distinct++;
            counts[i] = nextCount;
            total = nextTotal;
            return nextCount;
        }
        public boolean remove(int key, long copies) {
            positive(copies);
            int i = index(key);
            if (counts[i] < copies) return false;
            counts[i] -= copies;
            total -= copies;
            if (counts[i] == 0) distinct--;
            return true;
        }
        /** Ascending key order follows the array scan, not hashing. */
        public List<Entry> snapshot() {
            List<Entry> result = new ArrayList<>();
            for (int i = 0; i < counts.length; i++) {
                if (counts[i] != 0) result.add(new Entry((int) ((long) min + i), counts[i]));
            }
            return List.copyOf(result);
        }
    }
    /** A deliberately quadratic reference: re-count every value by scanning. */
    public static Map<Integer, Long> repeatedScan(int[] input) {
        Objects.requireNonNull(input, "input");
        Map<Integer, Long> result = new LinkedHashMap<>();
        for (int value : input) {
            long count = 0;
            for (int candidate : input) if (candidate == value) count++;
            result.put(value, count);
        }
        return Collections.unmodifiableMap(result);
    }
    public static <E> Map<E, Long> hashCounts(List<? extends E> input) {
        Objects.requireNonNull(input, "input");
        Sparse<E> result = new Sparse<>();
        for (E key : input) result.add(key);
        return result.snapshot();
    }
}
```

## Count work honestly

For bounded-cost keys and properly dispersed hashing, sparse updates and lookups are expected constant work, with occasional growth spread across updates. That is not a worst-operation constant bound. Hashing a long string or checking equality adds key work. Iteration and the copied snapshot visit map capacity plus distinct entries, not only d under arbitrary capacity choices. The wrapper does not shrink its owned map after a drain.

Dense construction costs O(U) time and space for U slots. An in-domain lookup or single weighted update uses constant algorithmic work. Its snapshot scans U slots and emits d entries, taking O(U+d) time and O(d) output. A fresh dense histogram over n inputs therefore costs O(U+n) before output, not merely O(n) when U is variable. Sparse storage scales with distinct keys and retained table capacity. Long counters still have a finite maximum.

`hashCounts` returns an immutable copied map structure after n additions. `repeatedScan` is quadratic and preserves first-key encounter order in its returned LinkedHashMap. That order is a baseline contract, not a HashMap promise. The demo prints a dense snapshot in ascending key order so its ledger is deterministic.

## Recognize the required information

Words such as occurrences, multiplicity, histogram, anagram or copies suggest counts. Membership alone cannot distinguish `[a,a,b]` from `[a,b,b]`. A mode still needs a scan of completed counts or separately maintained selection state. A top-k query needs ranking after counting. A window needs counts that change as both boundaries move. The count map is storage, not the entire solution.

For Unicode text, first choose the unit being counted. UTF-16 char units, Unicode code points and user-perceived grapheme clusters are not interchangeable. A lowercase practice array solves only its stated alphabet. An arbitrary code-point counter needs different iteration and keys. Normalization is another explicit requirement, not a silent conversion.

## Edge cases and mistakes

Empty input has total and distinct zero. It has no mode. One repeated key has one distinct value. Negative keys work in a map and in a validated offset domain. Null is supported only by the sparse contract. Reused counters retain counts until callers remove them. Independent cases need independent state.

Do not keep zero-count map entries while using map size as distinct count. Do not decrement a missing key into negative multiplicity. A signed window deficit is a different invariant from this nonnegative multiset. Never infer a tie rule from hash iteration order.

## Check the implementation

Run `mvn -pl 08-hashing -am clean verify` from the repository root, then `java -cp 08-hashing/target/classes atlas.hashing.FrequencyCountingDemo`. The demo follows the six arrivals above, removes two copies, refuses an unavailable removal and prints a retained snapshot.

The tests compare exhaustive short histograms with repeated scans, 200000 changing operations with an independent occurrence list, long-count overflow, collision keys, null, signed domain endpoints and detached snapshots. The [practice route](../problem-sets/frequency-counting-practice.md) includes original Easy 242, Medium 347 and Hard 76 solutions. No online acceptance or later source-row completion is claimed. The [compiled ledger](../worked-examples/frequency-multiplicity-ledger.md) retains the actual demo output.

## Revision questions

Why does a duplicate leave distinct unchanged? Its positive count was already represented. Why can a set not validate duplicate demand? It loses how many copies remain. Why is a million-slot array not constant space when the domain varies? U is part of the model. Why does a count table not return the most frequent key in constant time by itself? It has no maintained maximum-selection invariant.

State the key unit, count meaning, domain, overflow policy, removal rule, order and snapshot contract before the loop. Prove one update, then account separately for allocation, iteration and output.

## References checked

Oracle HashMap and Oracle Map establish Java contracts. [Counting arrays comparison](https://cpp-academy.com/lessons/frequency-counting-and-counting-arrays) and [counting-map invariant](https://brain.tamnd.com/programming/algorithms/05/05.08/) were compared against the original proof here. These sources establish facts, not publication authority.
