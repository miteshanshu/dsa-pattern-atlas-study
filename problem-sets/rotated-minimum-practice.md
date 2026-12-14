# Practise keeping a minimum candidate

[Minimum lesson](../06-searching-algorithms/notes/10-find-minimum-in-rotated-array.md) · [Solutions](../solutions/rotated-minimum-153-and-154.md) · [Repository](../README.md)

These two official problems isolate the source technique. Current native statements verified their numbers, titles, difficulty, availability, examples and Java signature. Medium 153 is the distinct baseline. Hard 154 changes the information available on equality. No online acceptance or personal solving history is claimed.

![Diagram: Practise keeping a minimum candidate](diagrams/rotated-minimum-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["153 Medium: nonempty unique rotation"] --> N1
 N1["Keep midpoint when it may be the minimum"] --> N2
 N2["Test every small rotation against scan"] --> N3
 N3["154 Hard: duplicates hide the side"] --> N4
 N4["Equal right endpoint has a surviving copy"] --> N5
 N5["Test all equal and one hidden smaller value"]
```

</details>

## Medium, 153. Find Minimum in Rotated Sorted Array

[Official problem](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/). Given a nonempty rotation of an increasing array of unique integers, return its minimum in O(log n) time. Constraints are 1<=n<=5000 and-5000<=nums[i]<=5000. A full-length rotation is allowed. Java uses `int findMin(int[] nums)`.

The applicable technique is Pivot-Based Binary Search. A closed candidate interval holds the unique minimum. Comparing with the right endpoint tells which part can be removed. The answer is a value, even though the internal loop finds an index. Do not add a linear certification pass to a judge solution that requires logarithmic time.

Hint 1. Draw the two increasing runs and mark the smallest value. Where is the final physical value relative to the runs? Hint 2. If nums[mid]>nums[high], could mid be in the same increasing run before high? Hint 3. If nums[mid]<nums[high], mid may itself be the minimum. Keep it with high=mid. Hint 4. Stop at low==high and return nums[low].

Official examples return 1 for `[3,4,5,1,2]`, 0 for `[4,5,6,7,0,1,2]` and 11 for `[11,13,15,17]`. Add singleton, two-element, cut-at-last and extreme official values. Compare against a scan over every rotation of small distinct arrays.

## Hard, 154. Find Minimum in Rotated Sorted Array II

[Official problem](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/). Same length and value bounds, but duplicates are allowed. Return the minimum and reduce operations where possible. The follow-up asks how duplicates affect complexity. Java again uses `int findMin(int[] nums)`.

Hint 1. Compare `[1,0,1,1,1]` with `[1,1,1,0,1]`. The initial low, mid, high values agree, but the minimum lies on opposite sides. Hint 2. Do not discard a half on equality. Hint 3. If high is a minimum and mid has the same value, which surviving position keeps an answer? Hint 4. Use high-- on equality, and explain the O(n) worst case rather than promising logarithmic time.

Official examples return 1 for `[1,3,5]` and 0 for `[2,2,2,0,1]`. Add all-equal input, a single smaller value at every possible position, equal minima at both physical ends, and `[1,1,1,2,1]`. The last case tests whether an explanation wrongly calls every minimum occurrence the rotation split.

## Verification before moving on

For every valid test, assert input bytes remain unchanged. Test each intermediate interval still contains a global minimum and is strictly shorter. Distinct traces must remain within the halving iteration bound. Duplicate all-equal traces should expose n-1 iterations. Checked wrappers reject null, empty official input, overlength, out-of-range values and invalid rotations without mutation.

The [original solutions](../solutions/rotated-minimum-153-and-154.md) include exact standalone files. The [core tests](../06-searching-algorithms/src/test/java/atlas/searching/RotatedMinimumTest.java) also check a first-true alternative, immutable traces and full-int generic values. This practice does not complete later peak or infinite-array source lessons.
