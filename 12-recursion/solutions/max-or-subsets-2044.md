# Solution: Count Number of Maximum Bitwise-OR Subsets (2044)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2044](../diagrams/generate-subsequences-solution-2044.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Largest OR is the OR of all items"] --> B
 B["A call decides one item"] --> C
 C["Keep it: OR with the item"] --> D
 D["Leave it: OR unchanged"] --> E
 E["At the end: 1 if OR is the largest"]
```

</details>

## Problem and contract

[Problem 2044](https://leetcode.com/problems/count-number-of-maximum-bitwise-or-subsets/) gives an integer array `nums`. Find the maximum possible bitwise OR of a subset and return the number of different non-empty subsets that have it. Subsets are different when the indices chosen are different. Official examples: `[3,1]` gives 2, `[2,2,2]` gives 7, and `[3,2,1,5]` gives 6. Official constraints: `1 <= nums.length <= 16` and `1 <= nums[i] <= 10^5`.

## Approach

OR never clears a bit, so a subset that has more items has an OR that is at least as large. The largest OR is the OR of all the items. A call decides one item and carries the OR of the items kept so far. Keeping the item ORs it in, and leaving it out carries the OR unchanged. At the end of the items a call returns 1 when its OR equals the largest, and 0 when it does not, and the answer is the sum over all the calls. The empty subset has OR 0 and every item is at least 1, so it is never the largest and is not counted. The depth is at most 17.

## Native code

```java
/** Standalone solution: the largest OR of any subset is the OR of all the items, because OR never loses a bit. One call decides one item, either picks it into the OR or leaves it out, and when every item is decided the call counts 1 if the OR equals the largest. The empty subset has OR 0, which is below the largest because every item is at least 1. */
public final class MaxOrSubsets {
    public int countMaxOrSubsets(int[] nums) {
        int max = 0;
        for (int v : nums) max |= v;
        return count(nums, 0, 0, max);
    }

    private int count(int[] nums, int index, int or, int max) {
        if (index == nums.length) return or == max ? 1 : 0;
        return count(nums, index + 1, or | nums[index], max) + count(nums, index + 1, or, max);
    }
}
```

## Complexity

Time O(2^n) with `2^(n + 1) - 1` calls, so 131071 calls for 16 items. Space O(n) for the calls.

## What was tested

The official examples above, one item, 600 random arrays of 1 to 16 items against a loop over masks, in the module tests, with the largest case of 16 equal items of 100000 giving 65535 and a check that the input is not changed, plus 10000 random cases from a separate harness (seed 1048). The mask loop shares the idea of listing every subset with the solution, but it is a different method from the recursion.

## Mistakes to avoid

- Counting the empty subset.
- Treating equal values as the same subset, when different indices make different subsets.
- Computing the largest OR as the largest item.
- Returning the OR and not the count.
