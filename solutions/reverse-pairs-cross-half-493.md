# Count Reverse Pairs Before Merging, 493

![Diagram: reverse-pairs-cross-half-493](../07-sorting-algorithms/diagrams/reverse-pairs-cross-half-493.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Pair groups: left, right, across split"]
    N1["Recursively count and sort each child"]
    N2["For each left, advance qualifying right prefix"]
    N3["Test long left greater than 2L times right"]
    N4["Count first; merge with separate frontiers"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

The [official Hard task](https://leetcode.com/problems/reverse-pairs/) counts index pairs i<j with nums[i] > 2*nums[j]. Length is 1 through 50000 and every signed int is legal. The factor two is part of the predicate. This is not the ordinary nums[i] > nums[j] inversion problem.

[Merge Sort practice](../problem-sets/merge-sort-practice.md) · [Balanced decomposition](../patterns/balanced-range-decomposition.md) · [Exact native class](../07-sorting-algorithms/judge/reverse-pairs-493/Solution.java)

## Start with the direct pair oracle

Two nested loops examine every legal i,j pair and count the predicate. That is a simple correct O(n squared) baseline and a useful independent checker for small arrays. At length 50000 it performs far too much work to be the final approach here.

Divide the original index range into contiguous halves. Every eligible pair lies entirely in the left child, entirely in the right child, or crosses from left to right. These categories are disjoint and exhaustive. Recursively count the first two groups while sorting each child. Then count the cross group before merging the values for the parent.

## Why one cross pointer never moves backward

The sorted left and right child values are nondecreasing. For a fixed left value, qualifying right values form a prefix of the right half under left > 2*right. As left grows, that qualifying prefix cannot shrink. Maintain right starting at mid. For each left, advance right while the predicate holds, then add right-mid.

This counts every cross pair exactly once even with negative values and duplicates. Strict greater-than means equality is not counted. The positions inside the sorted child are not original positions anymore, but every left occurrence still came from an earlier original index than every right occurrence. Internal child pairs were already handled by their own recursion.

## Arithmetic must widen before doubling

Use `(long) a[left] > 2L * a[right]`. A cast after `2 * a[right]` is too late because the int multiplication may already have overflowed. Negative values are valid and can form pairs even when both values are equal, for example -1 > -2.

The largest possible count is n(n-1)/2. For n=50000 this is 1249975000, within signed int. The implementation accumulates in long and casts only at the native return boundary. That cast relies on the actual length limit, not on a general claim for arbitrary array lengths.

## Complete original Java 17 class

```java
class Solution {
    public int reversePairs(int[] nums) {
        return (int) count(nums, new int[nums.length], 0, nums.length);
    }
    private long count(int[] a, int[] buffer, int lo, int hi) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long pairs = count(a, buffer, lo, mid) + count(a, buffer, mid, hi);
        int right = mid;
        for (int left = lo; left < mid; left++) {
            while (right < hi && (long) a[left] > 2L * a[right]) right++;
            pairs += right - mid;
        }
        System.arraycopy(a, lo, buffer, lo, hi - lo);
        int left = lo; right = mid;
        for (int out = lo; out < hi; out++) {
            if (left == mid) a[out] = buffer[right++];
            else if (right == hi) a[out] = buffer[left++];
            else if (buffer[left] <= buffer[right]) a[out] = buffer[left++];
            else a[out] = buffer[right++];
        }
        return pairs;
    }
}
```

The merge pointers restart after counting. The cross-count pointer's final position cannot be reused as the merge's right frontier. The function sorts nums as a side effect; the problem does not require preserving its order. It uses one scratch array and logarithmic recursive frames.

## A sorted boundary cannot skip the count

For [-3,-2], the whole array is already sorted. Yet -3 > 2*(-2), so its answer is one. An ordered-boundary merge shortcut does not imply no cross pairs. The submitted function counts first and does not omit that step based on the boundary.

For [1,3,2,3,1], the two qualifying original pairs are (1,4) and (3,4), giving two. For [2,4,3,5,1], the answer is three. The child-sorted representation is only an aid to counting, not permission to redefine the original index condition.

## Cost and local checks

Each recursive level spends linear work on cross counting, copying and merging. Balanced halves give O(n log n) time and O(n) scratch plus O(log n) stack. The maximum returned count is not a time-complexity estimate.

The exact standalone passed 491286 local cases. Generated values -2 through 2 at lengths one through eight are checked against the direct pair oracle; 3000 seeded full-int arrays, both official examples and signed extremes add arithmetic coverage. Length-50000 all-negative and Integer.MIN_VALUE arrays produce the full 1249975000 count. An all-Integer.MAX_VALUE array produces zero. Tests also compare the mutated array with an independent sorted copy. No online acceptance is claimed.

This is a related cross-half counting application, not completion of the later Count Inversions source row. That row retains its different predicate and teaching requirements. For revision, prove the disjoint pair categories and monotone qualifying prefix before writing either pointer loop.


[Repository root](../README.md) | [Sorting chapter](../07-sorting-algorithms/README.md)
