# Solution: Minimum Value to Get Positive Step by Step Sum (1413)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1413: given an array of integers `nums`, you choose a positive start value, then in each step you add `nums[i]` to it from left to right. Return the minimum positive start value such that the running sum is never less than 1. Official limits: `1 <= nums.length <= 100` and `-100 <= nums[i] <= 100`.

![Diagram: Solution: Minimum Value to Get Positive Step by Step Sum (1413)](../diagrams/prefix-sum-solution-1413.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Running total of the values"] --> B
 B["Find the lowest total, including 0"] --> C
 C["Start must lift it to 1"] --> D
 D["Answer: 1 minus the lowest total"]
```

</details>

[Editable diagram](../diagrams/prefix-sum-solution-1413.mmd).

## Approach

Write the running total of the values, starting from 0 for the empty walk. The total after step `i` with start `s` is `s + total[i]`. It stays at least 1 for every step exactly when `s >= 1 - total[i]` for every `i`, so the start must be at least `1 - lowest`, where `lowest` is the smallest running total. The empty walk counts, with total 0, so the lowest is never above 0 and the answer is never below 1. One variable keeps the running total and another keeps the lowest, so no array is needed.

## Native code

```java
/** Standalone solution: the smallest start value that keeps every running total at least 1, from the lowest prefix sum. */
public final class StepByStepSum {
    public int minStartValue(int[] nums) {
        int run = 0, lowest = 0;
        for (int v : nums) {
            run += v;
            lowest = Math.min(lowest, run);
        }
        return 1 - lowest;
    }
}
```

## Complexity

Time O(n) for one pass over `n` values. Space O(1) for two variables. With at most 100 values of at most 100 in size, a total never leaves the range of -10000 to 10000, so an `int` is enough.

## What was tested

The native class returns 5, 1 and 5 on the three official examples. It matches a loop that tries every start from 1 upward on 3000 random arrays of length 2 to 13 with values from -10 to 10, in the JUnit class `PrefixSumPracticeTest`. A separate harness compares the standalone class with its own start-by-start loop on 30000 random arrays (seed 1021) and printed `ok 30000 seed 1021`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Starting the lowest at the first total instead of 0, which gives a start below 1 when every total is positive. Returning `-lowest` without the 1. Taking the largest total instead of the lowest. Checking only the final total. Trying every start in a loop on a longer array, which is slow without a reason. Adding the start inside the loop when it is only needed at the end.

## A dry run on -3 2 -3 4 2

Official example 1 answers 5. The running totals of the values are -3, -1, -4, 0 and 2. With the empty walk the totals are 0, -3, -1, -4, 0, 2, so the lowest is -4. The start must be at least `1 - (-4) = 5`.

- From start 5 the totals are 2, 4, 1, 5 and 7. All are at least 1, and the lowest is 1.
- From start 4 the totals are 1, 3, 0, 4 and 6. The third total is 0, so 4 fails.

Example 2, `1 2`, has totals 1 and 3 with the lowest at 0, so the answer is 1. Example 3, `1 -2 -3`, has totals 1, -1 and -4 with the lowest -4, so the answer is 5.

## Why the lowest total decides

Every total with start `s` is `s` plus a fixed number, the running total of the values. Adding `s` moves all the totals up by the same amount, so the lowest one stays the lowest. If the lowest total reaches at least 1, all the others do too. So only the lowest needs to be checked, and the smallest `s` that lifts it to 1 is `1 - lowest`.
