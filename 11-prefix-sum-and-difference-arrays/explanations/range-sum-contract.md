# Range Sum Contract

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `RangeSum` has these entry points. `build` takes an `int` array and returns the `long` array of sums with one extra cell. `inclusive` takes a built array and the two inclusive ends of a range and returns one difference. `countFlags` takes a `boolean` array and returns the prefix counts as `int`. `sumOddLengthWindows` and `sumOddLengthLinear` answer problem 1588 two ways. `vowelStrings` answers problem 2559 and `specialQueries` answers problem 3152. The class `RangeSumOracle` computes each answer with plain loops and is the reference in the tests.

![Diagram: Range Sum Contract](../diagrams/range-sum-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the inputs are not null"] --> B
 B["Check every query is inside the array"] --> C
 C["Build the prefix cells once"] --> D
 D["Answer each query by subtraction"]
```

</details>

[Editable diagram](../diagrams/range-sum-contract.mmd).

## Inputs

- A null array passed to `build`, `countFlags`, `sumOddLengthLinear`, `vowelStrings` or `specialQueries` throws `NullPointerException`.
- `inclusive` throws `IllegalArgumentException` when `l < 0`, when `r < l`, or when `r + 1` is past the last cell. For a built array of `n + 1` cells the largest allowed `r` is `n - 1`.
- `vowelStrings` and `specialQueries` throw `IllegalArgumentException` for a query with a negative start, with an end before its start, or with an end past the last position. Two tests check an end past the last position for `vowelStrings` and an end before its start for `specialQueries`.
- An empty word counts as not starting and ending with a vowel. The official problem says words have at least one letter, so this only matters for hand-made input.
- `build` and `countFlags` accept empty arrays and return the one-cell array `0`.
- The value range is whatever fits in `int`. Prefix cells are `long`.

## Outputs

- `build` returns a new array of length `n + 1`, and `pre[0]` is 0.
- `inclusive(pre, l, r)` returns `pre[r + 1] - pre[l]` as a `long`.
- `countFlags` returns `count[i]`, the number of true flags among the first `i` positions. The last cell is the total number of true flags.
- `sumOddLengthWindows` and `sumOddLengthLinear` return the same `long` total for the same array. A test compares them with the oracle on 2000 random arrays.
- `vowelStrings` returns one `int` per query, in query order.
- `specialQueries` returns one `boolean` per query, in query order. A range of one element is special.

## What stays untouched

The input arrays and query lists are never changed. A test compares an array before and after `build`, `sumOddLengthWindows` and `sumOddLengthLinear`. The other entry points only read their inputs.

## Sums and overflow

The prefix cells are `long`. The flag counts are `int`, since they cannot exceed the number of positions. The largest answer allowed by problem 1588 is 85,850,000, found by adding 1000 times each position count for 100 values, so even an `int` total holds. The class still uses `long` for the generic sums.

## What the contract does not cover

The class does not support updates, so a changed value needs a new build. It does not support two-dimensional ranges. It does not search for a range, it only sums or counts one that is given.
