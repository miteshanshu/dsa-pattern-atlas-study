# Count Zero-Sum Subarrays Contract

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `ZeroSumSubarrays` has these entry points. `countZeroSum` returns the number of non-empty runs whose sum is 0, as a `long`. `goodPairs` returns the number of pairs with equal values for problem 1512. `countBadPairs` returns the number of bad pairs for problem 2364, as a `long`. `countPaths` returns the number of downward paths whose sum is the target for problem 437. The class `ZeroSumOracle` recomputes each answer by looking at every run, every pair or every downward path, and it is the reference in the tests.

![Diagram: Count Zero-Sum Subarrays Contract](../diagrams/zero-sum-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the array is not null"] --> B
 B["Seed the map with the empty prefix"] --> C
 C["Walk: count equals, then record"] --> D
 D["Return a long count"]
```

</details>

[Editable diagram](../diagrams/zero-sum-contract.mmd).

## Inputs

- A null array throws `NullPointerException` in `countZeroSum`, `goodPairs` and `countBadPairs`, and so does a null array in the standalone classes.
- An empty array is accepted. `countZeroSum` returns 0.
- A null tree root is accepted by `countPaths` and returns 0, as the official problem says for an empty tree.
- Values may be negative or zero in `countZeroSum`. The official problems add their own limits: 1512 has `1 <= nums.length <= 100` and `1 <= nums[i] <= 100`, 437 has 0 to 1000 nodes with values from -10^9 to 10^9 and a target from -1000 to 1000, and 2364 has `1 <= nums.length <= 10^5` and `1 <= nums[i] <= 10^9`.

## Outputs

- `countZeroSum` is between 0 and `n * (n - 1) / 2`. A single zero gives 1, and `0 0 0` gives 6.
- `goodPairs` is between 0 and `n * (n - 1) / 2` and fits an `int` under the official limits.
- `countBadPairs` is between 0 and `n * (n - 1) / 2`, which passes the `int` range at the official limit, so it is a `long`.
- `countPaths` is between 0 and the number of downward paths, and fits an `int` under the official limits.

## What stays untouched

The input arrays are never changed. A test compares arrays before and after the calls.

## Sums and overflow

Prefixes are `long`. In problem 437 a walk of 1000 values of 10^9 reaches 10^12, which passes the `int` range, while the target stays an `int` as the official signature says. Counts of runs and pairs are `long` where the official limits let them pass the `int` range.

## The standalone classes

`GoodPairs.numIdenticalPairs`, `PathSumCounter.pathSum` and `BadPairsCounter.countBadPairs` follow the official signatures. They keep the same walks as the main class.

## What the contract does not cover

The classes do not support updates to the array or the tree. `countZeroSum` fixes the target at 0; the general target is the lesson two before this one. `countPaths` counts only downward paths. The map has no worst-case lookup bound, and the contract promises the answers, not a time bound.
