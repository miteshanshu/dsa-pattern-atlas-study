# Solution: Preimage Size of Factorial Zeroes Function (793)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 793](../diagrams/recursive-binary-search-solution-793.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Range of x: 0 to 5(k + 1)"] --> B
 B["Zeros of the middle x"] --> C
 C["At least k: keep left half"] --> D
 D["Fewer than k: go right"] --> E
 E["Exactly k zeros: answer 5, else 0"]
```

</details>

## Problem and contract

[Problem 793](https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/) defines `f(x)` as the number of zeros at the end of `x` factorial, with 0 factorial equal to 1. Given `k`, return the number of non-negative integers `x` such that `f(x) = k`. Official examples: `k = 0` gives 5, `k = 5` gives 0, and `k = 3` gives 5. Official constraint: `0 <= k <= 10^9`.

## Approach

The zeros of `x` factorial are the number of factors of 5 in it, which is `x / 5 + x / 25 + x / 125 + ...`. That never falls when `x` grows, and it rises only at multiples of 5. So the numbers with exactly `k` zeros are a block of 5, or there are none. The class searches for the first `x` with at least `k` zeros, over 0 to `5 * (k + 1)`, which always reaches `k + 1` zeros. When the middle has at least `k` zeros the first such `x` is the middle or before it, so the range ends one before the middle. Otherwise it starts one past the middle. When the range is empty its low end is the first `x`. If its zeros are exactly `k`, the answer is 5, otherwise 0. The values need a `long`, because 5 times a billion passes the largest `int`.

## Native code

```java
/** Standalone solution: the trailing zeros of x factorial never fall as x grows and rise only at multiples of 5, so one call looks at the middle x and keeps the half that holds the first x with at least k zeros. When that x has exactly k zeros the answer is 5, otherwise 0. */
public final class FactorialZeroes {
    public int preimageSizeFZF(int k) {
        long first = firstAtLeast(0, 5L * (k + 1), k);
        return zeros(first) == k ? 5 : 0;
    }

    private long firstAtLeast(long low, long high, long k) {
        if (low > high) return low;
        long mid = low + (high - low) / 2;
        if (zeros(mid) >= k) return firstAtLeast(low, mid - 1, k);
        return firstAtLeast(mid + 1, high, k);
    }

    private static long zeros(long x) {
        long z = 0;
        while (x > 0) {
            x /= 5;
            z += x;
        }
        return z;
    }
}
```

## Complexity

Time O(log^2 k): about 33 calls for the largest `k`, each counting factors of 5 in about 14 steps. Space O(log k) for the calls.

## What was tested

The official examples above, every `k` from 0 to 400 against a scan that counts the factors of 5 in every number, and every `k` from 999999000 to 1000000000 against the set of values that the multiples of 5 reach, in the module tests, plus 30000 random cases from a separate harness (seed 1047) where one case in forty also uses the scan. The harness oracle for large `k` searches a window of 401 numbers near four fifths of `k` and shares the formula for the zeros with the solution, so it does not check that formula, while the scan checks it for small `k`.

## Mistakes to avoid

- Searching for the first `x` with exactly `k` zeros. It may not exist.
- Returning the count of numbers in the range and not 5 or 0.
- Using an `int` for 5 times `k`.
- Counting zeros with a factorial, which overflows at once.
