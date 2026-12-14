# Subarray Sum Ledger

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The array

The array is `3 4 7 2 -3 1 4 2`, with 8 values and the target 7. The results below were printed by a run of `SubarraySumDemo`, and `SubarraySumCountsTest` pins the count and compares counts with the oracle. At each step the prefix is the sum so far, the lookup is for `prefix - 7`, and the map is read before the prefix is recorded.

![Diagram: Subarray Sum Ledger](../diagrams/subarray-sum-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map: prefix 0 seen once"] --> B
 B["Step 2: prefix 7, look up 0, found 1"] --> C
 C["Step 6: prefix 14, look up 7, found 1"] --> D
 D["Total: 4 runs"]
```

</details>

[Editable diagram](../diagrams/subarray-sum-ledger.mmd).

## Step by step

| step | value | prefix | look up | found | total |
| --- | --- | --- | --- | --- | --- |
| 1 | 3 | 3 | -4 | 0 | 0 |
| 2 | 4 | 7 | 0 | 1 | 1 |
| 3 | 7 | 14 | 7 | 1 | 2 |
| 4 | 2 | 16 | 9 | 0 | 2 |
| 5 | -3 | 13 | 6 | 0 | 2 |
| 6 | 1 | 14 | 7 | 1 | 3 |
| 7 | 4 | 18 | 11 | 0 | 3 |
| 8 | 2 | 20 | 13 | 1 | 4 |

The four runs are `3 4` at step 2, `7` at step 3, `7 2 -3 1` at step 6 and `1 4 2` at step 8. At step 6 the prefix 14 is already in the map once, from step 3, so the map holds the prefix 14 with a count of 2 after that step. That count matters if the target were 0.

## Problem 1524 on 1 3 5

The even counter starts at 1 for the empty prefix and the odd counter at 0.

| step | value | prefix parity | added | even | odd | total |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | 1 | odd | 1 | 1 | 1 | 1 |
| 2 | 3 | even | 1 | 2 | 1 | 2 |
| 3 | 5 | odd | 2 | 2 | 2 | 4 |

The official example answers 4. At step 3 the odd prefix pairs with the two even prefixes, giving the runs `1 3 5` and `3 5`.

## Problem 1546 on -1 3 5 1 4 2 -9 with the target 6

The official example answers 2. The set holds the prefixes since the last pick.

| value | prefix | look up | found | picks | set after |
| --- | --- | --- | --- | --- | --- |
| -1 | -1 | -7 | no | 0 | -1, 0 |
| 3 | 2 | -4 | no | 0 | -1, 0, 2 |
| 5 | 7 | 1 | no | 0 | -1, 0, 2, 7 |
| 1 | 8 | 2 | yes | 1 | 8 |
| 4 | 12 | 6 | no | 1 | 8, 12 |
| 2 | 14 | 8 | yes | 2 | 14 |
| -9 | 5 | -1 | no | 2 | 5, 14 |

The first pick is `5 1`, found when the prefix 8 matches the earlier prefix 2. The set is cleared, and the second pick is `4 2`, found when the prefix 14 matches the prefix 8.

## Problem 1477 on 7 3 4 7 with the target 7

The official example answers 2. The array `best` holds the shortest target run within each prefix length, and "none" means no run yet.

| step | value | prefix | look up | earlier boundary | best so far | answer |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | 7 | 7 | 0 | 0 | none, 1 | none |
| 2 | 3 | 10 | 3 | no | none, 1, 1 | none |
| 3 | 4 | 14 | 7 | 1 | none, 1, 1, 1 | 3 |
| 4 | 7 | 21 | 14 | 3 | none, 1, 1, 1, 1 | 2 |

At step 3 the run `3 4` has length 2 and `best` at boundary 1 is 1, so the answer is 3. At step 4 the run `7` has length 1 and `best` at boundary 3 is 1, so the answer is 2.

## What to do with your own array

Pick six values with a negative one and a target. Write the prefixes. For each step, write the prefix to look up and what the map holds. Count the runs by hand and compare. Then try a target of 0 and see which steps add a count.
