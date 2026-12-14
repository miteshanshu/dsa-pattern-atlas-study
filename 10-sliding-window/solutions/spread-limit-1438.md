# Solution: Longest Subarray With Absolute Diff At Most Limit (1438)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1438: return the length of the longest non-empty contiguous subarray in which the absolute difference between any two elements is at most `limit`. Official limits: `1 <= nums.length <= 100000`, `1 <= nums[i] <= 1000000000`, `0 <= limit <= 1000000000`.

![Diagram: Solution: Longest Subarray With Absolute Diff At Most Limit (1438)](../diagrams/deque-solution-1438.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add right to both deques"] --> B
 B["Gap above limit? Move left"] --> C
 C["Expire old fronts, recheck gap"] --> D
 D["Rule holds: record width"]
```

</details>

[Editable diagram](../diagrams/deque-solution-1438.mmd).

## Approach

Any two values in a window differ by at most `limit` exactly when the largest minus the smallest is at most `limit`. So keep two index deques over the current window `[left, right]`: one with non-increasing values for the maximum, one with non-decreasing values for the minimum. After adding `right`, while the gap is too big, move `left` forward by one and drop each front deque entry that is now before `left`. The window then satisfies the rule, and `right - left + 1` is a candidate.

Moving `left` forward only removes positions, which can only shrink the gap. Once the rule holds again for `right`, any window ending at `right` with a smaller `left` still contains a bad pair, so this left edge is the best for this right edge. The left edge never moves back, which is why the work is linear.

## Native code

```java
/** Standalone solution under the official positive values and nonnegative limit contract. */
public final class SpreadLimitWindow {
    public int longestSubarray(int[] nums, int limit) {
        int n = nums.length;
        int[] high = new int[n], low = new int[n];
        int hh = 0, ht = 0, lh = 0, lt = 0, left = 0, best = 0;
        for (int right = 0; right < n; right++) {
            while (ht > hh && nums[high[ht - 1]] <= nums[right]) ht--;
            high[ht++] = right;
            while (lt > lh && nums[low[lt - 1]] >= nums[right]) lt--;
            low[lt++] = right;
            while ((long) nums[high[hh]] - nums[low[lh]] > limit) {
                left++;
                if (high[hh] < left) hh++;
                if (low[lh] < left) lh++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
```

## Complexity

Time O(n). Each index enters each deque once and leaves at most once, and `left` moves forward at most `n` times. Space O(n) for the two index arrays in this version. A ring could cut that to the window length, but the window has no fixed size here, so I kept plain arrays.

The subtraction uses `long`. With values up to a billion the difference still fits an `int`, but the habit costs nothing and stays correct if limits grow.

## What was tested

The native class returns 2, 4 and 3 on the three official examples. It matches a direct check of every subarray, comparing the maximum and minimum, on 3000 random arrays with values 1 to 8 and limits 0 to 5. A two-element array with values 1 and 1000000000 gives 2 at limit 999999999 and 1 at limit 999999998. These are local checks, not an online verdict.

## Mistakes to avoid

Using one deque for both ends. The maximum and the minimum are different staircases. Another mistake is shrinking by one position and forgetting to expire the fronts of both deques. Strict versus non-strict pops do not change the answer here, because only values matter, not which equal index wins.

## A dry run on 10 1 2 4 7 2 with limit 5

Official example 2 answers 4. Here is the window after each arrival, with the left edge, the maximum, the minimum and the best width so far.

- **right 0, value 10.** Left 0. Max 10, min 10. Width 1. Best 1.
- **right 1, value 1.** The gap would be 9, so left moves to 1. Max 1, min 1. Width 1. Best 1.
- **right 2, value 2.** Left 1. Max 2, min 1. Width 2. Best 2.
- **right 3, value 4.** Left 1. Max 4, min 1. Width 3. Best 3.
- **right 4, value 7.** The gap from 1 to 7 is 6, so left moves to 2. Max 7, min 2. Width 3. Best 3.
- **right 5, value 2.** Left 2. Max 7, min 2. Width 4. Best 4.

The answer is the window of positions 2 to 5, which is `2 4 7 2`. At right 4 the front of the minimum deque was index 1, and it was dropped as soon as left passed it. That is the step people forget.

## Common wrong answers

Using a single deque for both ends. Moving left but leaving an expired index at the front of either deque. Comparing the gap with the wrong sign when values are large. Treating a window that already satisfies the rule as finished and never recording its width. Resetting left to the right edge, which throws away a valid longer window.

## Why two deques are enough

Only the largest and the smallest value in the window decide whether the rule holds. Each deque keeps just the candidates that can still be the largest, or the smallest, for some future window with the same right edge or later. When left moves, whatever was in front and is now outside the window is removed. After that, both fronts describe the real window again, and the gap check is exact.
