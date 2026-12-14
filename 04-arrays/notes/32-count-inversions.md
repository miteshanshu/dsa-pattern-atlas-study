# Count Inversions

[Arrays](../README.md) | [Root](../../README.md)

## Topic introduction

An inversion is a pair of positions i and j where i < j but a[i] > a[j]. The values disagree with increasing position order. Equal values are not inversions. In [3,1,2,1], the first 3 forms three pairs and 2 forms one more with the last 1. The answer is four, even though the value 1 occurs twice.

Source row 04.32 maps **Modified Merge Sort** and **Fenwick Tree**. I teach both separately in the [merge-count guide](../../patterns/modified-merge-sort-inversions.md) and [rank-frequency guide](../../patterns/fenwick-inversion-counting.md). One groups pairs while merging sorted index halves. The other counts smaller suffix values using compressed ranks. Neither needs to list every pair.

## Why this concept exists

The number of out-of-order pairs measures something that checking whether an array is sorted cannot. A sorted array has zero. A strictly decreasing array with n distinct items has n(n-1)/2. The count also gives the minimum adjacent swaps needed to sort. Swapping an adjacent out-of-order pair removes exactly one inversion and changes no other pair order. Every unsorted array has an adjacent descent, so repeating this step reaches sorted order in exactly that many swaps. No adjacent swap can remove more than one inversion. It is not the minimum number of arbitrary swaps.

This is also a useful recognition step. A condition joins an earlier index with a smaller later value. I can separate the index constraint by dividing contiguous ranges or by scanning from one end. That leaves an ordered-value counting problem. A plain frequency HashMap does not directly answer how many recorded values are smaller.

## Prerequisites

Read [array traversal](01-array-traversal.md), [sorting](../../patterns/efficient-sorting.md), [linearithmic complexity](../../02-time-and-space-complexity/notes/08-linearithmic-complexity-o-n-log-n.md) and [binary search](../../patterns/binary-search-complexity.md). The new guides derive the needed merge and Fenwick operations; no later Fenwick chapter is marked complete by this use. A half-open range [lo,hi) contains hi-lo positions.

## Core explanation and baseline

The direct algorithm checks every i and every j after it. Increment a long counter only when a[i] > a[j]. Every eligible positional pair appears exactly once in those nested loops, so the answer is correct. It makes n(n-1)/2 comparisons: quadratic time and constant scalar auxiliary space. It is a good independent test oracle for small arrays. It is not suitable for 200000 values.

Do not first sort the original input and then count. That destroys the index ordering that defines the question. The merge method sorts private working ranges only after accounting for their original pair membership. The Fenwick method keeps the original positions and sorts a separate coordinate copy.

## Visual explanation

