# Subarray Sum, Map Versus Window

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Four ways to count runs

The task is to count runs of neighbouring values with a given sum. Four forms exist in this repository or in an earlier chapter. I did not time them. The costs below come from the loops.

![Diagram: Subarray Sum, Map Versus Window](../diagrams/subarray-sum-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count runs with sum k"] --> B
 B["Add every run again: O of n cubed"] --> C
 C["Prefix cells, loop over pairs: O of n squared"] --> D
 D["Prefix and map: O of n expected"]
```

</details>

[Editable diagram](../diagrams/subarray-sum-methods.mmd).

## The forms side by side

| form | time | extra space | negative values |
| --- | --- | --- | --- |
| add every run again | O(n cubed) | O(1) | fine |
| prefix cells, loop over pairs | O(n squared) | O(n) | fine |
| prefix and map | O(n) expected | O(n) | fine |
| window with two edges | O(n) | O(1) | wrong |

Adding every run again lives in `SubarraySumOracle` and is the reference in the tests. The prefix cells with a loop over pairs is what the sum lessons of this chapter give, and it is correct but slow for large `n`. The prefix with a map is `SubarraySumCounts.countWithSum`. The window with two edges is the sliding window of the earlier chapter, and it is not a form of this class.

## Why a window fails on negative values

A window with two edges moves the right edge to add a value and the left edge to drop one, and it relies on the sum going one way when an edge moves. With only positive values that is true, so the window can be shrunk when the sum is too large. With the values `3 4 7 2 -3 1 4 2` and the target 7, the run `7 2 -3 1` has a prefix part, `7 2`, that already sums to 9, which is above the target, and the run still reaches 7 later because of the negative value. A window that shrinks at 9 never finds it. The map finds all four runs.

## What each practice problem uses

Problem 1524 keeps two counters for the parity of the prefixes. That is a map with two keys.

Problem 1546 keeps a set of prefixes and clears it after each pick. It asks for the most non-overlapping runs, so the set is only what lies after the last pick.

Problem 1477 keeps the latest boundary for each prefix in a map and an array of the best run within each prefix length.

## When to pick which

- If values can be negative or zero and an exact sum is asked, use the prefix and the map.
- If values are all positive and the sum is at most the target, a window is enough and needs no map.
- If the question only needs the parity of a sum, two counters replace the map.
- If the array changes between questions, none of these is right.

## The relation to the earlier lessons

The earlier lessons of this chapter read a run as a difference of two cells. This lesson uses the same difference but searches for the matching cell with a map. The Hashing chapter teaches the same problem as counting states, so the [map-based explanation](../../08-hashing/notes/07-subarray-sum-equals-k.md) and this one describe the same code from two sides.

## A test that ties them together

`SubarraySumCountsTest` checks the count on 3000 random arrays with values from -3 to 3 against the loop that adds every run, and the other three answers against their own oracles. So the map walk, the counters and the sets agree with plain loops on the same inputs, negative values included.
