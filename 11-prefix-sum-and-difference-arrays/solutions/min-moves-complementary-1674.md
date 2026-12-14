# Solution: Minimum Moves to Make Array Complementary (1674)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1674](../diagrams/imos-solution-1674.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Axis is the target sum 2..2*limit"] --> B
 B["Per pair: one-move range and exact sum"] --> C
 C["Sweep the sum axis"] --> D
 D["Answer is n plus the lowest total"]
```

</details>

## Problem and contract

[Problem 1674](https://leetcode.com/problems/minimum-moves-to-make-array-complementary/) gives an even-length array and a `limit`. One move replaces any number by a value from `1` to `limit`. The array is complementary when `nums[i] + nums[n - 1 - i]` is the same for every `i`. Return the minimum moves. Official examples: `[1, 2, 4, 3]` with `limit = 4` gives `1`, `[1, 2, 2, 1]` with `limit = 2` gives `2`, and `[1, 2, 1, 2]` with `limit = 2` gives `0`. Official constraints: `2 <= n <= 10^5`, `1 <= nums[i] <= limit <= 10^5`, `n` is even.

## Approach

Pick a target sum `s`, from `2` to `2 * limit`. A pair `(a, b)` costs `0` when `a + b = s`, `1` when one move can reach `s`, which is when `min(a, b) + 1 <= s <= max(a, b) + limit`, and `2` otherwise. Start with a baseline of two per pair, which is `n` in total, then for each pair mark a decrement over the one-move range and another at its exact sum. A sweep over the sums gives the change from the baseline at each `s`, and the answer is `n` plus the lowest running sum. The marks array has `2 * limit + 3` cells so every stop mark has a home.

## Native code

```java
/** Standalone solution: minimum moves to one common pair sum, from two Imos range marks per pair on the sum axis. */
public final class MinimumMovesComplementary {
    public int minMoves(int[] nums, int limit) {
        int n = nums.length;
        int[] diff = new int[2 * limit + 3];
        for (int i = 0; i < n / 2; i++) {
            int a = nums[i], b = nums[n - 1 - i];
            int lo = Math.min(a, b) + 1, hi = Math.max(a, b) + limit, s = a + b;
            diff[lo]--;
            diff[hi + 1]++;
            diff[s]--;
            diff[s + 1]++;
        }
        int best = Integer.MAX_VALUE, run = 0;
        for (int s = 2; s <= 2 * limit; s++) {
            run += diff[s];
            best = Math.min(best, n + run);
        }
        return best;
    }
}
```

## Complexity

O(n + limit) time and O(limit) space.

## What was tested

The three official examples are checked: the first two in the module tests and the demo, and the third by the hand ledger, where both pairs sum to `3`. Against a direct per-sum cost oracle on 2000 random inputs in the module tests and on 30000 random cases from a separate harness, plus one full-limit run with `n = 10^5` and `limit = 10^5` that checks the answer stays between `0` and `n`.

## Mistakes to avoid

- Looking for the highest running sum: the marks are decrements from a baseline, so the lowest wins.
- Writing the one-move range as `[min, max + limit]`: the lower end is `min(a, b) + 1`, because replacing the smaller number by one reaches at least `min + 1`.
- Skipping the exact-sum mark: the pair already at the target would cost one instead of zero.
