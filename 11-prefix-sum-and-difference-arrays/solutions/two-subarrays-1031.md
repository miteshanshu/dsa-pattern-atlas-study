# Solution: Maximum Sum of Two Non-Overlapping Subarrays (1031)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1031: given an integer array `nums` and two integers `firstLen` and `secondLen`, return the maximum sum of elements in two non-overlapping subarrays with lengths `firstLen` and `secondLen`. The subarray of length `firstLen` can come before or after the subarray of length `secondLen`. Official limits: `1 <= firstLen, secondLen <= 1000`, `2 <= firstLen + secondLen <= 1000`, `firstLen + secondLen <= nums.length <= 1000` and `0 <= nums[i] <= 1000`.

![Diagram: Solution: Maximum Sum of Two Non-Overlapping Subarrays (1031)](../diagrams/prefix-sum-solution-1031.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix sums of the values"] --> B
 B["Fix the order: first window, then second"] --> C
 C["Walk the end, keep the best first window"] --> D
 D["Try both orders, take the larger"]
```

</details>

[Editable diagram](../diagrams/prefix-sum-solution-1031.mmd).

## Approach

Build the prefix sums, so the sum of any window is one subtraction. Fix an order, say a window of length `a` first and a window of length `b` after it. Let the second window end at `end`. The first window must end at or before `end - b`, so keep the best window of length `a` seen so far as `end` moves right, and add the second window that ends at `end`. The best over all `end` is the answer for that order. Run the same walk with the lengths swapped for the other order, and take the larger. The values are never negative, which is why the best first window can start at 0 for a harmless empty start.

## Native code

```java
/** Standalone solution: the best sum of two non-overlapping subarrays of fixed lengths, from prefix sums in both orders. */
public final class TwoSubarraysSum {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        int[] pre = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) pre[i + 1] = pre[i] + nums[i];
        return Math.max(best(pre, firstLen, secondLen), best(pre, secondLen, firstLen));
    }

    private int best(int[] pre, int a, int b) {
        int bestFirst = 0, best = 0;
        for (int end = a + b; end < pre.length; end++) {
            bestFirst = Math.max(bestFirst, pre[end - b] - pre[end - b - a]);
            best = Math.max(best, bestFirst + pre[end] - pre[end - b]);
        }
        return best;
    }
}
```

## Complexity

Time O(n) for the prefix sums and two walks. Space O(n) for the prefix array. The largest sum is 1000 values of 1000 each, which is 1000000, so an `int` is enough.

## What was tested

The native class returns 20, 29 and 31 on the three official examples. It matches a brute force that tries every pair of windows on 3000 random arrays of length 2 to 13 with values from 0 to 9, in `PrefixSumPracticeTest`. The same file runs 1000 values of 1000 with lengths 500 and 500 and gets 1000000. The separate harness (seed 1021, 30000 cases) printed `ok 30000 seed 1021`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Running only one order, which misses answers where the longer window comes first. Letting the two windows overlap by reading the best first window up to `end - b + 1`. Starting the walk before `a + b` values exist. Resetting the best first window inside the loop. Using a nested loop over both starts, which is O(n squared) and fine only for short arrays.

## A dry run on 0 6 5 2 2 5 1 9 4 with lengths 1 and 2

Official example 1 answers 20. The prefix cells are 0, 0, 6, 11, 13, 15, 20, 21, 30 and 34.

First order: a window of length 1, then a window of length 2. For each end, the table gives the best single value so far, the pair that ends there, and their sum.

- End 3: best single 0, pair 11, sum 11.
- End 4: best single 6, pair 7, sum 13.
- End 5: best single 6, pair 4, sum 10.
- End 6: best single 6, pair 7, sum 13.
- End 7: best single 6, pair 6, sum 12.
- End 8: best single 6, pair 10, sum 16.
- End 9: best single 6, pair 13, sum 19.

This order gives 19. The second order, a window of length 2 and then a window of length 1, gives the rows 11, 13, 13, 16, 12, 20 and 15, so it gives 20. The answer is the larger, 20.

## Why both orders are tried

The two windows are different lengths, and the longer one may sit on either side. A walk that keeps the best first window and adds the second window only finds answers where the first window comes before the second. Swapping the lengths finds the other answers. Together they cover every pair of non-overlapping windows, since in each pair one window comes first.
