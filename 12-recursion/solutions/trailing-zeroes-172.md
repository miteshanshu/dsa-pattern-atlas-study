# Solution: Factorial Trailing Zeroes (172)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 172](../diagrams/factorial-solution-172.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Zeros come from factors of 5"] --> B
 B["Below 5 there are none"] --> C
 C["n divided by 5 multiples of 5"] --> D
 D["Add the count for n divided by 5"]
```

</details>

## Problem and contract

[Problem 172](https://leetcode.com/problems/factorial-trailing-zeroes/) asks for the number of trailing zeroes in `n!`. Official examples: `n = 3` gives `0`, `n = 5` gives `1`, and `n = 0` gives `0`. Official constraint: `0 <= n <= 10^4`. The statement has a follow-up that asks for logarithmic time, which this solution meets.

## Approach

A trailing zero is a factor of 10, and `n!` has more factors of 2 than of 5, so the zeros are the factors of 5. There are `n / 5` multiples of 5 up to `n`, each with one factor of 5. Dividing each by 5 leaves the numbers `1..n / 5`, whose extra factors of 5 are the factors of 5 in `(n / 5)!`. So the answer is `n / 5` plus the answer for `n / 5`, with 0 below 5 as the base case. The input shrinks by a factor of 5 at each call.

## Native code

```java
/** Standalone solution: the zeros of n! are its factors of 5, which are n / 5 from the multiples of 5 plus the factors of 5 inside (n / 5)!, found by one call on n / 5. */
public final class TrailingZeroes {
    public int trailingZeroes(int n) {
        if (n < 5) return 0;
        return n / 5 + trailingZeroes(n / 5);
    }
}
```

## Complexity

O(log n) time, since the chain has about `log5 n` calls, and O(log n) stack. For `n = 10000` it is six calls.

## What was tested

The official examples above, every `n` from 0 to 800 against the zeros at the end of the exact decimal digits of `n!`, and `n = 10000` giving `2499`, in the module tests, plus 30000 random cases against a loop that counts the factors of 5 (seed 1040).

## Mistakes to avoid

- Counting only `n / 5`: multiples of 25 have two factors of 5, and so on.
- Dividing by 10: a zero needs a 2 and a 5, and the 5 is the scarce one.
- Computing `n!` first: it is far beyond any integer type, and it is not needed.
- A base case that is not reached: the call is on `n / 5`, which is smaller for `n >= 5`, and below 5 it stops.
