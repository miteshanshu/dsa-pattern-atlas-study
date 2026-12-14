[Queue](../README.md) | [Repository root](../../README.md)

# 486. Predict the Winner

## What the problem asks

Two players take turns removing a number from either end of an array and adding it to their own score. The first player starts, both play well, and the question is whether the first player finishes level or ahead.

The official contract is at https://leetcode.com/problems/predict-the-winner/ and its examples answer false for `1 5 2` and true for `1 5 233 7`.

## Three hints, in order

- The state of the game is the range still on the table, so the question for any range is the best lead the player to move can get from it.
- Taking the left end gives that number minus the best lead the other player can get from the rest, and taking the right end gives the same with the other end.
- The answer for the whole array is the lead from the full range, and a lead of zero or more is a win; remembering each range keeps the work from blowing up.

## The solution

```java
    public boolean predictTheWinner(int[] nums) {
        int[][] memo = new int[nums.length][nums.length];
        for (int[] row : memo) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        return best(nums, 0, nums.length - 1, memo) >= 0;
    }

    private int best(int[] nums, int left, int right, int[][] memo) {
        if (left == right) {
            return nums[left];
        }
        if (memo[left][right] != Integer.MIN_VALUE) {
            return memo[left][right];
        }
        int takeLeft = nums[left] - best(nums, left + 1, right, memo);
        int takeRight = nums[right] - best(nums, left, right - 1, memo);
        memo[left][right] = Math.max(takeLeft, takeRight);
        return memo[left][right];
    }
```

The lead is written from the point of view of the player to move, which is why the other player's best lead is subtracted. The base case is a single value, where the player to move takes it and the lead is that value.

## What it costs

- One entry per range, so quadratic space in the number of values.
- Each range is computed once, so quadratic time.
- Without the memo the same range is recomputed from both ends, which is exponential.

## What the tests check

- Both official examples, a single value and a pair of equal values.
- Two hundred random arrays of up to nine values, each compared against a plain recursion with no memo.


![Diagram: compare the two ends](../diagrams/rv-solution-486.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Compare the two ends"]
 A --> B["Take the better lead"]
 B --> C["Remember the range"]
```

</details>
