# The contract of the power classes and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What PowerDivideAndConquer promises

In `PowerDivideAndConquer`, `linear(base, exponent, mod)`, `twoCalls(base, exponent, mod)` and `reuse(base, exponent, mod)` return the base to the power exponent modulo `mod`. The base is from 0 to `2^31 - 1`, the modulus is from 1 to `2^31 - 1`, and the exponent is from 0 up. For `linear` and `twoCalls` the exponent is at most `2000`, and for `reuse` it is at most `2^31 - 1`. Any other input throws an `IllegalArgumentException`. The exponent 0 returns `1 % mod`.

Also there, `returnTrace(base, exponent, mod)` returns the returns of the reuse form as `return e value`, from the exponent 0 up to the exponent asked. The methods `linearCallCount`, `twoCallsCallCount` and `reuseCallCount` return `e + 1`, `2e - 1` (and 1 for 0) and the number of binary digits plus 1.

## What RecursiveBinaryExponentiation promises

In `RecursiveBinaryExponentiation`, `power(base, exponent, mod)` returns the same power by squaring the base, for a base and a modulus from the same ranges and any exponent from 0 to `2^31 - 1`. The method `returnTrace` lists `return base exponent value` for every call, where the base is the squared base of that call. The method `exponentBits` returns the binary digits of the exponent. The method `callCount` returns the number of digits plus the number of ones, or 1 for the exponent 0, and `multiplicationCount` returns one less than that for an exponent above 0.

## What the problem classes promise

- In `PowerOfThree`, `isPowerOfThree(n)` returns true exactly when `n` is `3` to some exponent from 0 up. The official range is `-2^31` to `2^31 - 1`.
- In `MonkeyCollisions`, `monkeyMove(n)` returns `2^n - 2` modulo `10^9 + 7`, for `n` from 3 to `10^9` by the official limits.
- In `SubsequenceWidths`, `sumSubseqWidths(nums)` returns the sum of the widths of all non-empty subsequences modulo `10^9 + 7`, for 1 to `10^5` items from 1 to `10^5` by the official limits. The input array is not changed.

The three standalone classes do not call the module classes. Each carries its own recursion, so each can be pasted into a judge on its own.

![Diagram: the contract](../diagrams/power-calculation-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check base, exponent and mod"] --> B
 B["Return 1 % mod at exponent 0"] --> C
 C["Reuse or square"] --> D
 D["Reduce after each product"] --> E
 E["Return a long"]
```

</details>

## What the classes do not promise

- They do not accept a negative exponent. A negative exponent needs an inverse, which is a different problem.
- They do not accept a modulus above `2^31 - 1`, because a product could then pass the largest `long`.
- The linear and two-call forms do not accept a large exponent, since a chain or a tree of that size is not safe.
- The traces are lists of strings for teaching. They are not a fast way to compute a power.
