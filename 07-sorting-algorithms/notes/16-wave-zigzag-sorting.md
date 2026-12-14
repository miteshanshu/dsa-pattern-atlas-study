# Wave / Zigzag Sorting

[Sorting chapter](../README.md) | [Repository](../../README.md)

## Ask for the shape, not a sorted array

A wave asks neighboring values to alternate direction. It does not ask every smaller value to appear before every larger value. For example, `[3, 5, 1, 6, 2, 4]` follows `a[0] <= a[1] >= a[2] <= a[3]...` without being sorted. I first write the exact inequalities. Some questions put peaks at even indices. Others put valleys there. Some allow equality, and others forbid it. These differences change the algorithm, not just the wording.

This source row maps to [Greedy Swapping](../../patterns/greedy-neighbor-swapping.md) and [Local Ordering](../../patterns/alternating-local-order.md). The first repairs the next edge. The second identifies which constraints must hold and which earlier constraints the repair must preserve. Neither means that every problem involving neighbors is solved by swapping once.

Read [array traversal](../../04-arrays/README.md), [comparison costs](../../02-time-and-space-complexity/README.md), [sorting](../README.md), [partitioning](05-quick-sort.md) and [selection](15-quickselect.md) first. The median variant reuses the existing tested selection class. No earlier implementation changes.

