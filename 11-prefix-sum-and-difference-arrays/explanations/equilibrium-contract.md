# Equilibrium Contract

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the classes promise

The class `Equilibrium` has these entry points. `total` returns the sum of an `int` array as a `long`. `firstIndex` returns the leftmost position whose left sum equals its right sum, or -1. `allIndices` returns every such position. `leftRightDifferences` returns `|left - right|` for every position as a `long` array. `minAverageDifferenceIndex` answers problem 2256 and `goodSplits` answers problem 1712. The class `EquilibriumOracle` recomputes each answer by adding each side again, and it is the reference in the tests.

![Diagram: Equilibrium Contract](../diagrams/equilibrium-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the array is not null"] --> B
 B["Add the total as a long"] --> C
 C["Walk with a running left sum"] --> D
 D["Return a position, a list or a count"]
```

</details>

[Editable diagram](../diagrams/equilibrium-contract.mmd).

## Inputs

- A null array throws `NullPointerException` in `total`, `firstIndex`, `allIndices`, `leftRightDifferences` and `goodSplits`.
- `minAverageDifferenceIndex` throws `IllegalArgumentException` for an empty array, since it must return a position. The official problem has at least one value. A null array throws `NullPointerException` there too, since the method reads the length first.
- `firstIndex` and `allIndices` accept an empty array. There is no position, so `firstIndex` returns -1 and `allIndices` returns an empty array.
- `goodSplits` returns 0 for fewer than three values, since three non-empty parts need three values. Its values must not be negative, as the official problem says, because the search for the second cut relies on the prefix sums never decreasing.
- `leftRightDifferences` accepts an empty array and returns an empty array.

## Outputs

- `total` is the sum of all values. For an empty array it is 0.
- `firstIndex` is in `0` to `n - 1`, or -1 when no position balances.
- `allIndices` is increasing and has no repeats. Its first value, when it has one, equals `firstIndex`.
- `leftRightDifferences[i]` is never negative, and it is 0 exactly at the equilibrium indices.
- `minAverageDifferenceIndex` returns the smallest position with the smallest gap. The gap uses integer division on both averages, and an empty back part has the average 0.
- `goodSplits` returns the number of good splits modulo 1,000,000,007.

## What stays untouched

The input arrays are never changed. A test compares an array before and after the calls.

## Sums and overflow

Every sum is a `long`. A test uses three values of `Integer.MAX_VALUE`, whose total is larger than any `int`, and the leftmost balance point is still found. The standalone class for problem 2574 uses `int`, because the official limits keep the total at most 100,000,000.

## What the contract does not cover

The classes do not support updates, so a changed value needs a new pass. They do not handle two-dimensional arrays. They do not find balance points of a weighted or circular array, and they do not search for a split with more than three parts.
