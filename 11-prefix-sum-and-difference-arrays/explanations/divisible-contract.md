# Contract: Subarray Sum Divisible by K

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

This page fixes the input rules the [lesson](../notes/09-subarray-sum-divisible-by-k.md) and the code rely on, so the walk and the tests mean the same thing.

## The row itself

- Input: an array of `int` values and a divisor `k`.
- Output: the number of non-empty contiguous runs whose values sum to a multiple of `k`, as a `long`.
- `null` array: rejected with `NullPointerException`.
- Empty array: allowed, answer 0.
- `k < 1`: rejected with `IllegalArgumentException`. A divisor of zero has no remainder.
- Values may be negative, zero or positive, and of any `int` size.
- 0 is a multiple of every `k`, so a run that sums to 0 counts.

## The remainder

The remainder is always the least non-negative one, computed as `((x % k) + k) % k` on a `long`. Java's `%` keeps the sign of the left side, so `-3 % 5` is -3. Every value that touches the map is folded first: the seed, the walking prefix, and the lookup key of problem 1590. Two boundaries agree modulo `k` exactly when their folded residues are equal, which is what the [proof](divisible-proof.md) uses.

## Problem 974, Subarray Sums Divisible by K

- `1 <= nums.length <= 3 * 10^4`, `-10^4 <= nums[i] <= 10^4`, `2 <= k <= 10^4` per the saved official statement.
- The count can reach `n * (n + 1) / 2`, which is 450,015,000 at the largest size; the code keeps it in a `long` anyway.

## Problem 523, Continuous Subarray Sum

- `1 <= nums.length <= 10^5`, `0 <= nums[i] <= 10^9`, `1 <= k <= 2^31 - 1` per the saved official statement.
- A good run must have length at least two; a single value that is a multiple of `k` does not count.
- The sum of the whole array fits a signed 32-bit `int` per the statement, but the code still walks with a `long` prefix so nothing depends on that promise.

## Problem 1590, Make Sum Divisible by P

- `1 <= nums.length <= 10^5`, `1 <= nums[i] <= 10^9`, `1 <= p <= 10^9` per the saved official statement.
- Removing the whole array is not allowed. When the total is already divisible the answer is 0, the empty removal. When the shortest run that works is the whole array, or no run works, the answer is -1.

## Errors the code raises

The class [DivisibleSubarrays](../src/main/java/atlas/divisible/DivisibleSubarrays.java) rejects a `null` array on every method and a divisor below 1 on every method. The standalone solutions assume the official constraints above and do not re-check them.

![Diagram: the contract](../diagrams/divisible-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Array may be empty, never null"] --> B
 B["Divisor must be at least 1"] --> C
 C["Remainder folded to 0..k-1"] --> D
 D["Zero sum counts as divisible"] --> E
 E["Counts carried in long"]
```

</details>

[Editable diagram](../diagrams/divisible-contract.mmd).
