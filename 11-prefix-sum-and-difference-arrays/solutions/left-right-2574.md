# Solution: Left and Right Sum Differences (2574)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2574: given a 0-indexed integer array `nums` of size `n`, define `leftSum[i]` as the sum of the elements to the left of index `i`, or 0 if there is none, and `rightSum[i]` as the sum of the elements to the right of index `i`, or 0 if there is none. Return an integer array `answer` of size `n` where `answer[i] = |leftSum[i] - rightSum[i]|`. Official limits: `1 <= nums.length <= 1000` and `1 <= nums[i] <= 10^5`.

![Diagram: Solution: Left and Right Sum Differences (2574)](../diagrams/equilibrium-solution-2574.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add all values once: total"] --> B
 B["Right = total - left - value"] --> C
 C["Gap = absolute left minus right"] --> D
 D["Add the value to left, next index"]
```

</details>

[Editable diagram](../diagrams/equilibrium-solution-2574.mmd).

## Approach

Add all values once to get the total. Walk the positions from the left with a running left sum. The right sum of position `i` is the total minus the left sum minus the value at `i`, so the gap is the absolute value of the left sum minus that. Then add the value to the left sum. No array of cells is built, so the extra space is only the answer array. The [proof page](../explanations/equilibrium-proof.md) shows why the right sum has that form.

## Native code

```java
/** Standalone solution: the total once, then the right sum of each index is the total minus the left sum minus the value. */
public final class LeftRightGap {
    public int[] differences(int[] nums) {
        int total = 0;
        for (int v : nums) total += v;
        int[] answer = new int[nums.length];
        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            int right = total - left - nums[i];
            answer[i] = Math.abs(left - right);
            left += nums[i];
        }
        return answer;
    }
}
```

## Complexity

Time O(n) for the total and O(n) for the walk. Space O(1) besides the answer. The largest total is 1000 values of 100000, which is 100,000,000, so `int` is enough here.

## What was tested

The native class returns `15 1 11 22` and `0` on the two official examples. In `EquilibriumPracticeTest` the native class matches the loop oracle on 3000 random arrays of length 1 to 14 with values from 1 to 100000. In `EquilibriumTest` the main class matches the oracle on 2000 random arrays with values from -1000 to 1000. A separate harness compares the native class with its own direct loop on 30000 random cases (seed 1024) and printed `ok 30000 seed 1024`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Using `total - left` as the right sum, which leaves the value at `i` on the right side. Adding the value to the left sum before computing the gap. Forgetting the absolute value. Taking the sum of `leftSum` and `rightSum` arrays for every position, which is a loop per position. Using the wrong end cases, since the first left sum and the last right sum are 0.

## A dry run on 10 4 8 3

Official example 1 answers `15 1 11 22`. The total is 25 and the left sum starts at 0.

- Position 0: right is 25 - 0 - 10 = 15, gap 15. Then left becomes 10.
- Position 1: right is 25 - 10 - 4 = 11, gap 1. Then left becomes 14.
- Position 2: right is 25 - 14 - 8 = 3, gap 11. Then left becomes 22.
- Position 3: right is 25 - 22 - 3 = 0, gap 22.

Example 2, `1`, has total 1, left 0 and right `1 - 0 - 1 = 0`, so the answer is `0`.

## Why the total is enough

The array is the values before `i`, the value at `i`, and the values after `i`. Their sums add up to the total, so the sum after `i` is the total minus the other two. The left sum is the only part that changes from one position to the next, and it changes by the value just passed. That is why one running variable gives every gap.
