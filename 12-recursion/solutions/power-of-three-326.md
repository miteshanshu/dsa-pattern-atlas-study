# Solution: Power of Three (326)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 326](../diagrams/power-calculation-solution-326.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the number n"] --> B
 B["Below 1: return false"] --> C
 C["Equal to 1: return true"] --> D
 D["Not divisible by 3: return false"] --> E
 E["Ask the same about n / 3"]
```

</details>

## Problem and contract

[Problem 326](https://leetcode.com/problems/power-of-three/) gives an integer `n` and asks whether it is a power of three, which means `n` equals 3 to some integer exponent. Official examples: 27 gives true, 0 gives false, and -1 gives false. Official constraint: `-2^31 <= n <= 2^31 - 1`. The follow-up asks for a solution without loops or recursion, which this recursive solution does not give.

## Approach

The call counts the exponent down instead of building the power. A number below 1 is not a power of three, so it returns false. The number 1 is 3 to the 0, so it returns true. Any other power of three is divisible by 3 and leaves a smaller power of three when divided, so a number that is not divisible by 3 returns false and any other number asks the same question about `n / 3`. Each call has a smaller positive number, so the chain stops after at most 20 calls for an `int`.

## Native code

```java
/** Standalone solution: a call returns false for a number below 1 or not divisible by 3, returns true for 1, and otherwise asks the same question about the number divided by 3, so the calls count the exponent down. */
public final class PowerOfThree {
    public boolean isPowerOfThree(int n) {
        if (n < 1) return false;
        if (n == 1) return true;
        if (n % 3 != 0) return false;
        return isPowerOfThree(n / 3);
    }
}
```

## Complexity

Time O(log n) in base 3 and space O(log n) for the calls, at most 20 waiting for the largest `int`.

## What was tested

The official examples above, 1 and the smallest `int`, every number from -50 to 5000 against a loop that multiplies by 3, every power of three up to 3 to the 19 with the numbers just below and above it, and 5000 random `int` values, in the module tests, plus 30000 random cases from a separate harness (seed 1046) that covers all three problems. The loop in both places is a different method from the recursion.

## Mistakes to avoid

- Treating 0 as a power of three. No exponent gives it.
- Dividing a negative number. A negative number is never a power of three.
- Stopping at 3 instead of 1. The number 3 is divisible and asks about 1.
- Using floating point logarithms, which can round the wrong way.
