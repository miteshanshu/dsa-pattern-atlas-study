# Two Sum II - Input Array Is Sorted

![Diagram: sorted-two-sum-167](../diagrams/sorted-two-sum-167.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Compare two distinct sorted endpoint positions] --> B{Equal to target?}
 B -->|Yes| C[Return both positions plus one]
 B -->|No| D{Below target?}
 D -->|Yes| E[Retire smallest remaining occurrence]
 D -->|No| F[Retire largest remaining occurrence]
```

</details>

[Editable source](../diagrams/sorted-two-sum-167.mmd).

Medium | [LeetCode 167](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | [Practice](../problem-sets/sorted-pair-practice.md) | [Chapter](../README.md) | [Repository](../../README.md)

## Native contract

The method is int[] twoSum(int[] numbers, int target). Input is nondecreasing, has 2 to 30000 elements, and has exactly one distinct-position answer. Values and target lie between -1000 and 1000. Return the two one-based positions in increasing order, with constant extra space. Duplicates are allowed as occurrences, and an index cannot be reused.

Nested i<j enumeration is the direct O(n^2) time, O(1) workspace baseline. The answer itself has constant size. A HashMap can work without sorted order but uses extra storage and ignores the constant-space opportunity. Repeated suffix binary searches take O(n log n). The endpoint scan uses the promised order directly.

## Eliminate impossible positions

Start at the minimum and maximum remaining values. Below target, even the largest remaining partner cannot rescue the left occurrence. Retire left. Above target, even the smallest remaining partner cannot rescue right. Retire right. No solution is lost in either case. At equality both positions are in bounds and left<right, so they are distinct. Add one only when constructing the answer; the scan itself stays zero-based.

The initial interval contains the unique legal answer. The retirement argument preserves it, and the gap decreases each time. Therefore a promised-valid input reaches equality before the interval collapses. The throw after the loop makes an out-of-contract no-answer input explicit rather than reading past an array boundary. This native solution trusts the official sortedness promise; the general library's validation policy is broader and costs a complete scan before any return.

## Original native solution

```java
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            long sum = (long) numbers[left] + numbers[right];
            if (sum == target) return new int[] {left + 1, right + 1};
            if (sum < target) left++;
            else right--;
        }
        throw new IllegalArgumentException("official input must have a solution");
    }
}
```

[Native assembly](../judge/sorted-two-sum-167/Solution.java) and [exact packaged adapter](../src/main/java/atlas/twopointers/adapters/sortedpair/SortedTwoSum167.java) share the same method body. No sorting or mutation occurs.

## Dry run, costs and boundaries

For [2,7,11,15], target 9, compare 2+15=17 and retire 15. Compare 2+11=13 and retire 11. Compare 2+7=9 and return [1,2]. For [0,0], target 0, two different positions are valid even though their values are equal.

At most n-1 probes give O(n) worst time and O(1) auxiliary state. A first-probe equality is O(1) for this promised-input native method because it does not validate the whole array. Its result array is constant size. Widening before addition keeps the comparison correct even if a broader caller supplies full-int values, although those are not official test constraints.

All three official examples pass. Thirty thousand generated queries keep the official domain and exactly one pair, with direct enumeration verifying uniqueness and answer positions. Input snapshots remain exact and repeated calls share no state. Returning zero-based positions, using left<=right, moving both pointers after a failed comparison or sorting away index identity would break the contract. No online acceptance is claimed.
