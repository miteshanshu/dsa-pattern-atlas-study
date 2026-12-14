# Longest Subarray Sum Ledger

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The array

The array is `2 -1 4 -3 1 5`, with 6 values and the target 3. The results below were printed by a run of `LongestSubarrayDemo`, and `LongestSubarraySumTest` pins the lengths and compares them with the oracle. At each step the lookup is for `prefix - 3`, and a prefix is recorded only the first time it appears.

![Diagram: Longest Subarray Sum Ledger](../diagrams/subarray-longest-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map: prefix 0 first at boundary 0"] --> B
 B["Step 3: prefix 5, earliest 2 at 1, length 2"] --> C
 C["Step 5: prefix 3, earliest 0 at 0, length 5"] --> D
 D["Longest run: 5"]
```

</details>

[Editable diagram](../diagrams/subarray-longest-ledger.mmd).

## Step by step

| step | value | prefix | look up | earliest | length | best |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | 2 | 2 | -1 | no | - | 0 |
| 2 | -1 | 1 | -2 | no | - | 0 |
| 3 | 4 | 5 | 2 | 1 | 2 | 2 |
| 4 | -3 | 2 | -1 | no | - | 2 |
| 5 | 1 | 3 | 0 | 0 | 5 | 5 |
| 6 | 5 | 8 | 5 | 3 | 3 | 5 |

At step 4 the prefix 2 appears again, but the map keeps boundary 1, the first time. That choice is what makes step 5 find the run `2 -1 4 -3 1` of length 5: with the later boundary 4 the length would have been 1. The three runs with sum 3 are `-1 4` at step 3, `2 -1 4 -3 1` at step 5 and `-3 1 5` at step 6.

## Problem 2389 on 4 5 2 1 with the queries 3 10 21

The official example answers `2 3 4`. The sorted copy is `1 2 4 5` with prefix sums `0 1 3 7 12`. Query 3 fits the smallest 2 values. Query 10 fits the smallest 3, since `7 <= 10` but `12 > 10`. Query 21 fits all 4.

## Problem 1124 on 9 9 6 0 6 6 9

The official example answers 3. The walk is +1 for more than 8 hours and -1 otherwise: `1 2 1 0 -1 -2 -1`.

| step | hours | prefix | lookup prefix - 1 | earliest | length | best |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | 9 | 1 | positive prefix | - | 1 | 1 |
| 2 | 9 | 2 | positive prefix | - | 2 | 2 |
| 3 | 6 | 1 | positive prefix | - | 3 | 3 |
| 4 | 0 | 0 | -1 | no | - | 3 |
| 5 | 6 | -1 | -2 | no | - | 3 |
| 6 | 6 | -2 | -3 | no | - | 3 |
| 7 | 9 | -1 | -2 | 6 | 1 | 3 |

While the prefix is positive the whole prefix from the start is well-performing, so the best is the position itself. After it drops, the only match is the short interval at step 7.

## Problem 2488 on 3 2 1 4 5 with k = 4

The official example answers 3. The pivot is at position 3. The left walk counts balances: `1`, `2` and `3` are all less than 4, so the counts are balance 0 once (the empty left side), -1 once, -2 once and -3 once. The right walk starts at the pivot with balance 0 and needs a left balance of 0 or 1, which gives the run `4`. At `5` the balance is 1 and needs a left balance of -1 or 0, which gives `4 5` and `1 4 5`. The total is 3.

## What to do with your own array

Pick six values with a negative one and a target. Write the prefixes and, for each step, the prefix to look up and its earliest boundary. Find the longest run by hand and compare. Then change a value so that some prefix repeats, and watch the map keep the first boundary.
