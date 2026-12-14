# Merge Sorted Array with a protected unread prefix

## Verified task and why the pattern fits

[LeetCode 88, Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/description/) is free Easy. The complete official statement, Java signature, three examples and constraints were checked on 23 November 2026. nums1 has exactly m+n cells, the first m are meaningful, and nums2 has n meaningful cells. Both live sequences are non-decreasing. The ignored nums1 tail is shown as zeros in the statement. Return nothing; mutate nums1.

The official lengths are 0..200 with positive total at most 200 and values between minus 10^9 and 10^9. Our helper additionally permits empty total, full signed ints, arbitrary spare contents and extra untouched tails. Those are library extensions, not official requirements. Distinct source ownership is an explicit helper contract.

## Hints in increasing detail

First locate the cells safe to overwrite. The front of nums1 still holds unread values. Next ask whether the final result's largest value can be chosen from only the two tails. Finally fill from the back while nums2 remains. If nums1's live prefix empties, keep copying nums2. If nums2 empties, the first prefix is already positioned. [The reverse pattern](../patterns/reverse-merge-spare-tail.md) proves the safety identity.

## Baseline and original solution reasoning

Copy both live sequences into a fresh array and sort. This produces the right order but needs scratch storage and O((m+n) log(m+n)) comparison-sort time. A fresh-output [forward merge](../patterns/two-pointer-ordered-merge.md) removes repeated sorting work but still allocates linear output. The reserved tail lets backward merge avoid the extra buffer. This is a space improvement over forward output, not a different asymptotic worst-case time.

Before every loop, the suffix after write is final and write=i+j+1. While j>=0, write>i, so writing cannot destroy the unread first prefix. The larger tail is the largest remaining key. Taking it preserves sortedness and consumes exactly one item. The loop ends only after every second-input item is placed. The remaining first prefix then needs no assignment.

![Diagram: merge sorted array spare tail](diagrams/merge-sorted-array-spare-tail.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["nums1: 1, 2, 3, spare, spare, spare"] --> B["nums2: 2, 5, 6"]
 B --> C["Largest 6 goes at index 5"]
 C --> D["Next 5 at 4, then 3 at 3"]
 D --> E["Equal 2: source 2 at index 2"]
 E --> F["No source remains; leave first 1, 2"]
 F --> G["Final: 1, 2, 2, 3, 5, 6"]
```

</details>

## Complete adapter and dependency

This ordinary-instance adapter depends on [SortedArrayMerge](../04-arrays/src/main/java/atlas/arrays/SortedArrayMerge.java), reproduced in full in [the main note](../04-arrays/notes/21-merge-sorted-arrays.md). Retain that helper when running the repository. For a single-file judge, place the helper logic in the requested Solution class, remove the package, and use the shown void signature. The repository wrapper is not presented as dependency-free pasted code.

```java
package atlas.arrays.adapters.mergesorted;

/** Ordinary-instance judge adapter. SortedArrayMerge is an explicit dependency. */
public class Solution {
  public void merge(int[] nums1, int m, int[] nums2, int n) {
    atlas.arrays.SortedArrayMerge.backward(nums1, m, nums2, n);
  }
}
```

## All official examples and actual decisions

Example 1, nums1=[1,2,3,0,0,0], m=3, nums2=[2,5,6], n=3. Write 6 at 5,5 at 4,3 at 3 and source 2 at 2. Stop. Result [1,2,2,3,5,6]. Four merge-loop comparisons and assignments suffice, not six assignments. Equal-key right-first handling also preserves conceptual source order for tagged records.

Example 2, nums1=[1], m=1 and nums2=[], n=0. The core loop never runs and result remains [1]. The checked helper still validates the live first prefix. Example 3, nums1=[0], m=0 and nums2=[1], n=1. The first candidate is absent; write 1 at 0 without reading index-1. Result [1]. The original 0 was capacity, not live data.

## Cost, edge cases and mistakes

Worst-case core time is O(m+n), auxiliary words O(1). The checked API scans live inputs first, keeping total linear time but changing best-case behavior. It never sorts an invalid input for the caller. Unordered prefixes, invalid lengths, insufficient capacity or aliasing are rejected before mutation. Null arrays are rejected. A real zero in a live prefix is retained. Comparisons use relational operators, not subtraction.

Do not scan spare zeros as sorted data. Do not use while(i>=0) as the only loop guard. Do not stop merely because first input empties. Do not claim the whole result is always rewritten. Do not call a fresh-output return value a solution to a void mutating signature.

## Local checks and revision

The ordinary adapter passes all three official examples. Exhaustive 7,056 sorted ternary input pairs through length 6,1,000 seeded full-int pairs, exact work counts, untouched tails and invalid-input-before-write behavior are tested. Tagged forward and backward merges match stable reference identities across 600 seeded pairs. No online submission or acceptance is claimed.

Why is write>i while source remains? Which tie belongs in the latest slot? Does the runtime include validation? Return to [Arrays](../04-arrays/README.md), [the comparison](../comparisons/forward-merge-vs-backward-merge.md) or the [root](../README.md).
