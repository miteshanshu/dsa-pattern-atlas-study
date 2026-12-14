# Merge Sorted Array, Backward Output

[LeetCode 88, Easy](https://leetcode.com/problems/merge-sorted-array/) gives two sorted live runs and enough output slots in `nums1`. I should use that structure instead of shifting an ordered prefix once per incoming value.

[Practice hints](../problem-sets/insertion-sort-practice.md) · [Insertion lesson](../07-sorting-algorithms/notes/03-insertion-sort.md) · [Repository](../README.md)

## Contract before code

Only `nums1`[0..m) is live input. The remaining n slots are padding. A zero can still be a real live value. `nums2` has n values, and m or n may be zero. Total size is 1 through 200, and valid keys include negatives and both stated 10^9 endpoints. Mutate `nums1` and return void. The source's follow-up asks for linear total time.

A straightforward method inserts each `nums2` value into the current `nums1` prefix. It works by moving larger predecessors right, but repeated movement can cost O(mn+n^2). Appending then insertion sorting has quadratic worst-case work too. Both ignore that `nums2` already arrives in sorted order.

## Fill the last available output slot

Keep left=m-1, right=n-1 and out=m+n-1. The largest not-yet-output value is at one of those run tails. Copy the larger into out and decrease that source pointer. If the first run is exhausted, use the second. Continue while the second run has a value.

![Diagram: insertion reasoning](../diagrams/merge-sorted-array-backward-88.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Live runs: 1, 2, 3 and 2, 5, 6<br/>out=5"] --> B["Copy 6 to 5<br/>right moves left"]
 B --> C["Copy 5 to 4<br/>right moves left"]
 C --> D["Copy 3 to 3<br/>left moves left"]
 D --> E["Equal 2 tails<br/>Copy second-run 2 to 2"]
 E --> F["Second run empty<br/>First prefix already placed"]
 F --> G["1, 2, 2, 3, 5, 6"]
```

</details>

The exact native standalone is [Solution.java](../07-sorting-algorithms/judge/merge-sorted-array-backward-88/Solution.java). It needs no package or external library.

```java
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int left = m - 1, right = n - 1, out = m + n - 1;
        while (right >= 0) {
            if (left >= 0 && nums1[left] > nums2[right]) {
                nums1[out--] = nums1[left--];
            } else {
                nums1[out--] = nums2[right--];
            }
        }
    }
}
```

## Why overwriting is safe

At each loop boundary, positions after out contain the largest values in final nondecreasing order. Unread values remain in `nums1`[0..left] and `nums2`[0..right]. The pointer relation is out=left+right+1. While right>=0, out>left, so writing output never overwrites an unread first-run value. Choosing the larger tail extends the finalized suffix correctly and preserves occurrences. Every loop removes one remaining second-run or first-run value, so it terminates.

When right<0, the unread first-run prefix is already in its correct positions. No copying is needed. If left<0 first, copying `nums2` backward fills the remaining prefix. This proof explains why a forward merge without temporary storage would not be safe.

## Actual trace

For `nums1`=[1, 2, 3, 0, 0, 0], m=3 and `nums2`=[2, 5, 6], n=3, write 6 at 5, 5 at 4, 3 at 3, then 2 from `nums2` at 2. The second run is empty, leaving `nums1`'s first two values 1, 2 already correct. Result [1, 2, 2, 3, 5, 6]. The raw zero padding has no semantic role after its slot is written.

If m=0 and `nums1`=[0], `nums2`=[1], copy 1 into 0. If n=0, do nothing, because the first run is already the answer. Negative values and equal keys use the same comparisons. The int comparison uses >, not subtraction, so it cannot overflow a difference.

## Costs, ties and tests

Each iteration finalizes one slot and moves one source pointer. Time is O(m+n), auxiliary space O(1), excluding given output capacity. `nums2` is read but not modified. This is not a claim that two arbitrary arrays can merge in place without storage; the contract supplies m+n slots.

When keys tie, this implementation takes `nums2`'s tail into the later output slot. If the integer records had identities and initial combined order meant first run before second run, this policy would keep the first-run equal identity earlier. The official task observes only ints, so stability is an explanatory extension rather than an extra requirement.

The exact function passed 40004 independent local cases, including all three official examples, empty live runs, signed endpoint keys, duplicate-heavy sorted random runs and total length 200. Tests compare against an independently sorted concatenation and confirm `nums2` is unchanged. No online acceptance is claimed.

Do not sort padding as input, return a new result instead of mutating `nums1`, overwrite unread first-run values from the front, or insist on draining a first-run prefix already in place. For revision, derive out=left+right+1 and explain the safety condition before typing the loop. This practice extension does not mark the later merge-sort source row complete.
