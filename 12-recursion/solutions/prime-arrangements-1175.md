# Solution: Prime Arrangements (1175)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1175](../diagrams/factorial-solution-1175.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the primes up to n"] --> B
 B["Primes fill the prime places"] --> C
 C["The rest fill the other places"] --> D
 D["Factorial of each count, reduced"] --> E
 E["Multiply the two, reduce again"]
```

</details>

## Problem and contract

[Problem 1175](https://leetcode.com/problems/prime-arrangements/) asks for the number of permutations of 1 to `n` in which every prime number sits at a prime index, counted from 1, modulo `10^9 + 7`. Official examples: `n = 5` gives `12`, and `n = 100` gives `682289015`. Official constraint: `1 <= n <= 100`.

## Approach

Count the primes `p` from 2 to `n` by trial division. The `p` primes must go to the `p` prime indices, in any order, and the other `n - p` numbers go to the other indices in any order, so the answer is `p! * (n - p)!`. The factorial is a linear recursion with base case `k == 0` and a reduction after each product, so no value passes the modulus. The product of the two factorials is taken in a `long` and reduced once more. The deepest chain is at most 76 calls.

## Native code

```java
/** Standalone solution: primes go to prime places and the rest to the other places, so the answer is p! times (n - p)! modulo 10^9 + 7, each factorial taken by a linear recursion. */
public final class PrimeArrangements {
    private static final int MOD = 1_000_000_007;

    public int numPrimeArrangements(int n) {
        int primes = 0;
        for (int v = 2; v <= n; v++) {
            boolean prime = true;
            for (int d = 2; d * d <= v; d++) {
                if (v % d == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) primes++;
        }
        return (int) ((long) factorial(primes) * factorial(n - primes) % MOD);
    }

    private int factorial(int k) {
        if (k == 0) return 1;
        return (int) ((long) k * factorial(k - 1) % MOD);
    }
}
```

## Complexity

Time O(n * sqrt(n)) for the trial division plus O(n) for the two chains. Stack depth is at most `n - p + 1`, which is at most 76 for `n = 100`.

## What was tested

The official examples above, every `n` from 1 to 9 against a search over every permutation, and every `n` from 1 to 100 against exact big integers, in the module tests, plus 30000 random cases from a separate harness (seed 1040).

## Mistakes to avoid

- Counting 1 as a prime. It is not, so it goes with the non-primes.
- Forgetting the second factorial: the other numbers can also be arranged.
- Reducing only at the end: the product overflows a `long` well before 25!.
- Multiplying two reduced values in an `int`: the product needs a `long`.
