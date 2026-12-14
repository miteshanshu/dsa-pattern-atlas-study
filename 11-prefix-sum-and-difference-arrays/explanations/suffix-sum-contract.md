# Suffix Sum Contract

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `SuffixSum` has these entry points. `build` takes an `int` array and returns the `long` array of suffix sums with one extra cell at the end. `inclusive` takes a built array and the two inclusive ends of a range and returns one difference. `countFlags` takes a `boolean` array and returns the suffix counts as `int`. `maxSplitScore` answers problem 1422, `bestClosingHour` answers problem 2483 and `maxProfitTwoTrades` answers problem 123. The class `SuffixSumOracle` computes each answer with plain loops and is the reference in the tests.

![Diagram: Suffix Sum Contract](../diagrams/suffix-sum-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the inputs are not null"] --> B
 B["Check the range or the string is valid"] --> C
 C["Build the cells from the right"] --> D
 D["Answer by one cell or one subtraction"]
```

</details>

[Editable diagram](../diagrams/suffix-sum-contract.mmd).

## Inputs

- A null argument to `build`, `countFlags`, `maxSplitScore`, `bestClosingHour` or `maxProfitTwoTrades` throws `NullPointerException`. `inclusive` throws it for a null array.
- `inclusive` throws `IllegalArgumentException` when `l < 0`, when `r < l`, or when `r + 1` is past the last cell. For a built array of `n + 1` cells the largest allowed `r` is `n - 1`.
- `maxSplitScore` throws `IllegalArgumentException` for a string shorter than 2, since a cut needs a non-empty part on each side. It treats every character other than `1` as a zero, and the official problem allows only `0` and `1`.
- `bestClosingHour` accepts an empty string and returns 0. It treats every character other than `Y` as a quiet hour, and the official problem allows only `Y` and `N`.
- `maxProfitTwoTrades` accepts an empty array and returns 0. The prices are non-negative integers in the official problem.
- `build` and `countFlags` accept empty arrays and return the one-cell array `0`.

## Outputs

- `build` returns a new array of length `n + 1`, and `suf[n]` is 0. The first cell is the total.
- `inclusive(suf, l, r)` returns `suf[l] - suf[r + 1]` as a `long`.
- `countFlags` returns `count[i]`, the number of true flags at positions `i` and later. The first cell is the total number of true flags.
- `maxSplitScore` returns the largest score over the cuts before positions 1 to `n - 1`.
- `bestClosingHour` returns the earliest hour from 0 to `n` with the smallest penalty.
- `maxProfitTwoTrades` returns the largest profit of at most two non-overlapping trades, and 0 when no trade helps.

## What stays untouched

The input arrays and strings are never changed. A test compares an array before and after `build` and after `maxProfitTwoTrades`.

## Sums and overflow

The suffix cells are `long`. The flag counts and the answers of the three problems are `int`. Each trade in problem 123 earns at most 100000, the largest price, so two trades earn at most 200000 and an `int` is enough. The tests include 100000 prices alternating between 0 and 100000, which give exactly 200000.

## What the contract does not cover

The class does not support updates, so a changed value needs a new build. It does not support two-dimensional ranges. It does not handle more than two trades, and it does not search for a range, it only sums or counts one that is given.
