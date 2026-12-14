# Longest Subarray Sum, Map Versus Window

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three ways to find the longest run

The task is the length of the longest run of neighbouring values with a given sum. Three forms exist in this repository or in an earlier chapter. I did not time them. The costs below come from the loops.

![Diagram: Longest Subarray Sum, Map Versus Window](../diagrams/subarray-longest-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Longest run with sum k"] --> B
 B["Add every run again: O of n cubed"] --> C
 C["First-occurrence map: O of n expected"] --> D
 D["Window with two edges: wrong on negatives"]
```

</details>

[Editable diagram](../diagrams/subarray-longest-methods.mmd).

## The forms side by side

| form | time | extra space | negative values |
| --- | --- | --- | --- |
| add every run again | O(n cubed) | O(1) | fine |
| first-occurrence map | O(n) expected | O(n) | fine |
| window with two edges | O(n) | O(1) | wrong |

Adding every run again lives in `LongestSubarrayOracle` and is the reference in the tests. The first-occurrence map is `LongestSubarraySum.longestWithSum`. The window with two edges is the sliding window of the earlier chapter, and it is not a form of this class.

## Why the count map is not enough

The previous lesson keeps how often each prefix appeared, because every earlier boundary gives one more run. Here the count is useless and the position is everything: the longest run that ends at `j` starts at the earliest boundary with the matching prefix, so the map keeps the first position of each prefix and never updates it. Same walk, different stored value.

## Why a window fails here

With the values `2 -1 4 -3 1 5` and the target 3, the longest run `2 -1 4 -3 1` has a prefix part, `2 -1 4`, that already sums to 5, above the target, and the run still reaches 3 later because of the negative values. A window that shrinks at 5 never finds it. Only positive values give the window its one-way sums, and this row is about the negative case.

## What each practice problem uses

Problem 2389 sorts the values and binary searches prefix sums, because a subsequence does not care about positions. No map is needed, and the page says so.

Problem 1124 keeps the earliest index of each prefix of a +1/-1 walk in an offset array, which is a first-occurrence map with array speed.

Problem 2488 keeps counts of each balance on the left of the pivot and matches them from the right. It counts runs instead of finding the longest one, and the page says so.

## When to pick which

- If values can be negative or zero and the longest run with an exact sum is asked, use the first-occurrence map.
- If the count of runs is asked, use the count map of the previous lesson.
- If values are all positive and the sum is at most the target, a window is enough.
- If positions do not matter, sort first and leave the map aside.

## A test that ties them together

`LongestSubarraySumTest` checks the longest length on 3000 random arrays with values from -3 to 3 against the loop that adds every run, and the other three answers against their own oracles. So the first-occurrence walk, the sorted prefixes, the offset array and the balance counts agree with plain loops on the same inputs, negative values included.
