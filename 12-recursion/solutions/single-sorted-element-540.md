# Solution: Single Element in a Sorted Array (540)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 540](../diagrams/recursive-binary-search-solution-540.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Range of even indexes"] --> B
 B["Take the even index at the middle"] --> C
 C["Item equals its next item?"] --> D
 D["Yes: pairs fine, go right"] --> E
 E["No: single is here or left"]
```

</details>

## Problem and contract

[Problem 540](https://leetcode.com/problems/single-element-in-a-sorted-array/) gives a sorted array of integers in which every item appears exactly twice, except for one item that appears once. Return that item, in `O(log n)` time and `O(1)` space. Official examples: `[1,1,2,3,3,4,4,8,8]` gives 2, and `[3,3,7,7,10,11,11]` gives 10. Official constraints: `1 <= nums.length <= 10^5` and `0 <= nums[i] <= 10^5`.

## Approach

Before the single item every pair starts at an even index, and after it every pair starts at an odd index. The array has an odd length, and the range starts and ends at even indexes. A call looks at the middle and moves it down by one when it is odd, so it is even. If the item at that index equals the next one, a pair starts at an even index, so the single item is after the pair, and the next range starts two past the index. If not, the single item is at that index or before it, and the next range ends at that index. A range of one index holds the single item. The next item is always inside the range, because the index is below the high end when the range has more than one index. The depth is about 16 for the largest array, and the extra space is the stack, not `O(1)`, so a loop would meet the space limit of the statement.

## Native code

```java
/** Standalone solution: before the single element every pair starts at an even index, and after it every pair starts at an odd index, so one call looks at the even index at or below the middle and keeps the half that holds the single element. The range always starts and ends at even indexes. */
public final class SingleSortedElement {
    public int singleNonDuplicate(int[] nums) {
        return find(nums, 0, nums.length - 1);
    }

    private int find(int[] nums, int low, int high) {
        if (low == high) return nums[low];
        int mid = (low + high) / 2;
        if (mid % 2 == 1) mid--;
        if (nums[mid] == nums[mid + 1]) return find(nums, mid + 2, high);
        return find(nums, low, mid);
    }
}
```

## Complexity

Time O(log n). Space O(log n) for the calls, at most about 16 waiting for 99999 items. The statement asks for `O(1)` space, which a loop over the same ranges gives, and this recursive form does not.

## What was tested

The official examples above, one item, 3000 random arrays of up to 79 items against a fold with xor, an array of 99999 items with the single item at the end and one with it at the start, in the module tests, plus 30000 random cases from a separate harness (seed 1047) that includes arrays of up to 99997 items on one case in a hundred, and a check that the input is not changed. The xor fold is a different method from the recursion.

## Mistakes to avoid

- Not moving an odd middle down, so the pair test looks at the wrong pair.
- Moving the range to the middle plus one, which breaks the even starts.
- Reading the next item past the end of the range.
- Treating a sorted array with the single item at an end as a special case.
