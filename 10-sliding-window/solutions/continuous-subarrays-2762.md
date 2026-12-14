# Solution: Continuous Subarrays (2762)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2762: count the non-empty subarrays in which every pair of values differs by at most 2. Official limits: `1 <= nums.length <= 100000` and `1 <= nums[i] <= 1000000000`.

![Diagram: Solution: Continuous Subarrays (2762)](../diagrams/deque-min-solution-2762.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add right to both deques"] --> B
 B["Gap above two? Move left"] --> C
 C["Expire old fronts, recheck gap"] --> D
 D["Add the width to the total"]
```

</details>

[Editable diagram](../diagrams/deque-min-solution-2762.mmd).

## Approach

Every pair differs by at most 2 exactly when the largest minus the smallest is at most 2. Keep two index deques over the window `[left, right]`: one non-increasing for the maximum, one non-decreasing for the minimum. After adding `right`, while the gap is above 2, move `left` forward and drop any front index now before `left`. Every start from `left` to `right` gives a valid subarray ending at `right`, because shrinking a valid window keeps it valid. So add `right - left + 1` to the total.

This is the minimum deque from the lesson working beside a maximum deque. The minimum side is the row technique. The maximum side is the mirror from the previous row.

## Native code

```java
/** Standalone solution: count subarrays whose largest and smallest values differ by at most two. */
public final class ContinuousSubarraysWindow {
    public long continuousSubarrays(int[] nums) {
        int n = nums.length;
        int[] high = new int[n], low = new int[n];
        int hh = 0, ht = 0, lh = 0, lt = 0, left = 0;
        long total = 0;
        for (int right = 0; right < n; right++) {
            while (ht > hh && nums[high[ht - 1]] <= nums[right]) ht--;
            high[ht++] = right;
            while (lt > lh && nums[low[lt - 1]] >= nums[right]) lt--;
            low[lt++] = right;
            while ((long) nums[high[hh]] - nums[low[lh]] > 2) {
                left++;
                if (high[hh] < left) hh++;
                if (low[lh] < left) lh++;
            }
            total += right - left + 1;
        }
        return total;
    }
}
```

## Complexity

Time O(n). Each index enters each deque once and leaves at most once, and `left` moves forward at most `n` times. Space O(n) for the two index arrays. The total can reach about 5 billion for 100000 equal values, so it is a `long`. The gap uses `long` subtraction by habit.

## What was tested

The native class returns 8 and 6 on the two official examples. It matches a direct count over every start, stopping at the first break, on 4000 random arrays of length 2 to 31 with values 1 to 8 (the same loop also checks the other two practice classes). An array of 1000 values equal to 1000000000 gives 500500, which is 1000 times 1001 over 2. These are local checks, not an online verdict.

## Mistakes to avoid

Counting only the longest window instead of every valid subarray. Adding `right - left` and forgetting the single-element subarray. Using an `int` total. Moving `left` but leaving an expired index at the front of either deque.

## A dry run on 5 4 2 4

Official example 1 answers 8.

- **right 0, value 5.** Left 0. Width 1. Total 1.
- **right 1, value 4.** Max 5, min 4. Width 2. Total 3.
- **right 2, value 2.** The gap 5 minus 2 is 3, so left moves to 1. Max 4, min 2. Width 2. Total 5.
- **right 3, value 4.** Window 1 to 3, max 4, min 2, gap 2. Width 3. Total 8.

The total is 8, matching the official answer.

## Why two deques are enough

Only the largest and smallest value in the window decide whether the rule holds. Each deque keeps just the candidates that can still be extreme for some later window with the same or a later right edge. After `left` moves, both fronts describe the real window again, so the gap check is exact.
