# Count Zero-Sum Subarrays Ledger

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The array

The array is `1 -1 2 -2 3`, with 5 values. The results below were printed by a run of `ZeroSumDemo`, and `ZeroSumSubarraysTest` pins the counts and compares them with the oracle. At each step the lookup is for the prefix itself, and a prefix is recorded only after its count is added.

![Diagram: Count Zero-Sum Subarrays Ledger](../diagrams/zero-sum-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map: prefix 0 seen once"] --> B
 B["Step 2: prefix 0, one run"] --> C
 C["Step 4: prefix 0 again, two more"] --> D
 D["Zero runs: 3"]
```

</details>

[Editable diagram](../diagrams/zero-sum-ledger.mmd).

## Step by step

| step | value | prefix | earlier equal | total |
| --- | --- | --- | --- | --- |
| 1 | 1 | 1 | 0 | 0 |
| 2 | -1 | 0 | 1 | 1 |
| 3 | 2 | 2 | 0 | 1 |
| 4 | -2 | 0 | 2 | 3 |
| 5 | 3 | 3 | 0 | 3 |

At step 2 the prefix returns to 0, which was seen once, at the seed boundary, so the run `1 -1` closes. At step 4 the prefix is 0 again, now seen twice, so two runs close: `2 -2` with the boundary after step 2, and `1 -1 2 -2` with the seed boundary. Step 5 adds nothing. The count is 3.

## Problem 1512 on 1 2 3 1 1 3

The official example answers 4. The walk adds the stored count of each value before recording it: `1` adds 0, `2` adds 0, `3` adds 0, the second `1` adds 1, the third `1` adds 2, and the second `3` adds 1. The total is 4, the pairs (0,3), (0,4), (3,4) and (2,5).

## Problem 437 on the official tree with target 8

The official example answers 3. The tree is `10` with children `5` and `-3`, `5` with children `3` and `2`, `-3` with child `11`, `3` with children `3` and `-2`, and `2` with child `1`. Three walks reach prefix 18 and find the root's prefix 10 in the map:

- At the left `3`: the walk `10 5 3` has prefix 18, and 10 is in the map, so the path `5 3` sums to 8.
- At `1`: the walk `10 5 2 1` has prefix 18, and 10 is in the map, so the path `5 2 1` sums to 8.
- At `11`: the walk `10 -3 11` has prefix 18, and 10 is in the map, so the path `-3 11` sums to 8.

Every other lookup misses, and the count is 3.

## Problem 2364 on 4 1 3 3

The official example answers 5. The keys `nums[i] - i` are `4`, `0`, `1`, `0`. Only positions 1 and 3 share a key, so there is 1 good pair. All pairs number `4 * 3 / 2 = 6`, and the bad pairs are `6 - 1 = 5`.

## What to do with your own array

Pick five values with a negative one. Write the prefixes and count, for each prefix, how many times it appeared before. Add the counts by hand and compare. Then change one value so that a prefix repeats, and watch the count grow by the stored number.