![Diagram: Local wave repair](../diagrams/16-wave-zigzag-sorting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Valley-first target<br/>3, 5, 2, 1, 6, 4"] --> B["Right index 3: need 2 at most 1<br/>Swap: 3, 5, 1, 2, 6, 4"]
 B --> C["Right index 4: need 2 at least 6<br/>Swap: 3, 5, 1, 6, 2, 4"]
 C --> D["Every neighboring edge alternates<br/>Same values, no global sorting"]
```

</details>

## Specify what may change

The non-strict operation may permute all values in place. It preserves the multiset, not original indices or the relative order of equal records. Empty and singleton arrays already satisfy either orientation. Null is rejected. Comparisons use `<` and `>` directly, so signed integer extremes do not overflow.

A copying baseline returns a new array and leaves its input alone. The two strict library operations return a boolean. True means the caller now holds a strict valley-first permutation. False means no such permutation exists and the caller's bytes are unchanged. They work on private copies before committing a result. This atomic failure policy costs linear storage. Do not describe the whole API as constant-space because one inner partition loop uses only a few indices.

## Start with a deliberately expensive oracle

For tiny arrays I can generate distinct permutations and accept the first one satisfying every edge. This is meaningful when checking strict duplicate cases or testing another method. In the worst case there are `n!` arrangements and each full predicate costs `O(n)`. Recursion and the working arrangement need `O(n)` space if I do not save all permutations. Equal-value branch pruning reduces repeated work but does not remove factorial growth in general. This is a test oracle, not the production answer.

## Sort, then swap selected adjacent pairs

For even-index peaks, sort ascending and swap `(0,1), (2,3), ...`. Each swapped pair has its larger value first. Across pair boundaries, the previous pair's smaller value cannot exceed the next pair's larger value. A trailing odd-length value is the largest and is already a peak relative to its left neighbor.

For even-index valleys, leave index zero and swap `(1,2), (3,4), ...`. The same sorted-rank argument holds with the directions reversed. This baseline costs `O(n log n)` comparisons for sorting plus a linear pass. Its output copy costs `O(n)` storage; library-sort workspace is separate and implementation-dependent. It does not promise a strict wave with duplicates.

If the input is already sorted, pair swapping alone is linear. GFG's current Wave Array asks for the lexicographically smallest peak-first wave. That extra tie-breaking contract is different from returning any wave. The local unsorted repair below does not promise lexicographic minimality. See its [separate solution](../../solutions/wave-gfg.md).

## Remove sorting with one local repair per edge

For valley-first order, edge `i-1,i` must go upward when `i` is odd and downward when `i` is even. Compare that pair. Swap only when the desired relation is broken. Then advance `i` exactly once. There is no restart and no inner shifting loop.

Why does the swap not destroy the previous edge? Suppose the current edge should go up, but its left value exceeds its right value. The previous edge went down, so the value before this pair is at least the old left value. Swapping puts an even smaller value in that left position. The previous downward relation still holds. For a current downward edge, swapping puts a larger value at the prior peak, which preserves its previous upward relation. At `i=1` there is no earlier edge to protect. The peak-first orientation is symmetric.

After iteration `i`, every edge ending at or before `i` is correct. This is the loop invariant. The next iteration only changes positions `i` and `i+1`, and the argument above preserves edge `i-1,i`. At the end, all edges are correct. There are `n-1` comparisons and at most that many swaps. Best and worst time are `O(n)` for a full pass, with `O(1)` extra state. A sorted or already-wavy input does not remove the comparisons. A whole sorted order is unnecessary work when the output contract only checks adjacent directions.

## Dry run: valley first

Start `[3, 5, 2, 1, 6, 4]`. At right index one, `3 <= 5` already holds. At index two, `5 >= 2` holds. At index three I need `2 <= 1`, so I swap and get `[3, 5, 1, 2, 6, 4]`. The preceding edge remains `5 >= 1`.

At index four I need `2 >= 6`. Swap to obtain `[3, 5, 1, 6, 2, 4]`; the preceding edge becomes `1 <= 6`, still valid. Index five already gives `2 <= 4`. The final result is a wave and contains the exact original values. The [worked ledger](../../worked-examples/wave-prefix-ledger.md) records every decision.

## Strict inequalities change the problem

Changing the predicate to `<` and `>` is not enough. `[1, 1, 2]` needs `[1, 2, 1]`, but the non-strict one-pass rule can leave `[1, 1, 2]` unchanged at its first equality. `[2, 2, 1]` has no valley-first strict arrangement at all. A count bound alone is not sufficient: two copies fit `ceil(3/2)`, but the repeated largest value cannot occupy both valleys with a larger separating peak.

A deterministic construction sorts a copy, splits it into the smallest `ceil(n/2)` values and largest `floor(n/2)` values, then reads each half backward. The smaller half fills even valleys, and the larger half fills odd peaks. For `[1, 5, 1, 1, 6, 4]`, the halves are `[1,1,1]` and `[4,5,6]`, giving `[1,6,1,5,1,4]`. Reading both halves forward can place duplicate boundary values together. Reverse order prevents that avoidable collision.

For a precise feasibility check, let sorted values be `b`, let `m=ceil(n/2)` and `k=floor(n/2)`. The construction needs `b[m-1-j] < b[n-1-j]` for each `j` from zero through `k-1`. Each peak's other valley, if present, is no larger than its left valley. These inequalities therefore prove the whole constructed wave. The code validates the final strict predicate rather than trusting a frequency shortcut.

Why is a failed construction genuinely impossible? In any valid strict wave, exchanging a smaller peak with a larger nonadjacent valley only improves both local constraints. Repeating such exchanges can put the smallest `m` ranks in valleys and the remaining ranks in peaks. Now match valleys to adjacent peaks along the alternating path. For even length, every valley can be matched. For odd length, a path matching can leave any one valley unmatched, so leave a smallest valley unmatched. The remaining `k` valley values must have distinct larger peak partners. Ordered matching is possible only if their descending ranks satisfy the inequalities above. If one fails, there are too many large valleys for the available larger peaks. This proves necessity as well as sufficiency, including duplicates.

## Median partition in a virtual order

The faster expected-time variant selects the median on a private copy, then performs three-way partitioning. Visit physical positions in order `1,3,5,0,2,4` for length six. The mapping is `(1 + 2*i) mod (n | 1)`. It visits all odd slots before all even slots. Use `long` before doubling, otherwise a large position can overflow before the modulo.

Values above the median move toward the start of this virtual order, values below it toward the end, and equal values stay between those groups. When a smaller value is swapped from the unknown region to the right side, do not advance the scan pointer. Its incoming replacement has not been inspected. Each iteration shrinks the unknown region. This partition is linear and uses constant index state.

The median separates ranks, not unique values. The virtual order distributes its equal band between the last available odd positions and the first available even positions, rather than placing a whole equality band in physically adjacent cells. With a feasible multiset, the odd peaks and even valleys receive the same rank-separated groups as the reverse-half construction. The final strict validator rejects infeasible inputs before copying back.

The existing randomized selection is expected `O(n)` and worst-case `O(n*n)`, not guaranteed linear. Adding a linear partition does not change that worst case. Our wrapper uses an `O(n)` private copy for failure preservation. The inner partition alone is in-place. A deterministic guaranteed-linear selector exists in the earlier class, with its own pivot-recursion space; it is not silently substituted here. Use the simpler sorted construction when predictable implementation and proof are more useful than expected-linear time.

## Runnable Java 17

The full class contains both orientations, sorted baseline, strict constructions, a validator, overflow-safe mapping and bounded owned traces. The trace saves a whole array after each decision, so its diagnostic cost is `O(n*n)` time and stored values, with a 48-value limit. That is not the cost of the production local-repair loop.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Adjacent order is weaker than sorted order. Equal neighbors are allowed unless strict is named. */
public final class AlternatingOrder {
    private AlternatingOrder() { }

    /** O(n) comparisons, O(1) state, mutates values. true means even positions are peaks. */
    public static void repairInPlace(int[] values, boolean evenPeaks) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            if (broken(values, i, evenPeaks)) swap(values, i - 1, i);
        }
    }

    /** Sorted baseline, input preserved. O(n log n) time and O(n) output storage. */
    public static int[] sortedWave(int[] values, boolean evenPeaks) {
        Objects.requireNonNull(values, "values");
        int[] result = values.clone();
        Arrays.sort(result);
        int start = evenPeaks ? 0 : 1;
        for (int i = start; i < result.length - 1; i += 2) swap(result, i, i + 1);
        return result;
    }

    /** Strict valley-first order, or false with the input unchanged when impossible. */
    public static boolean tryStrictSorted(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] sorted = values.clone(), result = new int[values.length];
        Arrays.sort(sorted);
        int low = (sorted.length - 1) / 2, high = sorted.length - 1;
        for (int i = 0; i < result.length; i++) {
            result[i] = sorted[(i & 1) == 0 ? low-- : high--];
        }
        if (!isAlternating(result, false, true)) return false;
        System.arraycopy(result, 0, values, 0, result.length);
        return true;
    }

    /** Expected O(n), worst O(n*n), O(n) atomic working copy. Does not promise O(1) total space. */
    public static boolean tryStrictMedian(int[] values, long seed) {
        Objects.requireNonNull(values, "values");
        if (values.length < 2) return true;
        int[] work = values.clone();
        int median = RankSelection.selectInPlace(work, work.length / 2, seed);
        int large = 0, scan = 0, small = work.length - 1;
        while (scan <= small) {
            int physical = virtualIndex(scan, work.length);
            if (work[physical] > median) {
                swap(work, virtualIndex(large++, work.length), physical);
                scan++;
            } else if (work[physical] < median) {
                swap(work, physical, virtualIndex(small--, work.length));
            } else scan++;
        }
        if (!isAlternating(work, false, true)) return false;
        System.arraycopy(work, 0, values, 0, work.length);
        return true;
    }

    /** Odd physical slots first, then even slots. long prevents overflow before modulo. */
    public static int virtualIndex(int position, int length) {
        if (length <= 0 || position < 0 || position >= length) {
            throw new IllegalArgumentException("invalid virtual position");
        }
        return (int) ((1L + 2L * position) % (length | 1L));
    }

    public static boolean isAlternating(int[] values, boolean evenPeaks, boolean strict) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            boolean up = ((i & 1) == 1) != evenPeaks;
            if (up ? (strict ? values[i - 1] >= values[i] : values[i - 1] > values[i])
                    : (strict ? values[i - 1] <= values[i] : values[i - 1] < values[i])) return false;
        }
        return true;
    }

    private static boolean broken(int[] a, int i, boolean evenPeaks) {
        boolean up = ((i & 1) == 1) != evenPeaks;
        return up ? a[i - 1] > a[i] : a[i - 1] < a[i];
    }
    private static void swap(int[] a, int i, int j) {
        int value = a[i]; a[i] = a[j]; a[j] = value;
    }

    public record Step(int right, boolean upward, boolean swapped, List<Integer> after) {
        public Step { after = List.copyOf(after); }
    }
    public record Trace(boolean evenPeaks, List<Step> steps, List<Integer> result) {
        public Trace { steps = List.copyOf(steps); result = List.copyOf(result); }
    }

    /** Owned full snapshots for at most48 values. Copying makes the trace O(n*n). */
    public static Trace trace(int[] values, boolean evenPeaks) {
        Objects.requireNonNull(values, "values");
        if (values.length > 48) throw new IllegalArgumentException("trace limit is48 values");
        int[] a = values.clone();
        List<Step> steps = new ArrayList<>();
        for (int i = 1; i < a.length; i++) {
            boolean swapped = broken(a, i, evenPeaks);
            if (swapped) swap(a, i - 1, i);
            steps.add(new Step(i, ((i & 1) == 1) != evenPeaks, swapped, boxed(a)));
        }
        return new Trace(evenPeaks, steps, boxed(a));
    }
    private static List<Integer> boxed(int[] a) { return Arrays.stream(a).boxed().toList(); }
}
```

Run from the repository root:

```sh
mvn -pl 07-sorting-algorithms -am test
java -cp 07-sorting-algorithms/target/classes atlas.sorting.AlternatingOrderDemo
```

## Choose by the requirement

If any non-strict alternating permutation is enough, use local repair. If sorted input plus the smallest peak-first answer is required, use the sorted-contract pair method. If equality is forbidden and duplicates exist, use strict rank separation. If only the count of wiggles in the original sequence is asked, do not rearrange the input. If the original indices or record stability matter, a value-only swapping method does not preserve that information automatically.

LeetCode 1968 has distinct values. A strict wave makes every interior value a local extremum, so it cannot equal the average of its neighbors. This is a sufficient construction, not a claim that all valid answers are waves. Candy is a different transfer problem: ratings must remain fixed, and candy assignments must satisfy both directions along a slope. The [comparison](../../comparisons/wave-contracts-and-local-repair.md) and [practice ladder](../problem-sets/wave-practice.md) separate those contracts.

## Boundaries and mistakes

All equal values work for non-strict order; strict arrays longer than one fail. Empty arrays are supported by the library even though the practice platforms require positive lengths. A singleton works in either mode. Negative values and integer extremes use only direct comparisons. The virtual map uses wide arithmetic; the no-average oracle compares `2L*middle` with a wide neighbor sum rather than integer division.

Do not use subtraction to compare signed extremes. Do not call a valid non-strict wave strict. Do not move the scan after swapping an unclassified value from the right. Do not claim every median selector has worst-case linear time. Do not promise constant total space for a copy-preserving wrapper. Do not call an arbitrary wave the lexicographically smallest one. Local correctness needs a proof that future repairs preserve earlier work.

## Revision and interview checks

Can I prove one swap preserves the preceding edge? Why is sorted order stronger than wave order? Which direction belongs at index zero? Why do duplicate values break a strict version? Can I exhibit an impossible multiset that passes the majority-count bound? Why does the virtual mapping need an odd modulus? Which storage belongs to the algorithm and which belongs to snapshots? Why would Candy need a second directional pass while wave repair does not?

Only this row's two mapped techniques are newly taught. Practice previews do not complete later greedy, partitioning or dynamic-programming source rows. No online acceptance or personal solving history is claimed.
