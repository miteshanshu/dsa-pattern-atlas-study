# The contract of the halving classes and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What HalvingSearch promises

In `HalvingSearch`, `indexOf(sorted, target)` returns a position holding the target, or -1. The array must be sorted in non-decreasing order, which the method does not check. With duplicates it returns one of the matching positions, and which one is not promised. The method `firstAtLeast(sorted, target)` returns the first position whose value is at least the target, or the length of the array.

The method `firstTrue(low, high, test)` returns the smallest number from `low` to `high` where the test is true, or `high + 1` when it is false everywhere. The range must have `low` of at least 0, `high` below `Long.MAX_VALUE - 1`, and `low` at most `high + 1`, or the method throws `IllegalArgumentException`. The test must be false up to some number and true from there on, which the method does not check.

The method `trace(sorted, target)` lists one event per call as `low high mid`, with `none` in place of the middle for a call on an empty range. The method `probes(low, high, test)` lists the numbers the test was asked about, in order. The method `maxCalls(size)` returns the most calls any search over that many values makes, which is `floor(log2 size) + 2`, and 1 for no values.

## What the problem classes promise

- In `ArrangingCoins`, `arrangeCoins(n)` returns the number of complete rows of the staircase, for `n` from 1 to `2^31 - 1` by the official limits.
- In `SingleSortedElement`, `singleNonDuplicate(nums)` returns the item that appears once in a sorted array where every other item appears twice, for 1 to `10^5` items by the official limits. It does not check the shape of the array and it does not change it.
- In `FactorialZeroes`, `preimageSizeFZF(k)` returns how many non-negative `x` have exactly `k` zeros at the end of `x` factorial, which is 5 or 0, for `k` from 0 to `10^9` by the official limits.

The three standalone classes do not call the module class. Each carries its own recursion, so each can be pasted into a judge on its own.

![Diagram: the contract](../diagrams/recursive-binary-search-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Check the range"] --> B
 B["Empty range: return"] --> C
 C["Middle without overflow"] --> D
 D["Keep or drop the middle"] --> E
 E["Pass the answer back"]
```

</details>

## What the classes do not promise

- They do not check that the array is sorted or that the test is monotone.
- They do not choose among equal values.
- They do not accept a negative low end or a range that reaches `Long.MAX_VALUE`.
- The traces are lists of strings for teaching. They are not a fast way to search.
