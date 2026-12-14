# Solution: Divisor Game (1025)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1025](../diagrams/fibonacci-solution-1025.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Number n with no move: the player loses"] --> B
 B["Try each divisor x with 0 < x < n"] --> C
 C["Ask whether the other player loses at n - x"] --> D
 D["Win if any such move exists"] --> E
 E["Store the answer for n"]
```

</details>

## Problem and contract

[Problem 1025](https://leetcode.com/problems/divisor-game/) asks whether Alice, who moves first, wins when the number is `n` and a move picks a divisor `x` with `0 < x < n` and replaces `n` by `n - x`, both playing optimally. A player who cannot move loses. Official examples: `n = 2` gives `true`, and `n = 3` gives `false`. Official constraint: `1 <= n <= 1000`.

## Approach

A player at `n` wins if some divisor `x` leaves a number where the other player loses. So the method tries each `x` from 1 up to `n - 1`, keeps those that divide `n`, and asks the same question about `n - x`. The base case needs no code, because at `n = 1` the loop has no `x`, so the player cannot win. A table of `Boolean` entries stores each answer on first use, so every number up to `n` is worked out once. The first move tried is `x = 1`, so the deepest chain is `n` calls, at most 1000.

## Native code

```java
/** Standalone solution: a player wins at n if some divisor move leads to a number where the other player loses, so each n tries every divisor x and asks the same question about n - x, with the answers stored in a table. */
public final class DivisorGame {
    public boolean divisorGame(int n) {
        return wins(n, new Boolean[n + 1]);
    }

    private boolean wins(int n, Boolean[] memo) {
        if (memo[n] != null) return memo[n];
        boolean win = false;
        for (int x = 1; x < n && !win; x++) {
            if (n % x == 0 && !wins(n - x, memo)) win = true;
        }
        memo[n] = win;
        return win;
    }
}
```

## Complexity

Time O(n^2), since each of at most `n` numbers tries up to `n` values of `x`. Space O(n) for the table and up to `n` calls waiting. For `n` up to 1000 that is about half a million divisions. The answer is also true exactly when `n` is even, which is O(1), and the tests confirm it.

## What was tested

The official examples above, and every `n` from 1 to 1000 against a bottom-up table and against the rule that the answer is true exactly when `n` is even, in the module tests, plus 30000 random cases from a separate harness (seed 1041).

## Mistakes to avoid

- Letting `x` equal `n`. The move needs `0 < x < n`, so `n = 1` has no move.
- Forgetting the table. Without it the number of calls grows quickly for larger `n`.
- Reading `true` as the other player's result. The method returns whether the player to move wins.
- Treating the parity rule as the method. It is a result to check, and the page keeps the table version because that is the technique.
