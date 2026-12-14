# Count Zero-Sum Subarrays, Map Versus Window

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three ways to count the runs

The task is the number of runs of neighbouring values with sum 0. Three forms exist in this repository or in an earlier chapter. I did not time them. The costs below come from the loops.

![Diagram: Count Zero-Sum Subarrays, Map Versus Window](../diagrams/zero-sum-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count runs with sum zero"] --> B
 B["Add every run again: O of n squared"] --> C
 C["Frequency map: O of n expected"] --> D
 D["Window with two edges: wrong on negatives"]
```

</details>

[Editable diagram](../diagrams/zero-sum-methods.mmd).

## The forms side by side

| form | time | extra space | negative values |
| --- | --- | --- | --- |
| add every run again | O(n squared) | O(1) | fine |
| frequency map | O(n) expected | O(n) | fine |
| window with two edges | O(n) | O(1) | wrong |

Adding every run again lives in `ZeroSumOracle` and is the reference in the tests. The frequency map is `ZeroSumSubarrays.countZeroSum`. The window with two edges is the sliding window of the earlier chapter, and it is not a form of this class.

## Why the window fails here

With the values `1 -1 2 -2 3`, the run `1 -1 2 -2` has a prefix part, `1 -1 2`, that already sums to 2, above the target, and the run still reaches 0 later because of the negative values. A window that grows past the target and shrinks never finds it. Only positive values give the window its one-way sums, and this row is about the general case.

## Why the earliest and latest positions are not enough

The two lessons before this one store positions: the longest run keeps the earliest boundary of each prefix, and a shortest run would keep the latest. A count needs every boundary, so the map stores how often each prefix appeared. One pair of boundaries gives one run, and the count of pairs is what the walk adds.

## When to pick which

- If the values may be negative or zero and the count with an exact sum is asked, use the frequency map.
- If the longest or shortest run is asked, use the position maps of the two lessons before this one.
- If values are all positive and the sum is at most the target, a window is enough.
- If the key is not a prefix, as in the pairs of problem 1512 or the derived key of problem 2364, the same frequency map still applies; a window does not.

## A test that ties them together

`ZeroSumSubarraysTest` checks the count on 3000 random arrays with values from -3 to 3 against the loop that adds every run, and the other three answers against their own oracles. So the frequency walk, the pair counts and the tree walk agree with plain loops on the same inputs, negative values and zeros included.
