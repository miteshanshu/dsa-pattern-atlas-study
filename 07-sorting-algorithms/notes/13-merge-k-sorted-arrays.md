# Merge K Sorted Arrays

[Sorting chapter](../README.md) · [Repository root](../../README.md)

I have several sorted rows. I need one sorted result, keeping every occurrence. The useful part is that I do not need to inspect every remaining value before choosing the next one. Each row can show me its next value.

The PDF maps this row to Min Heap and K-Way Merge. They work together here. K-way merge explains which values are eligible. The min heap makes the choice among those values cheap.

## Why this exists

If sorted batches come from separate files or machines, sorting all values again ignores work already done. A cursor per source keeps that existing order useful. The same idea extends to linked-list heads and implicit sorted rows of pair sums. It does not apply directly to arbitrary unsorted rows.

## Prerequisites

Read [merge sort](04-merge-sort.md) for merging two runs and [heap sort](06-heap-sort.md) for heap order. A priority queue can expose a minimum without storing a fully sorted sequence. The [frontier guide](../patterns/one-head-per-source.md) makes that distinction explicit.

## Input and output contract

`SortedSources.heapMerge(int[][])` returns a fresh array. Rows may be empty, unequal in length, contain duplicates or contain any signed int. The outer reference and every row must be non-null. Each row must be non-decreasing. The library checks those conditions before allocating its result and rejects an unsorted row. It never changes input values or row references.

Let k be the supplied row count, r the number of nonempty rows, and N the total number of values. These are different numbers. Ten thousand empty rows still take time to inspect even when N is zero. Length accumulation uses long and rejects totals beyond Integer.MAX_VALUE. Fitting an int index does not guarantee the machine has enough memory for that array.

## Visual explanation

