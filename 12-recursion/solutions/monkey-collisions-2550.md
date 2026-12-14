# Solution: Count Collisions of Monkeys on a Polygon (2550)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2550](../diagrams/power-calculation-solution-2550.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each monkey has 2 directions"] --> B
 B["All moves: 2 to the n"] --> C
 C["Only 2 moves have no collision"] --> D
 D["Compute the power by halves"] --> E
 E["Subtract 2 modulo 10^9 + 7"]
```

</details>

## Problem and contract

[Problem 2550](https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/) puts one monkey on each vertex of a regular polygon with `n` vertices. All monkeys move at once to a neighboring vertex. A collision happens when two monkeys end on the same vertex or cross on an edge. Return the number of moves with at least one collision, modulo `10^9 + 7`. Official examples: `n = 3` gives 6, and `n = 4` gives 14. Official constraint: `3 <= n <= 10^9`.

## Approach

Each monkey chooses clockwise or anticlockwise, so there are `2^n` moves. If every monkey goes the same way, nobody meets, and that is 2 moves. If both ways appear around the circle, somewhere a monkey going clockwise has a neighbor ahead of it going anticlockwise, and the two cross on their shared edge. So every other move has a collision, and the answer is `2^n - 2`. The power is computed by a call that asks for the half exponent once, squares the result, and multiplies by 2 again when the exponent is odd. For `n` up to a billion that is at most 31 calls. The result is shifted by the modulus before the subtraction so it cannot go negative.

## Native code

```java
/** Standalone solution: only the two ways where every monkey turns the same way avoid a collision, so the answer is 2 to the power n minus 2 modulo 10^9 + 7, and the power is computed by a call that solves the half exponent once and squares it. */
public final class MonkeyCollisions {
    private static final long MOD = 1_000_000_007L;

    public int monkeyMove(int n) {
        return (int) ((power(2, n) - 2 + MOD) % MOD);
    }

    private long power(long base, int exponent) {
        if (exponent == 0) return 1;
        long half = power(base, exponent / 2);
        long result = half * half % MOD;
        if (exponent % 2 == 1) result = result * base % MOD;
        return result;
    }
}
```

## Complexity

Time O(log n) and space O(log n) for the calls, at most 31 waiting for `n` of a billion.

## What was tested

The official examples above, every `n` from 3 to 16 against a simulation that moves every monkey and checks for a shared vertex or a crossing on an edge, and 3000 random `n` up to a billion plus the largest `n` against a big integer power, in the module tests, plus 30000 random cases from a separate harness (seed 1046), where one case in forty also uses the simulation for `n` up to 14. The big integer check for large `n` shares the formula `2^n - 2` with the solution, so for large `n` it checks the power and the reduction, not the formula. The simulation checks the formula for small `n`.

## Mistakes to avoid

- Computing `2^n` by a loop. A billion steps is too slow.
- Letting the answer go negative after subtracting 2.
- Returning `2^n` and forgetting the two safe moves.
- Using an `int` for the product of two values below the modulus. It needs a `long`.
