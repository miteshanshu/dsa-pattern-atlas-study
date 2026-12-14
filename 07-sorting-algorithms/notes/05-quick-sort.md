# Quick Sort

![Diagram: 05-quick-sort](../diagrams/05-quick-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose a pivot value inside the range"] --> B["Partition into less, equal and greater"]
 B --> C["Equal band is finished"]
 C --> D["Recurse only on the smaller side"]
 D --> E["Loop on the larger side in the same frame"]
 E --> F["Stop when each unfinished range has at most one value"]
```

</details>

Quick sort decides which side of a pivot each value belongs to. It then sorts the two unfinished sides. Unlike merge sort, the main rearrangement happens before the recursive work. There is no final merge.

I keep the pivot value separate from its original slot. Swaps can move that occurrence. Comparing against a changing array slot would change the question halfway through partitioning.

Read [arrays](../../04-arrays/README.md), recursion and its base case, [complexity](../../02-time-and-space-complexity/README.md) and [merge sort](04-merge-sort.md) first. The source maps **Partitioning**, **Pivot Selection** and **Divide and Conquer** here. Each has a separate guide. The later Quickselect row is still a separate lesson.

## Recognise the pattern

An unordered array needs a complete comparison-based ordering. A pivot can divide it into independent value ranges, and moving values in place is allowed. That makes quick sort worth considering. A requirement to preserve equal-key order points toward stable merge sort instead. A strict worst-case time bound rules out this plain quick sort, including its randomized policy. Randomness changes the expected work, not the worst possible work.

If the request only asks for even values before odd values, stop after one partition. If it asks for a single rank, sorting both sides does unnecessary work. That is the selection problem, not evidence that its later source row is finished.

## Start with a simpler approach

Repeatedly selecting the smallest remaining value sorts an array with quadratic comparisons and constant auxiliary state. [Selection sort](02-selection-sort.md) explains that baseline. Quick sort tries to avoid repeatedly scanning nearly the whole remainder. A useful pivot removes a whole equal band and separates independent smaller problems. Good balance produces logarithmic levels with linear work per level.

## Derive the four regions

Use a half-open active range `[lo, hi)`. At every partition step maintain these regions.

| Region | Meaning |
| --- | --- |
| `[lo, lt)` | Strictly smaller than pivot |
| `[lt, scan)` | Equal to pivot |
| `[scan, gt)` | Not examined yet |
| `[gt, hi)` | Strictly greater than pivot |

Initially the first two and last regions are empty. When `a[scan]` is smaller, exchange it with `a[lt]` and move both boundaries. The displaced item was equal, unless both positions were the same. When it is equal, only move scan. When it is greater, decrease gt and exchange with that slot. Do not move scan then. The replacement came from the unknown region.

Every branch reduces `gt-scan` by one. A partition of m values therefore examines exactly m values in this implementation, including the pivot occurrence. When scan meets gt, the unknown region is empty. The pivot came from this range, so the equal band is nonempty.

## Why recursive sorting is correct

Partitioning keeps every occurrence because it only swaps. It places every left value below every equal value, and every right value above every equal value. Neither side is necessarily intern ally sorted. Inductively sort both sides, leave the equal band alone, and the whole range is sorted. Both unfinished ranges are strictly shorter because at least one pivot occurrence was removed.

The code recurses into the smaller side and loops over the larger side. Each nested recursive range is at most half of its caller's active range. Thus the stack is O(log n) in the worst case, even when the time is quadratic. Calling the smaller side first and then recursively calling the larger side would not give this guarantee. Java does not promise tail-call elimination.

## Pivot choices are different promises

| Policy | How the value is selected | What it does not promise |
| --- | --- | --- |
| FIRST | First active value | Balance on ordered/adversarial data |
| MEDIAN_OF_THREE | Median value among first, middle, last | A true median or worst-case n log n time |
| RANDOM | Uniform random active index using supplied seeded generator | Elimination of unlucky quadratic executions |

Median-of-three uses three `Integer.compare` calls here. Index arithmetic uses `lo + (hi-lo)/2`, and comparisons never subtract keys. A seed makes traces repeatable. It is not a cryptographic defense against hostile data or an assertion of independent ideal randomness across known executions.

## Working implementation

`sort` mutates the array. `sortRange` changes only its selected half-open range. Nulls, malformed ranges, missing policy and trace lengths over 64 are rejected before writes. Empty and singleton sorts do nothing. A standalone partition needs a nonempty range and a pivot index inside it.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/** A half-open equal band is finished; partitioning does not sort the sides. */
public final class PivotPartition {
    private PivotPartition() { }
    public enum Policy { FIRST, MEDIAN_OF_THREE, RANDOM }
    public record Band(int lessEnd, int greaterStart, int pivot) { }
    public record Work(long keyComparisons, long examined, long swaps,
                       long partitions, int maxFrames) { }
    public record Step(int lo, int hi, Band band, List<Integer> before,
                       List<Integer> after) {
        public Step { before = List.copyOf(before); after = List.copyOf(after); }
    }
    public record Trace(Work work, List<Step> steps, List<Integer> result) {
        public Trace { steps = List.copyOf(steps); result = List.copyOf(result); }
    }
    private static final class Counter {
        long comparisons, examined, swaps, partitions;
        int maxFrames;
        Work result() { return new Work(comparisons, examined, swaps, partitions, maxFrames); }
    }
    public static Work sort(int[] values, Policy policy, long seed) {
        Objects.requireNonNull(values);
        return sortRange(values, 0, values.length, policy, seed);
    }
    public static Work sortRange(int[] a, int lo, int hi, Policy policy, long seed) {
        checkRange(a, lo, hi); Objects.requireNonNull(policy);
        Counter c = new Counter();
        if (hi - lo > 1) drive(a, lo, hi, policy, new Random(seed), c, null, 1);
        return c.result();
    }
    /** A valid pivot index belongs to the nonempty range. Invalid input never writes. */
    public static Band partition(int[] a, int lo, int hi, int pivotIndex) {
        checkRange(a, lo, hi);
        if (pivotIndex < lo || pivotIndex >= hi)
            throw new IllegalArgumentException("pivot outside range");
        return band(a, lo, hi, a[pivotIndex], new Counter());
    }
    public static Trace trace(int[] a, Policy policy, long seed) {
        Objects.requireNonNull(a); Objects.requireNonNull(policy);
        if (a.length > 64) throw new IllegalArgumentException("trace limit is 64 values");
        Counter c = new Counter(); List<Step> steps = new ArrayList<>();
        if (a.length > 1) drive(a, 0, a.length, policy, new Random(seed), c, steps, 1);
        return new Trace(c.result(), steps, snapshot(a));
    }
    private static void drive(int[] a, int lo, int hi, Policy policy, Random random,
                              Counter c, List<Step> steps, int frames) {
        c.maxFrames = Math.max(c.maxFrames, frames);
        while (hi - lo > 1) {
            int pivot = choose(a, lo, hi, policy, random, c);
            List<Integer> before = steps == null ? null : snapshot(a);
            Band b = band(a, lo, hi, pivot, c);
            if (steps != null) steps.add(new Step(lo, hi, b, before, snapshot(a)));
            int left = b.lessEnd() - lo, right = hi - b.greaterStart();
            // Only the smaller side gets a frame. The larger side reuses this one.
            if (left < right) {
                if (left > 1) drive(a, lo, b.lessEnd(), policy, random, c, steps, frames + 1);
                lo = b.greaterStart();
            } else {
                if (right > 1) drive(a, b.greaterStart(), hi, policy, random, c, steps, frames + 1);
                hi = b.lessEnd();
            }
        }
    }
    private static Band band(int[] a, int lo, int hi, int pivot, Counter c) {
        int lt = lo, scan = lo, gt = hi;
        c.partitions++;
        while (scan < gt) {
            c.examined++;
            int order = compare(a[scan], pivot, c);
            if (order < 0) swap(a, lt++, scan++, c);
            else if (order > 0) swap(a, scan, --gt, c);
            else scan++;
        }
        return new Band(lt, gt, pivot);
    }
    private static int choose(int[] a, int lo, int hi, Policy policy, Random r, Counter c) {
        if (policy == Policy.FIRST) return a[lo];
        if (policy == Policy.RANDOM) return a[lo + r.nextInt(hi - lo)];
        int x = a[lo], y = a[lo + (hi - lo) / 2], z = a[hi - 1];
        if (compare(x, y, c) > 0) { int hold = x; x = y; y = hold; }
        if (compare(y, z, c) > 0) { y = z; }
        return compare(x, y, c) > 0 ? x : y;
    }
    private static int compare(int x, int y, Counter c) {
        c.comparisons++;
        return Integer.compare(x, y);
    }
    private static void swap(int[] a, int i, int j, Counter c) {
        if (i == j) return;
        int hold = a[i]; a[i] = a[j]; a[j] = hold; c.swaps++;
    }
    private static void checkRange(int[] a, int lo, int hi) {
        Objects.requireNonNull(a);
        if (lo < 0 || hi < lo || hi > a.length)
            throw new IllegalArgumentException("invalid half-open range");
    }
    private static List<Integer> snapshot(int[] a) {
        return Arrays.stream(a).boxed().toList();
    }
}
```

## Dry run with duplicates

For `[3,1,3,5,2,3]`, FIRST chooses 3. Initially `(lt,scan,gt)=(0,0,6)`.

| Examined value | Action | Array after action | New boundaries |
| --- | --- | --- | --- |
| 3 | Advance scan | `[3,1,3,5,2,3]` | `(0,1,6)` |
| 1 | Swap 0 and 1 | `[1,3,3,5,2,3]` | `(1,2,6)` |
| 3 | Advance scan | `[1,3,3,5,2,3]` | `(1,3,6)` |
| 5 | Swap 3 and 5, keep scan | `[1,3,3,3,2,5]` | `(1,3,5)` |
| 3 | Advance scan | `[1,3,3,3,2,5]` | `(1,4,5)` |
| 2 | Swap 1 and 4 | `[1,2,3,3,3,5]` | `(2,5,5)` |

The equal band is `[2,5)`. The left side still needs sorting, even though this example happens to leave it ordered. The right side has one value. The next partition processes `[1,2]`. Run `PivotPartitionDemo` for the actual partition ledger and work totals.

## Cost model and limits

One partition is Theta(m). Uniform random pivots give expected O(n log n) total time for arbitrary fixed input, with duplicates no worse. Balanced distinct-key partitions give Theta(n log n). Bad pivots on distinct keys give Theta(n squared). Three-way partitioning on an all-equal array is Theta(n), with one partition, n examined values and no exchanges.

The ordinary sort uses O(log n) stack and O(1) state per frame, with no array buffer. It is not O(1) total auxiliary space. The optional trace snapshots entire arrays before and after each partition. At most n-1 partitions make that O(n squared) retained values in the worst case; tracing is limited to 64 values and is not the ordinary sort's space bound.

Work counts are structural, not timings. `examined` counts partition iterations, `keyComparisons` counts `Integer.compare` calls including pivot sampling, `swaps` excludes self-exchanges, and `maxFrames` counts simultaneous nontrivial drive frames. Two writes occur per counted exchange. Validation, RNG internals and trace construction are excluded. A median-of-three run has `keyComparisons = examined + 3*partitions`.

## Mistakes and boundary checks

Do not increment scan after a greater-value swap. Do not recurse into the equal band. Do not mix a Hoare boundary with a Lomuto final-index recursion rule. Do not use `a[x]-a[y]` to compare full signed ints. Do not describe swapping partition as stable. Equal values can cross while unrelated values move, even when equal values are never directly exchanged.

Tests cover empty/singleton, every ternary array through length 10, all pivot policies, signed extrema, ordered/reverse/organ-pipe data, every pivot in every subrange of bounded inputs, rejected metadata before writes, detached immutable traces and 200003 random values. A descending FIRST run demonstrates quadratic examined work with only one frame. See the test source for exact counts rather than treating small JUnit method totals as individual input counts.

## Practice and related approaches

[Partition practice](../../problem-sets/quick-partition-practice.md) contains verified Easy 905, Medium 75 and Hard 315. Their explanations separate one-pass classification from full sorting and from stable index-aware counting. See [four-region partitioning](../../patterns/four-region-partitioning.md), [pivot selection](../../patterns/quick-pivot-selection.md), [divide and conquer](../../patterns/partition-divide-and-conquer.md), [contracts comparison](../../comparisons/quick-partition-contracts.md) and [worked ledger](../../worked-examples/quick-partition-ledger.md).

## Revision and interview checks

Why must the pivot be saved as a value? Why is the equal band nonempty? Which branch keeps scan fixed? Why are the two remaining ranges independent? How can one stack frame still do quadratic work? Why does a deterministic sample median not guarantee balanced partitions? Which API returns a final index, a boundary or a band? Answer these from the invariants before memorising the code.

## Sources

[Princeton quicksort](https://algs4.cs.princeton.edu/23quicksort/), its [three-way implementation](https://algs4.cs.princeton.edu/23quicksort/Quick3way.java.html), [Open Data Structures](https://opendatastructures.org/ods-java/11_1_Comparison_Based_Sorti.html) and [Princeton study guide](https://www.cs.princeton.edu/courses/archive/fall20/cos226/lectures/study/23Quicksort.html) support the partition, expected time and pivot discussion. The smaller-side stack bound is proved above and checked by this implementation's counters. Java 17 Arrays is library context, not a claim that this teaching implementation is Java's production sort.

[Sorting chapter](../README.md) | [Repository root](../../README.md)