![Diagram: 13-merge-k-sorted-arrays](../diagrams/13-merge-k-sorted-arrays.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted rows A, B, C, D<br/>B is empty, so skip it"] --> B["First available heads<br/>A0 = -3, C0 = -3, D0 = 2"]
 B --> C["Emit A0 = -3 by row tie order<br/>Replace only A with A1 = 2"]
 C --> D["Emit C0 = -3, then C1 = 0<br/>C advances one step each time"]
 D --> E["Continue until no heads remain<br/>Result -3, -3, 0, 2, 2, 2, 7"]
```

</details>

## Start with the straightforward approaches

Flattening all rows and sorting the result works because the final sort orders the same multiset. It costs O(k+N log(1+N)) time and an N-value result. The implementation also validates rows, even though this particular sorting mechanism would not need their order. That keeps its API consistent with the other methods.

A second reference scans every current row head before writing each output value. It is easier to derive from the problem. Keep an index per supplied row, find the smallest valid head, emit it and advance only that row. Equal values keep the smaller row index because the scan replaces the winner only for a strictly smaller value. This takes O(k+Nk) time, O(k) cursor space and O(N) result space.

## The frontier invariant

At the beginning of every iteration, each row with unconsumed values contributes exactly its first unconsumed occurrence. Exhausted rows contribute none. Later values in a row are at least its head. Therefore the smallest head is no larger than any hidden value in any row.

Remove that smallest occurrence and append it. The output stays ordered. Advancing only its row restores the invariant. Each iteration consumes one occurrence, so exactly N iterations finish the merge. Duplicates are not removed. They are separate occurrences with separate source coordinates.

## The heap approach

Seed the queue with column zero from each nonempty row. Each entry stores value, row and column. Repeatedly remove the minimum, write its value, and insert the following value from that same row if it exists. At most r entries are live.

I compare value, then row, then column. This gives a deterministic order for equal occurrences. Java PriorityQueue does not promise stable equal-key ordering by itself. `Integer.compare` through comparator helpers avoids the overflow possible in `a.value - b.value`.

Do not modify a queued entry's key. The immutable occurrence record makes that rule straightforward. Heap iteration is not sorted, so the teaching trace sorts a copy of its candidates. That copy is a view of available choices, not the physical heap-array layout.

## Java implementation

The full runnable library is [SortedSources.java](../src/main/java/atlas/sorting/SortedSources.java). It contains `heapMerge`, `scanHeads`, `flattenAndSort`, `balancedMerge`, `mergeWithOrigins` and `trace`. The demonstration is [SortedSourcesDemo.java](../src/main/java/atlas/sorting/SortedSourcesDemo.java). Tests are [SortedSourcesTest.java](../src/test/java/atlas/sorting/SortedSourcesTest.java).

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;

/** Read-only merging of non-decreasing rows. Null or unsorted rows are rejected. */
public final class SortedSources {
    private SortedSources() { }
    public record Occurrence(int value, int row, int column) { }
    private static final Comparator<Occurrence> ORDER = Comparator.comparingInt(Occurrence::value)
            .thenComparingInt(Occurrence::row).thenComparingInt(Occurrence::column);
    public record Step(List<Occurrence> candidates, Occurrence emitted, List<Integer> prefix) {
        public Step { candidates = List.copyOf(candidates); prefix = List.copyOf(prefix); }
    }
    public record Trace(List<Integer> result, List<Step> steps) {
        public Trace { result = List.copyOf(result); steps = List.copyOf(steps); }
    }

    public static int[] heapMerge(int[][] rows) {
        int[] result = new int[checkedLength(rows)];
        PriorityQueue<Occurrence> heads = seed(rows);
        int write = 0;
        while (!heads.isEmpty()) {
            Occurrence next = heads.remove();
            result[write++] = next.value();
            advance(rows, heads, next);
        }
        return result;
    }

    /** Exposes the deterministic value/row/column tie policy. */
    public static List<Occurrence> mergeWithOrigins(int[][] rows) {
        checkedLength(rows);
        PriorityQueue<Occurrence> heads = seed(rows);
        List<Occurrence> result = new ArrayList<>();
        while (!heads.isEmpty()) {
            Occurrence next = heads.remove(); result.add(next);
            advance(rows, heads, next);
        }
        return List.copyOf(result);
    }

    /** Reference that ignores the fact that each row was already ordered. */
    public static int[] flattenAndSort(int[][] rows) {
        int[] result = new int[checkedLength(rows)];
        int write = 0;
        for (int[] row : rows) for (int value : row) result[write++] = value;
        Arrays.sort(result); return result;
    }

    /** Straightforward selection scans all supplied rows for each emitted value. */
    public static int[] scanHeads(int[][] rows) {
        int[] result = new int[checkedLength(rows)];
        int[] positions = new int[rows.length];
        for (int write = 0; write < result.length; write++) {
            int best = -1;
            for (int r = 0; r < rows.length; r++) {
                if (positions[r] < rows[r].length && (best < 0
                        || rows[r][positions[r]] < rows[best][positions[best]])) best = r;
            }
            result[write] = rows[best][positions[best]++];
        }
        return result;
    }

    /** Adjacent nonempty groups are merged in rounds, not into one growing accumulator. */
    public static int[] balancedMerge(int[][] rows) {
        checkedLength(rows);
        List<int[]> level = new ArrayList<>();
        for (int[] row : rows) if (row.length > 0) level.add(row);
        if (level.isEmpty()) return new int[0];
        if (level.size() == 1) return level.get(0).clone();
        while (level.size() > 1) {
            List<int[]> next = new ArrayList<>();
            for (int i = 0; i < level.size(); i += 2) {
                next.add(i + 1 < level.size() ? mergeTwo(level.get(i), level.get(i + 1)) : level.get(i));
            }
            level = next;
        }
        return level.get(0);
    }

    /** Teaching snapshots are sorted views, not PriorityQueue iterator order. */
    public static Trace trace(int[][] rows) {
        int total = checkedLength(rows);
        if (total > 48 || rows.length > 48) throw new IllegalArgumentException("Trace limit is 48 rows and values");
        PriorityQueue<Occurrence> heads = seed(rows);
        List<Integer> output = new ArrayList<>();
        List<Step> steps = new ArrayList<>();
        while (!heads.isEmpty()) {
            List<Occurrence> candidates = new ArrayList<>(heads); candidates.sort(ORDER);
            Occurrence next = heads.remove(); output.add(next.value());
            steps.add(new Step(candidates, next, output));
            advance(rows, heads, next);
        }
        return new Trace(output, steps);
    }

    private static PriorityQueue<Occurrence> seed(int[][] rows) {
        PriorityQueue<Occurrence> heads = new PriorityQueue<>(ORDER);
        for (int r = 0; r < rows.length; r++) if (rows[r].length > 0)
            heads.offer(new Occurrence(rows[r][0], r, 0));
        return heads;
    }
    private static void advance(int[][] rows, PriorityQueue<Occurrence> heads, Occurrence previous) {
        int r = previous.row(), c = previous.column() + 1;
        if (c < rows[r].length) heads.offer(new Occurrence(rows[r][c], r, c));
    }
    private static int[] mergeTwo(int[] left, int[] right) {
        int[] output = new int[left.length + right.length];
        int i = 0, j = 0, w = 0;
        while (i < left.length && j < right.length)
            output[w++] = left[i] <= right[j] ? left[i++] : right[j++];
        while (i < left.length) output[w++] = left[i++];
        while (j < right.length) output[w++] = right[j++];
        return output;
    }
    private static int checkedLength(int[][] rows) {
        Objects.requireNonNull(rows, "rows");
        long total = 0;
        for (int[] row : rows) {
            Objects.requireNonNull(row, "row"); total += row.length;
            if (total > Integer.MAX_VALUE) throw new IllegalArgumentException("Result cannot use an int array index");
            for (int i = 1; i < row.length; i++) if (row[i - 1] > row[i])
                throw new IllegalArgumentException("Rows must be non-decreasing");
        }
        return (int) total;
    }
}
```

## Detailed dry run

Use rows A=[-3,2,2], B=[], C=[-3,0,7], D=[2]. Coordinates below use row letters and zero-based columns. The frontier column is a sorted view before removal.

| Emission | Available heads | Chosen |
| --- | --- | --- |
| 0 | A0=-3, C0=-3, D0=2 | A0=-3 |
| 1 | C0=-3, A1=2, D0=2 | C0=-3 |
| 2 | C1=0, A1=2, D0=2 | C1=0 |
| 3 | A1=2, D0=2, C2=7 | A1=2 |
| 4 | A2=2, D0=2, C2=7 | A2=2 |
| 5 | D0=2, C2=7 | D0=2 |
| 6 | C2=7 | C2=7 |

After emission zero, only A advances. Its replacement is 2. C remains at -3 until emission one. The final result is [-3,-3,0,2,2,2,7]. All seven input occurrences appear once. B never enters the queue.

## Balanced pairwise merging is an alternative

Merge adjacent nonempty rows in rounds. With an odd count, carry the last run unchanged to the next round. Each value participates in at most ceil(log2 r) two-run merges. The implementation removes empty rows from the round list first and returns a clone when only one row remains.

This is a separate algorithm, not a phase after the heap. It can be a good fit for arrays and sequential reads. It needs materialised intermediate runs. Repeatedly merging the whole accumulated result with the next row is different and can cost O(Nr). Read the [comparison](../../comparisons/frontier-heap-vs-merge-rounds.md).

## Complexity

Validation costs O(k+N). Seeding with repeated offers costs O(k+r log(1+r)). N removals and at most N-r replacements cost O(N log(1+r)). Since r is at most N for nonempty input, total time is O(k+N log(1+r)). The result costs O(N), and the live frontier costs O(r). The N immutable queue entries allocated over time are not all live at once.

For r=0, the cost is O(k). For r=1, output and validation are linear. The log(1+r) notation avoids pretending either case costs zero. Balanced rounds also take O(k+N log(1+r)) time, with O(N+r) peak auxiliary storage including intermediate arrays and row lists, in addition to the inputs. This is peak live algorithmic storage, not cumulative allocation volume or guaranteed garbage-collection timing.

The trace is intentionally not the fast algorithm's complexity. It saves output prefixes and sorted candidate copies at each of N steps. With r active sources, time is O(k+N+Nr log(1+r)+N²) and retained data O(Nr+N²). It is capped at 48 rows and 48 values. Its immutable lists own their snapshots.

## Pattern recognition and failure conditions

Several already sorted sources plus a global next minimum suggests a one-head-per-source frontier. A nearly sorted single array instead uses a displacement bound to decide what is eligible. These are different guarantees even though both can use a small heap. See [nearly sorted arrays](12-sort-nearly-sorted-array.md).

If rows are unsorted, a hidden value can be smaller than its row head and the proof fails. Sort each row first, use flatten-and-sort, or reject the input. If new sources can arrive with earlier values after output has been emitted, a static merge frontier alone cannot promise global order. A streaming system needs an additional arrival guarantee.

## Edge cases and mistakes

Empty outer input and all-empty rows return a fresh empty array. One row still produces a fresh result. Negative values and int extremes are ordinary comparator inputs. Equal values are preserved, not put into a set. Input row aliasing is safe because this implementation reads only. Concurrent input mutation is outside the contract.

Do not seed row[0] before checking its length. Do not advance every source after one emission. Do not iterate the queue as the answer. Do not call O(r) heap storage the total space when the API returns an N-value array. Do not assume k means the requested result count in every problem. In LeetCode 373 it does, while the k in k-way merge counts sources.

## Practice

The [practice set](../problem-sets/multiway-practice.md) has verified Easy 88, Medium 373 and Hard 23, increasing hints, and separate original native solutions. 88 isolates the two-source merge primitive. 373 makes each implicit row a sequence of pair sums. 23 replaces array indices with linked-list successors. None is described as the exact ragged-array API above.

## Revision notes

The frontier has one first-unconsumed value per active source. Its minimum is globally safe. Advance only the winning source. Distinguish k, r and N, preserve duplicates, and account for output memory. Source order is an explicit tie policy, not automatic heap stability.

## Interview questions

Why can a row hide all but one value? Give the row-order argument, not just a heap slogan. What breaks when a row is unsorted? A later smaller value is hidden. What if all values are equal? All occurrences still appear; the comparator chooses their origin order. Can I return early after a requested count? Yes for a prefix variant, but the current checked API still validates all rows before merging. Can I merge without an N-value output? A callback or stream interface can emit values, but that is a different contract.

## Related concepts

[Merge sort](04-merge-sort.md), [heap sort](06-heap-sort.md), [nearly sorted arrays](12-sort-nearly-sorted-array.md), [K-way merge guide](../patterns/k-way-merge-cursors.md), [worked example](../../worked-examples/merge-sources-ledger.md).