![Diagram: 32-count-inversions](../diagrams/32-count-inversions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original positions: 3, 1, 2, 1"] --> B["Strict inversions from 3: three<br/>From 2: one; equal ones: zero"]
 B --> C["Total four pairs<br/>Do not count values without positions"]
 C --> D["Merge method groups remaining left values<br/>when a smaller right value is selected"]
 C --> E["Fenwick method scans from the end<br/>Query ranks strictly below current rank"]
 D --> F["Same answer: 4<br/>Input stays unchanged"]
 E --> F
```

</details>

[Editable source](../diagrams/32-count-inversions.mmd).

## Modified Merge Sort

Split the original index range into two contiguous halves. Every pair is entirely left, entirely right or crosses from left to right. Recursive calls count the first two disjoint groups and return each half sorted. A merge counts the third.

If leftValue <= rightValue, output the left value. It forms no inversion with the current right value or any later right value, because the right half is sorted. If rightValue < leftValue, output the right value and add the number of still-unmerged left values. All of those values are at least leftValue and therefore strictly greater than rightValue. Their original positions belonged to the left half, so they all precede this right position. Each cross pair is counted when its right member is emitted.

Choose from the left on equality. Choosing right and adding the remaining-left count for equal values would change the predicate to greater-than-or-equal. The recursive range length decreases to zero or one. Merging preserves the sorted postcondition needed by the parent.

## Fenwick Tree

Scan original positions from right to left. Before processing i, the frequency tree represents exactly input[i+1..n). Compress values using a sorted unique copy, so equal values have one rank and smaller values have smaller ranks. A prefix ending at rank-1 counts strictly smaller suffix entries. Record that answer, then add one occurrence at rank.

The implementation stores a zero-based Fenwick array. Cell p aggregates frequencies in [p & (p+1),p]. A prefix query adds that cell and moves to (p & (p+1))-1. An update moves to p | (p+1). Query and update conventions must agree. Querying rank rather than rank-1 counts equal suffix values incorrectly. Updating first would also break the stated suffix invariant, even though a strict prefix happens to exclude the current rank.

## Java implementation

The following is the complete [compiled class](../src/main/java/atlas/arrays/InversionCounts.java). All three entry points reject null. Empty arrays give zero or an empty result. They accept the full int value range and leave the input unchanged. The returned per-position array is detached. The methods do not support concurrent writes to the input during a call.

```java
package atlas.arrays;

import java.util.Objects;

/** Strict inversions. Input stays unchanged; counts use long. */
public final class InversionCounts {
    private InversionCounts() { }

    public static long byMergeSort(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] values = input.clone();
        return sortAndCount(values, new int[values.length], 0, values.length);
    }

    private static long sortAndCount(int[] a, int[] work, int lo, int hi) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = sortAndCount(a, work, lo, mid)
                + sortAndCount(a, work, mid, hi);
        int left = lo;
        int right = mid;
        int out = lo;
        while (left < mid && right < hi) {
            if (a[left] <= a[right]) {
                // Equal values do not form strict inversions.
                work[out++] = a[left++];
            } else {
                work[out++] = a[right++];
                count += mid - left;
            }
        }
        while (left < mid) work[out++] = a[left++];
        while (right < hi) work[out++] = a[right++];
        System.arraycopy(work, lo, a, lo, hi - lo);
        return count;
    }

    public static long byFenwick(int[] input) {
        int[] smaller = smallerToRight(input);
        long count = 0;
        for (int value : smaller) count += value;
        return count;
    }

    /** Each result[i] counts indices j > i with input[j] < input[i]. */
    public static int[] smallerToRight(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] ranks = input.clone();
        sortAndCount(ranks, new int[ranks.length], 0, ranks.length);
        int distinct = 0;
        for (int value : ranks) {
            if (distinct == 0 || value != ranks[distinct - 1]) {
                ranks[distinct++] = value;
            }
        }
        // Zero-based Fenwick storage needs no length+1 allocation.
        int[] tree = new int[distinct];
        int[] answer = new int[input.length];
        for (int i = input.length - 1; i >= 0; i--) {
            int rank = lowerBound(ranks, distinct, input[i]);
            int total = 0;
            for (int p = rank - 1; p >= 0; p = (p & (p + 1)) - 1) {
                total += tree[p];
            }
            answer[i] = total;
            // Query first: the tree represents exactly the suffix after i.
            for (int p = rank; p < tree.length; ) {
                tree[p]++;
                int next = p | (p + 1);
                if (next <= p) break;
                p = next;
            }
        }
        return answer;
    }

    private static int lowerBound(int[] sorted, int size, int target) {
        int lo = 0;
        int hi = size;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (sorted[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
```

The coordinate copy is sorted with the same tested private merge routine. This keeps a guaranteed O(n log n) sorting bound without relying on an unstated library sort implementation. Its returned inversion count is unused during compression. The compaction loop writes only at or before the element being read, so it cannot overwrite an unread coordinate.

## Detailed dry run

For [3,1,2,1], the two halves [3,1] and [2,1] each contribute one internal inversion. Their sorted forms are [1,3] and [1,2]. The final merge takes left 1 on equality, right 1 adds one for 3, right 2 adds one for 3, then left 3 remains. Total 1+1+2 = 4.

The sorted distinct coordinates are [1,2,3], with ranks 0,1,2. Scan the original array backwards. Last 1 queries the empty prefix and gets 0, then adds rank 0. Value 2 queries rank 0 and gets 1. Earlier 1 queries below rank 0 and gets 0, despite the equal suffix 1. First 3 queries ranks 0 and 1 and gets 3. The per-position result is [3,0,1,0], summing to 4. The [worked trace](../../worked-examples/inversions-halves-and-ranks.md) shows the retained frequency state.

## Complexity and numeric bounds

Merge counting performs linear merge work per level across logarithmically many levels, so worst-case time is O(n log n). It allocates a clone and work array, both length n, plus O(log n) recursion frames. Auxiliary space is O(n). Even sorted input follows the full merge schedule here.

Fenwick counting first sorts and deduplicates a length-n coordinate copy. If u is the number of distinct values, each original item uses O(log(u+1)) binary-search/query/update work. Total worst-case time is O(n log(n+1)), including sorting. The tree uses u ints, coordinates and output use n each, and merge sorting briefly needs another length-n buffer. Live auxiliary space is O(n); the returned per-position output is O(n) separately. The scalar total helper currently builds that per-position result too. Do not describe it as output-free or O(u) total space.

Each tree frequency and each per-position count is at most n and n-1 respectively, so int is sufficient for those arrays. The total needs long. For n=100000 decreasing distinct values the answer is 4999950000. For any possible nonnegative Java int array length, n(n-1)/2 fits long if promotion happens before multiplication. Compare int values directly rather than subtracting them. Full-range subtraction can overflow and reverse an ordering decision. Allocation can still fail on a memory-limited machine; arithmetic representability does not promise allocatable arrays.

## Edge cases and common mistakes

Empty and singleton arrays have no pairs. An all-equal array also has zero, regardless of length. Negative values need no special offset after compression. Repeated small suffix values count separately because they are different positions. Increasing arrays give zero, while decreasing distinct arrays give the maximum.

The common errors are adding one instead of the entire remaining-left length, counting equality, mixing inclusive and exclusive merge ends, querying the wrong Fenwick prefix, using an int total, and sorting the caller's data without permission. Replacing the original index constraint with a value-only set also loses information.

## Patterns, variants and failure conditions

Merge aggregation fits a static positional pair predicate that becomes monotone across sorted halves. Fenwick counting fits an index scan plus ordered frequency queries over a known coordinate set. The [comparison](../../comparisons/merge-count-vs-fenwick.md) separates their costs and preconditions.

Count of Smaller Numbers After Self asks for each position's contribution, not only the sum. Reverse Pairs uses a[i] > 2*a[j], a different threshold that needs wide arithmetic and a different counting step. Arbitrary online value changes are not handled by this static compression-and-scan API. Do not claim one ordinary Fenwick tree automatically solves dynamic inversion maintenance.

## Practice problems

Use [practice and original solutions](../../problem-sets/inversion-counts-and-right-smaller.md) for direct SPOJ inversion counting and the related LeetCode per-position task. The direct task has its own input/output contract. These local implementations are not a claim of online acceptance or personal solving history.

## Revision notes

Separate index order from value order. Count strict inequalities. A merge batches all remaining left values for one smaller right value. A suffix Fenwick query excludes equal ranks. Use long for the total and preserve the input when the API promises that.

## Interview questions

Why can sorting each half preserve the original cross-pair membership? Why is adding mid-left valid only when the right value is strictly smaller? What does the Fenwick tree contain just before an iteration? Why are all-equal values a useful counterexample? Why does a long result not imply that tree cells need long? What must change for per-position counts, doubled thresholds or dynamic updates?

## Related concepts

[Merge-count pattern](../../patterns/modified-merge-sort-inversions.md), [Fenwick counting pattern](../../patterns/fenwick-inversion-counting.md), [pair sums](15-pair-sum.md) and [frequency counting](../../patterns/frequency-counting.md). Later source rows remain separately accountable.


## Sources

The strict-pair partition and merge-time batch argument are developed in the [TU Delft lecture](https://ocw.tudelft.nl/wp-content/uploads/Algoritmiek_Counting_Inversions.pdf) and [Stanford CS161 notes](https://web.stanford.edu/class/archive/cs/cs161/cs161.1138/programming/Week_3.pdf). The [Fenwick reference](https://cp-algorithms.com/data_structures/fenwick.html) and [Swiss Olympiad explanation](https://soi.ch/wiki/fenwick-trees/) support prefix aggregation and offline rank compression. The code and traces here are independently written. Source caveats are kept in the source ledger.
