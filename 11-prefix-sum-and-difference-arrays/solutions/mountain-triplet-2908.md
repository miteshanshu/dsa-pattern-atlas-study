# Solution: Minimum Sum of Mountain Triplets I (2908)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2908](../diagrams/prefixextreme-solution-2908.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Smallest value so far from the left"] --> B
 B["Smallest value so far from the right"] --> C
 C["Peak needs both sides below it"] --> D
 D["Least sum over valid peaks"]
```

</details>

## Problem and contract

[Problem 2908](https://leetcode.com/problems/minimum-sum-of-mountain-triplets-i/) calls a triplet of indices `(i, j, k)` a mountain when `i < j < k`, `nums[i] < nums[j]` and `nums[k] < nums[j]`, and asks for the smallest possible sum of a mountain triplet, or `-1` if none exists. Official examples: `[8, 6, 1, 5, 3]` gives `9`, `[5, 4, 8, 7, 10, 2]` gives `13`, and `[6, 5, 4, 3, 4, 5]` gives `-1`. Official constraints: `3 <= nums.length <= 50` and `1 <= nums[i] <= 50`.

## Approach

Fix the peak `j`. The sum is smallest when the left value and the right value are the smallest on their sides, and both must be below `nums[j]`. One pass from the left builds the smallest value so far, one pass from the right builds the smallest value from each position on, and each peak from index `1` to `n - 2` reads the cell before it and the cell after it. The least valid sum over the peaks is the answer, and `-1` when none is valid. The limits are tiny, so three nested loops would also pass; the arrays are the shape the next problems need.

## Native code

```java
/** Standalone solution: smallest mountain triplet sum from the smallest value left of each peak and right of it. */
public final class MountainTripletSum {
    public int minimumSum(int[] nums) {
        int n = nums.length;
        int[] leftMin = new int[n];
        int[] rightMin = new int[n];
        leftMin[0] = nums[0];
        for (int i = 1; i < n; i++) leftMin[i] = Math.min(leftMin[i - 1], nums[i]);
        rightMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) rightMin[i] = Math.min(rightMin[i + 1], nums[i]);
        int best = Integer.MAX_VALUE;
        for (int j = 1; j < n - 1; j++) {
            int left = leftMin[j - 1], right = rightMin[j + 1];
            if (left < nums[j] && right < nums[j]) best = Math.min(best, left + nums[j] + right);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
```

## Complexity

O(n) time and O(n) space for the two arrays.

## What was tested

The official examples above, a full-limit input of fifty elements, and 2000 random arrays of three to twelve elements with values up to twelve against a check of every triple, in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Reading `leftMin[j]` for the peak `j`: that cell includes the peak itself, so the left side is `leftMin[j - 1]`.
- Accepting a smallest value equal to the peak: both sides must be strictly below it.
- Looping the peak over every index: the first and last positions have an empty side.
