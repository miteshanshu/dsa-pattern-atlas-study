# Solution: Sum of Digits in Base K (1837)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1837](../diagrams/basic-recursion-solution-1837.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case: n is 0, return 0"] --> B
 B["Last digit is n mod k"] --> C
 C["Rest of the number is n div k"] --> D
 D["Return digit plus the rest"]
```

</details>

## Problem and contract

[Problem 1837](https://leetcode.com/problems/sum-of-digits-in-base-k/) gives an integer `n` in base 10 and a base `k`, and asks for the sum of the digits of `n` after converting it to base `k`, with each digit read as a base 10 number and the sum returned in base 10. Official examples: `n = 34, k = 6` gives `9`, and `n = 10, k = 10` gives `1`. Official constraints: `1 <= n <= 100` and `2 <= k <= 10`.

## Approach

The last digit of `n` in base `k` is `n % k`, and the digits before it are the digits of `n / k`. So the sum is `n % k` plus the sum for `n / k`. The base case is `n == 0`, which has no digits and sums to 0. Each call divides `n` by `k >= 2`, so the input shrinks and the calls stop after as many calls as `n` has base-`k` digits, plus the base case.

## Native code

```java
/** Standalone solution: peel the last digit in base k and recurse on the rest, with zero as the base case. */
public final class SumDigitsBaseK {
    public int sumBase(int n, int k) {
        if (n == 0) return 0;
        return n % k + sumBase(n / k, k);
    }
}
```

## Complexity

O(log n) time, counted in base `k`, and O(log n) stack depth. For the official limits the depth is at most 8, counting the base case, since 100 has 7 digits in base 2.

## What was tested

The official examples above, all 900 pairs of `n` from 1 to 100 and `k` from 2 to 10 against a digit loop, in the module tests, plus 30000 random cases from a separate harness (seed 1039).

## Mistakes to avoid

- Using `n % 10` instead of `n % k`: the digits must be base `k`.
- Returning 1 at `n == 1`: the base case at 0 also handles the input 1 and keeps one rule for every input.
- Using `n / 10`: the rest is `n / k`.
