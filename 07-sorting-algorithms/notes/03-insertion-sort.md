# Insertion Sort

I grow an ordered prefix one input value at a time. When the next key belongs inside that prefix, I save it, move its larger predecessors one slot right, and put it into the gap. The prefix grows by one. Its positions are not final, because a smaller key can arrive later.

[Sorting chapter](../README.md) · [Repository](../../README.md) · [Sorted prefix pattern](../../patterns/incremental-sorted-prefix.md) · [Shifting pattern](../../patterns/saved-key-shifting.md) · [Pass ledger](../../worked-examples/insertion-gap-ledger.md) · [Comparison](../../comparisons/insertion-search-versus-movement.md) · [Practice](../../problem-sets/insertion-sort-practice.md)

## What makes this approach useful

An already ordered prefix gives me more information than an arbitrary region. I can stop walking left as soon as a predecessor is not greater than my key. If input is ordered or has few strict inversions, very little moves. This makes insertion useful for small ranges, low-disorder input and incremental ordered maintenance. It is still a poor general choice for a large reverse array. Counting only the outer loop or replacing the search with binary search does not remove movement.

Start with [array traversal](../../04-arrays/README.md), [loops](../../01-programming-fundamentals/README.md), [cost analysis](../../02-time-and-space-complexity/README.md) and [binary search](../../06-searching-algorithms/README.md). A strict inversion is a pair of original positions p < q with input [p] > input [q]. Equal values are not inversions. Stability is about the order of equal-key records, which plain integers cannot reveal.

## Contract and the two source mappings

The library sorts a nonnull int array in place into ascending order. Empty and one-value arrays need no passes. All signed int values, duplicates and negative keys are valid. Null is rejected before mutation. A caller keeps the same array object. The sorter does not promise to leave input unchanged, and it does not preserve a history unless trace is explicitly requested.

Source 07.03 maps this lesson to **Sorted Prefix Maintenance** and **Element Shifting**. The first is a state invariant and consumption schedule. The second is the storage operation that opens a place without repeatedly exchanging the key. They work together but are different ideas. Linked-list insertion can maintain sorted consumed nodes without shifting array slots.

## Maintain a consumed prefix, not a final prefix

Before pass i, values [0..i) contains exactly the original first i occurrences in sorted order. The one-element prefix starts sorted. Save values [i] as key, then walk a logical hole left while its predecessor is strictly larger. Every such predecessor belongs after key, so moving it right is safe. Once the hole reaches zero or the predecessor is at most key, filling it makes values [0..i+1) sorted and preserves every occurrence.

The unconsumed suffix is untouched during this pass. At termination the consumed prefix is the full array, so sortedness and occurrence preservation give the result. This is an induction argument, not an assumption that a nested loop must sort.

