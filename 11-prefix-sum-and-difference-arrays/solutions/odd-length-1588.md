# Solution: Sum of All Odd Length Subarrays (1588)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1588: given an array of positive integers `arr`, return the sum of all possible odd-length subarrays of `arr`. A subarray is a contiguous subsequence of the array. Official limits: `1 <= arr.length <= 100` and `1 <= arr[i] <= 1000`. The official follow-up asks whether it can be solved in O(n) time.

![Diagram: Solution: Sum of All Odd Length Subarrays (1588)](../diagrams/range-sum-solution-1588.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix cells of the values"] --> B
 B["Pick an odd window length"] --> C
 C["Each window: one subtraction"] --> D
 D["Add every window sum"]
```

</details>

[Editable diagram](../diagrams/range-sum-solution-1588.mmd).

## Approach

Build the prefix cells of the values. For each odd length `len` and each start, the window sum is `pre[start + len] - pre[start]`, so one subtraction gives a window, and the total is the sum of all of them. There are about `n squared / 4` windows, which is fine for at most 100 values. The follow-up asks for O(n). The class `RangeSum.sumOddLengthLinear` in the main module does that: it adds `arr[i]` times `((i + 1) * (n - i) + 1) / 2`, the number of odd-length subarrays that hold position `i`. The [proof page](../explanations/range-sum-proof.md) shows why that count is right. The standalone class below is the window version, not the O(n) version.

## Native code

```java
/** Standalone solution: every window sum comes from one prefix array, one subtraction per window. */
public final class OddLengthTotal {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length;
        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + arr[i];
        int total = 0;
        for (int len = 1; len <= n; len += 2) {
            for (int start = 0; start + len <= n; start++) total += pre[start + len] - pre[start];
        }
        return total;
    }
}
```

## Complexity

Time O(n squared) for the windows, plus O(n) to build the cells. Space O(n) for the cells. The largest possible total is 85,850,000 for 100 values of 1000, so an `int` is enough. The O(n) form runs in O(n) time and O(1) space.

## What was tested

The native class returns 58, 3 and 66 on the three official examples. In `RangeSumTest` the window form and the O(n) form both match a direct triple loop on 2000 random arrays of length 1 to 30 with values from 1 to 1000. In `RangeSumPracticeTest` the native class matches the oracle on a 100-value array of 1000s. A separate harness compares the native class with its own direct loop on 30000 random arrays (seed 1022) and printed `ok 30000 seed 1022`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Counting only windows that start at 0. Stepping the length by 1 instead of 2, which adds even windows too. Reading `pre[start + len - 1]` and dropping the last value of each window. Using the O(n) formula without the plus 1 before the division, which undercounts when both factors are odd. Rebuilding the cells inside the loop.

## A dry run on 1 4 2 5 3

Official example 1 answers 58. The prefix cells are 0, 1, 5, 7, 12 and 15.

- Length 1: the windows sum to 1, 4, 2, 5 and 3, which is 15.
- Length 3: `pre[3] - pre[0] = 7`, `pre[4] - pre[1] = 11` and `pre[5] - pre[2] = 10`, which is 28.
- Length 5: `pre[5] - pre[0] = 15`.

The total is 15 + 28 + 15 = 58. Example 2, `1 2`, has only the two windows of length 1, so the answer is 3. Example 3, `10 11 12`, has windows 10, 11 and 12, then the whole array 33, so the answer is 33 + 33 = 66.

## Why the formula counts windows

A window holds position `i` when its start is at or before `i` and its end is at or after `i`. The start has `i + 1` choices and the end has `n - i`. The window has odd length exactly when the start and end are an even distance apart, and counting those pairs gives `((i + 1) * (n - i) + 1) / 2`. For the array `1 4 2 5 3` the counts are 3, 4, 5, 4 and 3, and the weighted sum is 58, the same as the windows.
