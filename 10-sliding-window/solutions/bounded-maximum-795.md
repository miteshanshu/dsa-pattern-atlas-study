# Solution: Number of Subarrays with Bounded Maximum (795)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 795: given an integer array `nums` and two integers `left` and `right`, return the number of contiguous non-empty subarrays whose maximum element lies in `[left, right]`. The answer is guaranteed to fit in a 32-bit integer. Official limits: `1 <= nums.length <= 10^5`, `0 <= nums[i] <= 10^9` and `0 <= left <= right <= 10^9`.

![Diagram: Solution: Number of Subarrays with Bounded Maximum (795)](../diagrams/at-most-difference-solution-795.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["atMost bound: maximum at most bound"] --> B
 B["A value above bound resets the run"] --> C
 C["Each right adds i minus lastBig"] --> D
 D["atMost right minus atMost left minus 1"]
```

</details>

[Editable diagram](../diagrams/at-most-difference-solution-795.mmd).

## Approach

Let `atMost(b)` be the number of subarrays whose maximum is at most `b`. A subarray has maximum in `[left, right]` when its maximum is at most `right` and not at most `left - 1`, so the answer is `atMost(right) - atMost(left - 1)`. That is the difference form of the lesson, with a budget on the maximum instead of a sum. For `atMost(b)`, a subarray ending at `i` has maximum at most `b` exactly when it holds no value above `b`. Let `lastBig` be the index of the latest value above `b`, or -1. Then the valid starts are `lastBig + 1` through `i`, and the loop adds `i - lastBig`. This `lastBig + 1` is where the shrinking edge of the window would stop, so I keep it directly. No sum or frequency is needed, because a maximum rule is decided by one value at a time.

## Native code

```java
/** Standalone solution: count subarrays whose maximum lies in [left, right] as atMost(right) minus atMost(left - 1). */
public final class BoundedMaximumWindow {
    /** Subarrays whose maximum is at most bound: each right end adds the run since the last larger value. */
    private long atMost(int[] nums, long bound) {
        long total = 0;
        int lastBig = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > bound) lastBig = i;
            total += i - lastBig;
        }
        return total;
    }

    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        return (int) (atMost(nums, right) - atMost(nums, (long) left - 1));
    }
}
```

## Complexity

Time O(n) for two scans. Space O(1). Each `atMost` can reach `n(n+1)/2`, which is about 5 billion for 100000 elements, so it is a `long`. Only the difference is promised to fit in an `int`, so the cast happens after the subtraction. The call for `left - 1` takes a `long` because `left` can be 0, and `atMost(-1)` is 0, since every value is at least 0.

## What was tested

The native class returns 3 and 7 on the two official examples. It matches a direct count over every subarray on 2000 random arrays of length 1 to 14 with values 0 to 7 and a random valid pair of bounds each round, in `AtMostDifferencePracticeTest`. The separate harness (seed 1018, 30000 cases) also uses values up to 10^9, and printed `ok 30000 seed 1018`.

## Mistakes to avoid

Casting each `atMost` to an `int` before subtracting. The two counts can exceed the `int` range even when their difference does not. Treating `left - 1` as an `int` when `left` is 0. Dropping subarrays that hold values below `left`. They are fine, because only the maximum has to be in range. Counting subarrays whose maximum is exactly `left` or exactly `right` separately and adding them.

## A dry run on 2 1 4 3 with left = 2 and right = 3

Official example 1 answers 3.

**atMost(3).** Values above 3 are the 4 at index 2.

- **i 0, value 2.** No big value yet, `lastBig` is -1. Added 1. Total 1.
- **i 1, value 1.** Added 2. Total 3.
- **i 2, value 4.** Above 3, so `lastBig` is 2. Added 0. Total 3.
- **i 3, value 3.** Added `3 - 2 = 1`. Total 4.

**atMost(1).** Values above 1 are the 2, the 4 and the 3.

- **i 0.** The 2 is above 1, `lastBig` is 0. Added 0.
- **i 1, value 1.** Added `1 - 0 = 1`. Total 1.
- **i 2 and i 3.** Both values are above 1, so both add 0. Total 1.

The answer is `4 - 1 = 3`: `[2]`, `[2, 1]` and `[3]`. For example 2, `2 9 2 5 6` with bounds 2 and 8, `atMost(8)` is 7, `atMost(1)` is 0, and the answer is 7.

## Why the two counts subtract to the bounded maximum

Every subarray with maximum at most `left - 1` also has maximum at most `right`, because `left <= right`. So the first set contains the second, and the difference is the set whose maximum is above `left - 1` and at most `right`, which is the set with maximum in `[left, right]`. Because the values are whole numbers, "above `left - 1`" means "at least `left`".
