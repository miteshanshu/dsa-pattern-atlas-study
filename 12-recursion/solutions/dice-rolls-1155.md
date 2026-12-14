# Solution: Number of Dice Rolls With Target Sum (1155)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1155](../diagrams/fibonacci-solution-1155.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["State: dice left and sum still needed"] --> B
 B["No dice left: 1 only if the sum is 0"] --> C
 C["Prune sums that cannot be reached"] --> D
 D["Add the ways for each face 1 to k"] --> E
 E["Store the sum modulo 10^9 + 7"]
```

</details>

## Problem and contract

[Problem 1155](https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/) asks for the number of ways to roll `n` dice, each with faces `1` to `k`, so that the faces add up to `target`, modulo `10^9 + 7`. Official examples: `n = 1, k = 6, target = 3` gives `1`, `n = 2, k = 6, target = 7` gives `6`, and `n = 30, k = 30, target = 500` gives `222616187`. Official constraints: `1 <= n, k <= 30` and `1 <= target <= 1000`.

## Approach

Let the state be the dice left and the sum still needed. With no dice left the answer is `1` if the sum needed is `0`, and `0` otherwise. With dice left, the sum needed must be at least the dice left and at most the dice left times `k`, or the answer is `0` at once. Otherwise add, over every face from 1 to `k`, the answer for one die fewer and the sum reduced by that face. A table with a row for each number of dice and a column for each sum stores every answer, reduced modulo `10^9 + 7`, using `-1` as the empty mark. The deepest chain is `n + 1` calls, at most 31.

## Native code

```java
/** Standalone solution: the ways to reach a sum with some dice add up the ways for each face of the next die, and a table keeps each (dice, sum) answer so it is computed once, modulo 10^9 + 7. */
public final class DiceRolls {
    private static final int MOD = 1_000_000_007;

    public int numRollsToTarget(int n, int k, int target) {
        int[][] memo = new int[n + 1][target + 1];
        for (int[] row : memo) java.util.Arrays.fill(row, -1);
        return ways(n, k, target, memo);
    }

    private int ways(int dice, int k, int left, int[][] memo) {
        if (dice == 0) return left == 0 ? 1 : 0;
        if (left < dice || left > dice * k) return 0;
        if (memo[dice][left] >= 0) return memo[dice][left];
        long total = 0;
        for (int face = 1; face <= k; face++) total += ways(dice - 1, k, left - face, memo);
        memo[dice][left] = (int) (total % MOD);
        return memo[dice][left];
    }
}
```

## Complexity

Time O(n * min(target, n * k) * k), at most `30 * 900 * 30`, which is about 810000 steps. Space O(n * target) for the table and `n + 1` calls waiting.

## What was tested

The official examples above, every `n` from 1 to 4, `k` from 1 to 5 and `target` from 1 to 25 against a search over every roll, and a target of 1000 for 30 dice of 30 faces, which no roll can reach, in the module tests, plus 30000 random cases against a bottom-up table and one case in 50 against a search, from a separate harness (seed 1041).

## Mistakes to avoid

- Using `0` as the empty mark. A state with no ways has the answer `0`, so the table starts at `-1`.
- Skipping the early return. A target above `n * k` would still make many calls.
- Adding the faces in an `int`. Thirty values below `10^9 + 7` can pass the range, so the sum is a `long`.
- Letting the sum needed go negative into the table. The early return stops it first.
