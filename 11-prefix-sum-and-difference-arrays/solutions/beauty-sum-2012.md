# Solution: Sum of Beauty in the Array (2012)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2012: given a 0-indexed integer array `nums`, for each index `i` with `1 <= i <= nums.length - 2` the beauty of `nums[i]` is 2 if `nums[j] < nums[i] < nums[k]` for all `0 <= j < i` and all `i < k <= nums.length - 1`, otherwise 1 if `nums[i - 1] < nums[i] < nums[i + 1]`, otherwise 0. Return the sum of the beauty of all `nums[i]` with `1 <= i <= nums.length - 2`. Official limits: `3 <= nums.length <= 10^5` and `1 <= nums[i] <= 10^5`.

![Diagram: Solution: Sum of Beauty in the Array (2012)](../diagrams/product-self-solution-2012.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Smallest value after, from the right"] --> B
 B["Largest value before, running"] --> C
 C["Before less, after greater: add 2"] --> D
 D["Else neighbours bracket it: add 1"]
```

</details>

[Editable diagram](../diagrams/product-self-solution-2012.mmd).

## Approach

"All values before are smaller" is the same as "the largest value before is smaller", and "all values after are larger" is the same as "the smallest value after is larger". So store the smallest value from each position to the right, and keep the largest value so far as one running variable while walking from the left. At each inner position, add 2 if the running maximum is below the value and the value is below the stored minimum of the positions after it. Otherwise add 1 if the two neighbours bracket it. This is the same shape as the lesson, a prefix aggregate and a suffix aggregate, but the aggregates are a maximum and a minimum, not products. The lesson page says so.

## Native code

```java
/** Standalone solution: the smallest value to the right of each index is stored, the largest to the left is a running value. */
public final class BeautySum {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int[] suffixMin = new int[n];
        suffixMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) suffixMin[i] = Math.min(suffixMin[i + 1], nums[i]);
        int prefixMax = nums[0];
        int total = 0;
        for (int i = 1; i <= n - 2; i++) {
            if (prefixMax < nums[i] && nums[i] < suffixMin[i + 1]) total += 2;
            else if (nums[i - 1] < nums[i] && nums[i] < nums[i + 1]) total += 1;
            prefixMax = Math.max(prefixMax, nums[i]);
        }
        return total;
    }
}
```

## Complexity

Time O(n) for the right pass and O(n) for the left pass. Space O(n) for the stored minimums. The sum is at most 2 * 99998, so `int` is enough.

## What was tested

The native class returns 2, 1 and 0 on the three official examples. In `ProductExceptSelfTest` and `ProductExceptSelfPracticeTest` the main class and the native class match a direct check, which compares the value with every value before and after, on 3000 random arrays each with values from 1 to 9, and the array `1 2 ... 100000` gives `2 * 99998` in both. A separate harness compares the native class with its own direct check on 30000 random cases (seed 1025) and printed `ok 30000 seed 1025`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Comparing the value with the stored minimum at the same position, which includes the value itself, so no position can pass. Including the value in the running maximum before the test. Using at-most comparisons instead of strict ones. Counting the first and last positions. Adding 1 on top of 2 when both conditions hold, since the 1 case only applies when the 2 case does not.

## A dry run on 2 4 6 4

Official example 2 answers 1. The stored minimums from the right are `2 4 4 4`.

- Position 1, value 4: the largest before is 2, which is smaller, but the smallest after is 4, which is not larger. Not 2. The neighbours give 2 < 4 < 6, so add 1.
- Position 2, value 6: the largest before is 4, which is smaller, but the smallest after is 4, which is not larger. The neighbours give 4 < 6 < 4, which fails, so add 0.

The sum is 1. On `1 2 3`, position 1 has the largest before 1 and the smallest after 3, so it gets 2, and on `3 2 1` nothing qualifies.

## Why a running maximum and a stored minimum are enough

A value is larger than every value before it exactly when it is larger than the largest of them, and smaller than every value after it exactly when it is smaller than the smallest of them. The question is about the extremes only. The running maximum is known when the walk reaches the position, and the minimum after the position has to be prepared by a pass from the right, so one aggregate is a variable and the other is a stored array.
