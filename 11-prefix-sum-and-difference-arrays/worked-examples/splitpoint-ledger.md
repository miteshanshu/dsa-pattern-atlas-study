# Ledger: one array and the three problems

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## Building the two arrays

The array is `a = [3, -1, 4, -2, 5, -3]`. From the left, `ending` is the best run that ends at the position, and `pre` is the best run inside the prefix:

| i | a[i] | ending | pre |
|---|------|--------|-----|
| 0 | 3 | 3 | 3 |
| 1 | -1 | 2 | 3 |
| 2 | 4 | 6 | 6 |
| 3 | -2 | 4 | 6 |
| 4 | 5 | 9 | 9 |
| 5 | -3 | 6 | 9 |

From the right, `starting` is the best run that starts at the position, and `suf` is the best run inside the suffix:

| i | a[i] | starting | suf |
|---|------|----------|-----|
| 5 | -3 | -3 | -3 |
| 4 | 5 | 5 | 5 |
| 3 | -2 | 3 | 5 |
| 2 | 4 | 7 | 7 |
| 1 | -1 | 6 | 7 |
| 0 | 3 | 9 | 9 |

So `pre = [3, 3, 6, 6, 9, 9]` and `suf = [9, 7, 7, 5, 5, -3]`. The cuts give `k = 1: 3 + 7 = 10`, `k = 2: 3 + 7 = 10`, `k = 3: 6 + 5 = 11`, `k = 4: 6 + 5 = 11` and `k = 5: 9 + (-3) = 6`. The best total is `11`, first reached at cut `3`, with left `[3, -1, 4]` worth `6` and right `[-2, 5, -3]` worth `5`. The demo prints both arrays, the total with the pair oracle agreeing, and the cut.

## The three parts of problem 1013

`arr = [0, 2, 1, -6, 6, -7, 9, 1, 2, 0, 1]` has total `9`, so a third is `3`. The prefix sums are `0, 2, 3, -3, 3, -4, 5, 6, 8, 8` for positions `0` to `9`. The first cut is at position `2`, where the sum first reaches `3`. Then position `7` reaches `6`, which is two thirds, so the answer is true, with parts `[0, 2, 1]`, `[-6, 6, -7, 9, 1]` and `[2, 0, 1]`, each worth `3`. For `[0, 2, 1, -6, 6, 7, 9, -1, 2, 0, 1]` the total is `21` and a third is `7`, and the prefix sums `0, 2, 3, -3, 3, 10, 19, 18, 20, 20` never hit `7`, so the answer is false. For `[3, 3, 6, 5, -2, 2, 5, 1, -9, 4]` the total is `18` and a third is `6`. The prefix reaches `6` at position `1` and `12` at position `2`, so the answer is true, with parts `[3, 3]`, `[6]` and `[5, -2, 2, 5, 1, -9, 4]`.

## The days of problem 2100

`security = [5, 3, 3, 3, 5, 6, 2]` with `time = 2`. The run counts ending at each day are `before = [0, 1, 2, 3, 0, 0, 1]` and the run counts starting at each day are `after = [0, 4, 3, 2, 1, 0, 0]`. Day `1` has `before = 1`, which is below `2`. Day `2` has `2` and `3`, and day `3` has `3` and `2`, so both are good. The answer is `[2, 3]`, matching the official example. For `[1, 1, 1, 1, 1]` with `time = 0` every count is at least zero, so every day is good. For `[1, 2, 3, 4, 5, 6]` with `time = 2` every `before` is `0`, so no day is good.

## The cut of problem 2163

`nums = [7, 9, 5, 8, 1, 3]`, so `n = 2`. The smallest sum of two elements from each prefix is `left = 16, 12, 12` for the prefixes that end at positions `1`, `2` and `3`. The largest sum of two elements from each suffix is `13, 11, 4` for the suffixes that start at positions `2`, `3` and `4`. The cuts give `16 - 13 = 3`, `12 - 11 = 1` and `12 - 4 = 8`, so the answer is `1`, matching the official example. For `[3, 1, 2]`, `n = 1`, the cut at `1` gives `3 - 2 = 1` and the cut at `2` gives `1 - 2 = -1`, so the answer is `-1`.

![Diagram: the ledger](../diagrams/splitpoint-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre = 3,3,6,6,9,9"] --> B
 B["suf = 9,7,7,5,5,-3"] --> C
 C["Cut 3: 6 + 5 = 11"] --> D
 D["Direct search agrees"]
```

</details>


## The same cells in the code

`SplitPoint.prefixBestSubarray` and `suffixBestSubarray` run exactly these steps, `SplitPointOracle` rescans every range and tries every pair of runs, and the test class requires them equal on hundreds of random arrays. The demo prints the sample above and the official examples with their oracles.