![Diagram: insertion reasoning](../diagrams/03-insertion-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Consumed prefix: 2, 3, 4<br/>Next key: 2b"] --> B["Save key 2b<br/>Logical hole at index 3"]
 B --> C["Shift 4 right<br/>Hole moves to 2"]
 C --> D["Shift 3 right<br/>Hole moves to 1"]
 D --> E["Predecessor 2a is equal<br/>Stop, do not cross it"]
 E --> F["Place 2b at 1<br/>Prefix: 2a, 2b, 3, 4"]
 F --> G["Consume next key<br/>Prefix ordered, not globally final"]
```

</details>

## A hole is logical, not a special integer

For prefix [2, 3, 4] followed by key 2, save the later 2. Copy 4 right, then 3 right. Raw array states include [2, 3, 4, 4] and [2, 3, 3, 4]. Neither is a valid complete permutation by itself. One slot is a logical hole and the missing occurrence lives in key. After placing key at index 1 the array is [2, 2, 3, 4]. No sentinel value marks the hole, so `Integer.MIN_VALUE` remains an ordinary key.

Always test hole > 0 before reading values [hole-1]. Always save key before shifting. Moving left to right would overwrite a value before preserving it. The inner invariant includes the saved key and excludes the hole. Do not claim every transient raw array has the original multiset.

## Straightforward adjacent exchange

One baseline swaps the next value left with its larger predecessor until it fits. It is correct because each swap removes one adjacent strict inversion and keeps the earlier sorted prefix ordered apart from that moving key. It needs one swap for every crossed predecessor. The library's adjacent method makes this baseline runnable.

The shifting version keeps the key in a local variable instead. For d > 0 crossed predecessors, adjacent exchange uses 2d array-slot writes, while shifting uses d+1. At d=1 the counts tie. At d=0 both versions here write nothing. A temporary local assignment is not an array-slot write. Fewer slot writes is a precise claim; an absolute elapsed-time win is not established by these counters.

## Complete Java 17 implementation

The following entire class is the [compiled source](../src/main/java/atlas/sorting/PrefixInsertion.java). Stats counts only key comparisons, right shifts, array-slot writes, pair swaps and outer passes. Bounds tests and local assignments are not key comparisons or array writes. A moving key is placed once, while a stationary key has no redundant placement write.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Sorted prefixes with strict ties. Counts key comparisons and array-slot writes. */
public final class PrefixInsertion {
    private PrefixInsertion() { }
    public static final int TRACE_LIMIT = 64;
    public record Stats(long comparisons, long shifts, long writes, long swaps, int passes) { }
    public record Item(int key, String label) { }
    public record Pass(int nextIndex, int key, int insertionIndex, long comparisons,
                       int shifts, List<Integer> before, List<Integer> after) {
        public Pass { before = List.copyOf(before); after = List.copyOf(after); }
    }
    public record Trace(Stats stats, List<Pass> passes) {
        public Trace { passes = List.copyOf(passes); }
    }

    /** Adjacent-exchange baseline. Every exchange repairs one strict inversion. */
    public static Stats adjacent(int[] values) {
        Objects.requireNonNull(values, "values");
        long comparisons = 0, swaps = 0;
        for (int i = 1; i < values.length; i++) {
            int j = i;
            while (j > 0) {
                comparisons++;
                if (values[j - 1] <= values[j]) break;
                int old = values[j]; values[j] = values[j - 1]; values[j - 1] = old;
                swaps++; j--;
            }
        }
        return new Stats(comparisons, 0, 2L * swaps, swaps, Math.max(0, values.length - 1));
    }

    /** O(n + inversions) time, O(1) auxiliary state. Accepts every signed int. */
    public static Stats sort(int[] values) {
        Objects.requireNonNull(values, "values");
        return run(values, null);
    }

    /** Bounded teaching output. Two full snapshots per pass cost O(n^2) storage. */
    public static Trace trace(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length > TRACE_LIMIT) throw new IllegalArgumentException("trace limit");
        List<Pass> passes = new ArrayList<>();
        return new Trace(run(values, passes), passes);
    }

    private static Stats run(int[] values, List<Pass> trace) {
        long comparisons = 0, shifts = 0, writes = 0;
        for (int i = 1; i < values.length; i++) {
            List<Integer> before = trace == null ? null : snapshot(values);
            int key = values[i], hole = i;
            long previousComparisons = comparisons;
            while (hole > 0) {
                comparisons++;
                if (values[hole - 1] <= key) break;
                values[hole] = values[hole - 1];
                shifts++; writes++; hole--;
            }
            // A stationary key already occupies its slot, so no redundant write.
            if (hole != i) { values[hole] = key; writes++; }
            if (trace != null) trace.add(new Pass(i, key, hole,
                    comparisons - previousComparisons, i - hole, before, snapshot(values)));
        }
        return new Stats(comparisons, shifts, writes, 0, Math.max(0, values.length - 1));
    }

    /** Upper-bound search preserves ties. Reduces comparisons, not the shift count. */
    public static Stats binary(int[] values) {
        Objects.requireNonNull(values, "values");
        long comparisons = 0, shifts = 0, writes = 0;
        for (int i = 1; i < values.length; i++) {
            int key = values[i], low = 0, high = i;
            while (low < high) {
                int mid = low + (high - low) / 2;
                comparisons++;
                if (values[mid] <= key) low = mid + 1;
                else high = mid;
            }
            for (int j = i; j > low; j--) {
                values[j] = values[j - 1]; shifts++; writes++;
            }
            if (low != i) { values[low] = key; writes++; }
        }
        return new Stats(comparisons, shifts, writes, 0, Math.max(0, values.length - 1));
    }

    /** Stable identity-preserving version, using the same strict linear insertion. */
    public static Stats items(Item[] values, boolean binarySearch) {
        Objects.requireNonNull(values, "values");
        for (Item item : values) Objects.requireNonNull(item, "item");
        long comparisons = 0, shifts = 0, writes = 0;
        for (int i = 1; i < values.length; i++) {
            Item key = values[i]; int hole = i;
            if (binarySearch) {
                int low = 0, high = i;
                while (low < high) {
                    int mid = low + (high - low) / 2;
                    comparisons++;
                    if (values[mid].key() <= key.key()) low = mid + 1;
                    else high = mid;
                }
                while (hole > low) {
                    values[hole] = values[hole - 1]; hole--; shifts++; writes++;
                }
            } else {
                while (hole > 0) {
                    comparisons++;
                    if (values[hole - 1].key() <= key.key()) break;
                    values[hole] = values[hole - 1]; hole--; shifts++; writes++;
                }
            }
            if (hole != i) { values[hole] = key; writes++; }
        }
        return new Stats(comparisons, shifts, writes, 0, Math.max(0, values.length - 1));
    }

    private static List<Integer> snapshot(int[] values) {
        List<Integer> result = new ArrayList<>(values.length);
        for (int value : values) result.add(value);
        return result;
    }
}
```

## Stability comes from the strict boundary

Tag equal keys as 2a and 2b. Processing [2a, 2b, 1c] first leaves 2b after 2a. Inserting 1c shifts both right and yields [1c, 2a, 2b]. No equal identities cross. If the loop shifted a predecessor equal to key, processing [2a, 2b] would already yield [2b, 2a]. A sorted result alone would miss that failure. The tagged Item methods keep the same record references and tests compare identity, not only key values.

## Full dry run and runnable output

Input [4, 2, 3, 2] takes three passes. Insert 2 at 0, compare once and shift 4 once, giving [2, 4, 3, 2]. Insert 3 at 1, compare with 4 then 2, shift 4 once, giving [2, 3, 4, 2]. Insert the last 2 at 1, compare with 4, 3, 2, shift 4 and 3, giving [2, 2, 3, 4]. That is 6 key comparisons, 4 shifts and 7 array writes. The four original inversions are 4-over-first 2, 4-over 3, 4-over-last 2 and 3-over-last 2.

Run `mvn -pl 07-sorting-algorithms -am test`, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.PrefixInsertionDemo` from the repository root with JDK 17. [The demo source](../src/main/java/atlas/sorting/PrefixInsertionDemo.java) prints:

```text
insert 2 at 0: [2, 4, 3, 2], comparisons=1, shifts=1
insert 3 at 1: [2, 3, 4, 2], comparisons=2, shifts=1
insert 2 at 1: [2, 2, 3, 4], comparisons=3, shifts=2
Stats[comparisons=6, shifts=4, writes=7, swaps=0, passes=3]
```

The [separate ledger](../../worked-examples/insertion-gap-ledger.md) follows every gap state and both equal occurrences. A pass with no movement certifies only this key's insertion. It does not justify stopping before reading future keys. [1, 2, 0] needs its later pass.

## Costs follow disorder

For n values let I be the original strict inversion count. Each shift crosses exactly one earlier larger occurrence over the current key. Every original inversion has exactly one later endpoint, so it is crossed once when that endpoint is consumed. Total shifts are exactly I. The linear method uses at least I and at most I+max(0, n-1) key comparisons. Each pass can add one failed predecessor comparison unless it reaches index 0.

With n at least 1, total time is Theta(n+I), including pass overhead. Empty input takes constant work. Ordered or equal-only input has I=0 and n-1 comparisons, no shifts or writes. Distinct reverse input has I=n(n-1)/2 and quadratic work. Under a uniform random permutation of distinct keys, each positional pair is inverted with probability 1/2, giving expected I=n(n-1)/4 and quadratic expected time. No claim about every data distribution follows from that average.

The writes counter is I+M, where M counts passes whose key moves. Counters use long because pair counts can exceed signed int. Relational comparisons do not subtract keys, so signed extremes cannot overflow a key difference. Ordinary sorting uses O(1) auxiliary state. Tagged sorting also needs constant auxiliary state and a linear prevalidation scan. Trace stores two full snapshots per pass, so its retained output is O(n^2), plus the pass list. It rejects lengths above 64 before changing input. Snapshot boxing and copying are real output work, not the sorter's constant-state claim.

## Binary insertion changes search, not movement

The prefix is ordered, so binary search can find its first value strictly greater than key. Insert after equal predecessors, not before them. In the half-open search [low, high), values before low are at most key and values from high to i are greater than key. Every comparison shrinks that interval. At convergence low is the stable upper bound. Shift values [low..i) right and place key.

This uses O(n log n) key comparisons and the same exact I shifts. Worst-case total time is still O(n^2), with O(1) auxiliary storage. The provided binary variant always searches the full prefix. On ordered input it does Theta(n log n) comparisons instead of the linear variant's Theta(n), despite no array writes. An extra append check can avoid that search when the key is already at least the last prefix value, but that is a different cost schedule. Fewer comparisons is useful when comparisons dominate; it is not a universal faster-sort promise.

## Recognition, limits and alternatives

Few inversions or short ranges suggest insertion. A small value arriving at the far right can cross many predecessors in one pass, so it does not suffer bubble's one-left-step-per-forward-pass schedule. A sorted prefix alone does not guarantee cheap future work. A reverse input forces quadratic shifts, and a request for O(n log n) general sorting rules this array implementation out.

Two already sorted runs suggest merging rather than inserting each value separately. A linked list avoids array movement but still needs to locate the insertion predecessor. A stream asking only for smaller/greater counts may need a frequency index, not a materialized sorted array. [The comparison guide](../../comparisons/insertion-search-versus-movement.md) separates those choices. Later source rows for merging, inversion counting and Fenwick trees remain separate lessons.

## Tests, mistakes and revision

[Tests](../src/test/java/atlas/sorting/PrefixInsertionTest.java) check independent sorted output, exact inversion and write counts, every pass against a sorted consumed-prefix oracle, immutable snapshots, null and size rejection before mutation, tagged stability for both search modes, full signed keys, both directional examples and large ordered/reverse inputs. Counter agreement is stronger than looking at one final sorted array, but it is not a benchmark or online-judge acceptance.

Do not forget the saved key, move in the wrong direction, access index-1, shift equal keys, use a lower bound while promising stability, call every sorted prefix globally final, or give retained traces O(1) space. Do not stop after a stationary key. Do not claim binary search makes array insertion logarithmic.

[Practice](../../problem-sets/insertion-sort-practice.md) includes verified Easy 88, Medium 147 and Hard 1649 with increasing hints and separate original native Java functions. Explain why each contract changes the representation or algorithm before reading its solution. No personal solving history or online acceptance is claimed.

For revision, state the consumed-prefix invariant and explain the transient hole. Derive shifts=I and writes=I+M. Show how equals keep identity order. Explain why binary upper bound is stable but still quadratic in movement. Answer these interview questions aloud: What does a sorted prefix guarantee? Which multiset includes the saved key during a shift? Why is hole>0 checked first? Which comparison ends a pass? Can a zero-shift pass end the whole sort? When does binary insertion lose adaptivity? Why does a linked list still have a search cost?

## Source scope

Only Atlas 07.03 Insertion Sort adds source coverage. Its exact mapped techniques are Sorted Prefix Maintenance and Element Shifting. Dedicated pattern pages teach both. Optional binary search and practice extensions do not complete later rows. The source ledger records verified references and rejects an external lower-bound stability claim. No change to the PDF mapping is needed.
