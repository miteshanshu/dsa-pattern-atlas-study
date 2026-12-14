# Quickselect

[Sorting chapter](../../07-sorting-algorithms/README.md) | [Repository root](../../README.md)

## Find one sorted position without sorting everything

If I only need the fourth smallest value, sorting the whole array does more work than the question asks for. Quickselect arranges values around a pivot and follows only the part that can contain that position. It leaves the other part alone. This is the difference from [quicksort](05-quick-sort.md), which keeps both sides because it needs a complete order.

The source maps Partitioning and Selection Algorithm to this row. Read [arrays](../../04-arrays/README.md), [binary search boundaries](../../06-searching-algorithms/notes/05-lower-bound.md) and [cost analysis](../../02-time-and-space-complexity/README.md) first. The [partition guide](../../patterns/three-region-rank-partition.md) proves the local rearrangement. The [selection guide](../../patterns/one-active-rank-interval.md) explains why one side can be discarded. These are separate reasoning steps, not two interchangeable names.

For `[7, 2, 7, 4, 1, 7, 9]`, sorted index 3 contains 7. Duplicates count as positions. The fifth smallest is still 7, while the fifth distinct value is 9. Those are different questions. The library accepts a zero-based ascending rank. A one-based kth smallest becomes `k - 1`. A one-based kth largest becomes `n - k`. Convert once before selection.

![Diagram: 15-quickselect](../diagrams/15-quickselect.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values: 7, 2, 7, 4, 1, 7, 9<br/>Target rank 3, pivot 7"] --> B["Partitioned: 2, 4, 1 | 7, 7, 7 | 9<br/>Equal band: indices 3 through 5"]
 B --> C["Rank 3 lies in equal band<br/>Return 7, sides need not be sorted"]
```

</details>

## Start with the simpler alternatives

Clone and sort is a useful baseline. It gives every order statistic after O(n log(n+1)) sorting time and O(n) owned-copy space. For repeated rank queries on unchanged data, that full order can be worth keeping. A size-k heap handles a stream in O(n log(k+1)) time and O(k) space. Quickselect needs random access to a finite working array, so it does not replace the streaming heap.

Repeatedly scanning for a minimum can find the kth value after O(nk) work, but repeated values make naive removal rules unsafe. Removing every copy of the minimum changes positional rank into distinct rank. Sorting is a cleaner baseline oracle. [The comparison](../../comparisons/rank-selection-sort-heap.md) separates these alternatives rather than treating them as consecutive stages.

## Partition into three half-open regions

The active interval is `[lo, hi)`. The pivot is copied as a value before swaps. During the scan, `[lo, lt)` is smaller, `[lt, i)` equals the pivot, `[i, gt)` is unknown and `[gt, hi)` is larger. Initially the first two known regions and the larger region are empty.

A smaller value swaps into `lt`, then both `lt` and `i` advance. An equal value only advances `i`. A larger value swaps with `--gt`, but `i` must stay still. The value arriving from the right has not been classified. Advancing `i` there can skip an unknown value. Every branch shortens the unknown region, so the scan terminates.

At the end, `[lt, gt)` contains all active copies of the pivot. It is nonempty because the pivot came from the interval. If rank is below `lt`, set `hi = lt`. If rank is at least `gt`, set `lo = gt`. Otherwise the answer equals the pivot. The target rank stays an absolute array index. Do not subtract `gt` unless the implementation also changes to a sliced-array rank convention.

## Why throwing a side away is safe

Before partition, values left of `lo` are no greater than active candidates, and values at or beyond `hi` are no smaller. Partition preserves that boundary ordering. Every active value below the equal band is less than its pivot, and every value above it is greater. This places the equal band at exactly those sorted positions, even though neither side is sorted internally.

A target outside the band can only be in the chosen side. A target inside the band has the pivot value at its sorted position. On a continuation, the nonempty equal band is discarded along with the other side, so the active length strictly decreases. Correctness needs this ordering argument, not a belief that the pivot will be near the middle.

## Trace real values

The diagnostic uses the first active value as pivot to make the example repeatable. Starting with the seven values above and rank 3, pivot 7 produces `[2, 4, 1, 7, 7, 7, 9]`. The equal band is `[3, 6)`, so rank 3 is done. The prefix `[2, 4, 1]` is not sorted. That does not affect the answer.

For rank 1, the same first step keeps `[0, 3)`. Pivot 2 then gives `[1, 2, 4, 7, 7, 7, 9]` with equal band `[1, 2)`. Rank 1 is done with value 2. The [worked trace](../../worked-examples/quickselect-equal-band.md) also checks the right-side decision and a common off-by-one error.

## Runnable Java 17

The full [library](../src/main/java/atlas/sorting/RankSelection.java) follows. `selected` preserves the input by cloning. `selectInPlace` mutates it. Both take an explicit seed so runs are reproducible. `selectGuaranteedInPlace` uses groups of five for a different worst-case guarantee. `smallest` returns exactly k values, in unspecified order, including the needed number of duplicates. `trace` is a capped diagnostic, not a fast selection call.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.SplittableRandom;

/** Selection counts duplicates as separate positions. Selection does not promise sorted output. */
public final class RankSelection {
    private RankSelection() { }

    /** Zero-based ascending rank, input preserved, expected O(n), worst O(n*n). */
    public static int selected(int[] values, int rank, long seed) {
        check(values, rank);
        return selectRandom(values.clone(), rank, new SplittableRandom(seed));
    }

    /** Same rank contract, mutates the input, O(1) auxiliary selection state. */
    public static int selectInPlace(int[] values, int rank, long seed) {
        check(values, rank);
        return selectRandom(values, rank, new SplittableRandom(seed));
    }

    /** Deterministic worst-case O(n), mutates input, O(log n) pivot-recursion stack. */
    public static int selectGuaranteedInPlace(int[] values, int rank) {
        check(values, rank);
        return guaranteed(values, 0, values.length, rank);
    }

    /** Returns an unsorted copy containing exactly k smallest values, including ties. */
    public static int[] smallest(int[] values, int k, long seed) {
        Objects.requireNonNull(values, "values");
        if (k < 0 || k > values.length) throw new IllegalArgumentException("invalid count");
        if (k == 0) return new int[0];
        int[] work = values.clone();
        if (k < work.length) selectRandom(work, k - 1, new SplittableRandom(seed));
        return Arrays.copyOf(work, k);
    }

    private static void check(int[] values, int rank) {
        Objects.requireNonNull(values, "values");
        if (rank < 0 || rank >= values.length) throw new IllegalArgumentException("invalid rank");
    }

    private static int selectRandom(int[] a, int rank, SplittableRandom random) {
        int lo = 0, hi = a.length;
        while (hi - lo > 1) {
            int pivot = a[lo + random.nextInt(hi - lo)];
            Band band = partition(a, lo, hi, pivot);
            if (rank < band.from()) hi = band.from();
            else if (rank >= band.until()) lo = band.until();
            else return a[rank];
        }
        return a[lo];
    }

    private record Band(int from, int until) { }

    /** Half-open regions [lo,lt)<pivot, [lt,i)==pivot, [i,gt) unknown, [gt,hi)>pivot. */
    private static Band partition(int[] a, int lo, int hi, int pivot) {
        int lt = lo, i = lo, gt = hi;
        while (i < gt) {
            if (a[i] < pivot) swap(a, lt++, i++);
            else if (a[i] > pivot) swap(a, i, --gt); // inspect the incoming value again
            else i++;
        }
        return new Band(lt, gt);
    }

    private static int guaranteed(int[] a, int lo, int hi, int rank) {
        while (hi - lo > 16) {
            int pivot = medianOfMedians(a, lo, hi);
            Band band = partition(a, lo, hi, pivot);
            if (rank < band.from()) hi = band.from();
            else if (rank >= band.until()) lo = band.until();
            else return a[rank];
        }
        insertionSort(a, lo, hi);
        return a[rank];
    }

    private static int medianOfMedians(int[] a, int lo, int hi) {
        int count = 0, start = lo;
        while (start < hi) {
            int end = start + Math.min(5, hi - start);
            insertionSort(a, start, end);
            swap(a, lo + count, start + (end - start) / 2);
            count++;
            start = end;
        }
        // Only the compressed median prefix is selected recursively.
        return guaranteed(a, lo, lo + count, lo + count / 2);
    }

    private static void insertionSort(int[] a, int lo, int hi) {
        for (int i = lo + 1; i < hi; i++) {
            int value = a[i], j = i;
            while (j > lo && a[j - 1] > value) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = value;
        }
    }

    private static void swap(int[] a, int i, int j) {
        int value = a[i]; a[i] = a[j]; a[j] = value;
    }

    public record Step(int lo, int hi, int pivot, int equalFrom, int equalUntil,
                       List<Integer> after, String next) {
        public Step { after = List.copyOf(after); }
    }
    public record Trace(int rank, int answer, List<Step> steps, List<Integer> after) {
        public Trace { steps = List.copyOf(steps); after = List.copyOf(after); }
    }

    /** First-active-value pivots make dry runs repeatable, not expected-linear. Max 48 values. */
    public static Trace trace(int[] values, int rank) {
        check(values, rank);
        if (values.length > 48) throw new IllegalArgumentException("trace limit is 48 values");
        int[] a = values.clone();
        List<Step> steps = new ArrayList<>();
        int lo = 0, hi = a.length;
        while (lo < hi) {
            int pivot = a[lo];
            Band b = partition(a, lo, hi, pivot);
            String next = rank < b.from() ? "left" : rank >= b.until() ? "right" : "done";
            steps.add(new Step(lo, hi, pivot, b.from(), b.until(), boxed(a), next));
            if (next.equals("done")) return new Trace(rank, a[rank], steps, boxed(a));
            if (next.equals("left")) hi = b.from();
            else lo = b.until();
        }
        throw new AssertionError("valid rank cannot leave its active interval");
    }

    private static List<Integer> boxed(int[] a) {
        return Arrays.stream(a).boxed().toList();
    }
}
```

Run `mvn -B clean verify` from the root, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.RankSelectionDemo`. The [tests](../src/test/java/atlas/sorting/RankSelectionTest.java) compare every rank with sorting, check partition inequalities and multisets, inspect trace intervals, test native practice examples and run large sorted, reverse, equal and extreme-value arrays.

## Derive the cost instead of calling it always linear

Each partition scans its active interval once. Good reductions give n + n/2 + n/4 + ... work, which is O(n). Independent uniform random pivot choices give expected O(n) work for any fixed input. They do not force every split to be balanced. Unlucky choices can leave lengths n, n-1, n-2 and so on, giving O(n²) worst-case time.

To justify the expectation, call a pivot good when its position in a sorted ordering lies in the middle half. At least half the possible pivot positions are good, allowing integer rounding. A good pivot leaves at most about three quarters of the active values in either strict side. The expected number of trials before a good reduction is bounded by a constant, and each failed trial costs no more than the current interval length. Summing expected phase costs gives O(n) + O(3n/4) + O((3/4)²n) and therefore O(n). With ties, imagine breaking equal values into a fixed order only for this probability argument. The actual three-way method discards the whole equal band, so its remaining strict side is no larger.

A fixed seed makes a reproducible sequence. It is not a deterministic worst-case safeguard, and the expectation is over randomized pivot choices, not a promise about one chosen seed. Three-way partitioning makes all-equal data finish in one pass. It does not eliminate bad sequences on distinct data.

The iterative random method holds only indices, a pivot, a constant-size band and generator state, so selection itself needs O(1) auxiliary space. The preserving wrapper adds an O(n) clone. `smallest` adds that clone plus its O(k) output. `trace` retains a whole n-value snapshot per step. At most n nonempty pivot bands are removed, so its worst-case work and retained space are O(n²), capped at 48 input values.

The deterministic method sorts constant-size groups of five, compacts their medians, selects a median from that prefix and partitions around it. Apart from one incomplete group and rounding, about three tenths of values lie on each non-strict side. A continued strict side has at most 7n/10 + O(1) elements. The recurrence T(n) <= T(ceil(n/5)) + T(7n/10 + O(1)) + O(n) is linear because the recursive fractions sum below one. Its pivot-recursion stack is O(log n); the main target side is handled by a loop. This is a separate method with extra pivot work, not a claim that ordinary random quickselect has the same guarantee.

The deterministic counting argument also permits duplicates. Of the full groups whose median is at most the pivot, each contributes at least three values at most the pivot; the symmetric statement holds for at least the pivot. One incomplete group and rounding only change a constant. Continuing right discards every value at most the pivot, and continuing left discards every value at least it. Equal values therefore help the discard bound rather than weakening it. Compacting medians by swaps preserves the multiset; each destination is in an already processed group, so it does not disturb a future unsorted group.

## Boundaries and wrong turns

Null is rejected. An empty array has no valid rank. Invalid ranks are checked before any mutation. A one-value array returns that value. Negative and extreme signed integers work because comparisons use `<` and `>`, not subtraction. The top-k count may be zero even though a scalar rank may not refer to an empty input.

A partition boundary returned by a Hoare split is not automatically a pivot's final sorted position. It cannot be dropped into a pivot-final-index selection template. This implementation returns an equal interval with its own postcondition. Likewise, binary search on an index needs pre-existing order, while quickselect creates a weaker order by moving data.

## Practice, recognition and revision

The [practice set](../problem-sets/quickselect-practice.md) uses verified 215, 973 and 347. These are all Medium in the checked source. There is no made-up Easy or Hard exercise added to fill a difficulty label. Each has its own original explanation and independently compiled Java class.

For revision, convert third largest in seven values into an ascending index. Explain why the incoming value after a right swap stays unknown. Show why an equal band can answer several ranks. Describe a question where a heap is better. State the difference between the preserving wrapper's space and the in-place method's space. Finally, distinguish uniform-random expected linear work from the groups-of-five worst-case guarantee. Wave / Zigzag Sorting remains a later unfinished source row.
