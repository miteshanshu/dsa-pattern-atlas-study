# Prefix Sum Ledger

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The array

The array is `2 -5 1 3 -4 6 -2`, with 7 values. Every number below was printed by a run of `PrefixSumDemo` and the totals are pinned in `PrefixSumTest`. The cell `pre[i]` is the sum of the first `i` values.

![Diagram: Prefix Sum Ledger](../diagrams/prefix-sum-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre[0] = 0"] --> B
 B["Add 2: pre[1] = 2"] --> C
 C["Add -5: pre[2] = -3"] --> D
 D["Add 1: pre[3] = -2"]
```

</details>

[Editable diagram](../diagrams/prefix-sum-ledger.mmd).

## Cell by cell

| i | value added | pre[i] |
| --- | --- | --- |
| 0 | none | 0 |
| 1 | 2 | 2 |
| 2 | -5 | -3 |
| 3 | 1 | -2 |
| 4 | 3 | 1 |
| 5 | -4 | -3 |
| 6 | 6 | 3 |
| 7 | -2 | 1 |

The smallest cell is -3, at positions 2 and 5. The largest is 3, at position 6. The total is the last cell, which is 1.

## Range questions

- The range `[1, 4)` covers `-5 1 3`. The rule gives `pre[4] - pre[1] = 1 - 2 = -1`. A direct loop gives -5 + 1 + 3 = -1.
- The range `[3, 6)` covers `3 -4 6`. The rule gives `pre[6] - pre[3] = 3 - (-2) = 5`. A direct loop gives 3 - 4 + 6 = 5.
- The range `[0, 7)` is the whole array. The rule gives `pre[7] - pre[0] = 1`, which is the total.
- The range `[4, 4)` is empty. The rule gives `pre[4] - pre[4] = 0`.

## Cuts

The total is 1. A cut before position `i` has left sum `pre[i]` and right sum `1 - pre[i]`.

| cut before | left | right | left at least right |
| --- | --- | --- | --- |
| 1 | 2 | -1 | yes |
| 2 | -3 | 4 | no |
| 3 | -2 | 3 | no |
| 4 | 1 | 0 | yes |
| 5 | -3 | 4 | no |
| 6 | 3 | -2 | yes |

Three cuts qualify, so `waysToSplit` returns 3 and the oracle returns 3.

## Running totals from a start

The walk adds the seven values one by one. The smallest cell is -3, so the smallest start that keeps every total at least 1 is `1 - (-3) = 4`.

- From start 4 the totals are 6, 1, 2, 5, 1, 7 and 5. All are at least 1. The lowest is 1.
- From start 3 the totals are 5, 0, 1, 4, 0, 6 and 4. The second total is 0, which is below 1, so start 3 fails.

So the answer is 4. The class and the oracle both print 4.

## What to do with your own array

Pick five values with some negatives. Build the cells by hand, one add per row. Read two ranges off the cells, one that starts at the front and one that starts in the middle. Then pick the cut where the left sum first reaches the right sum. Last, find the smallest start by looking at the lowest cell, and check it by walking the totals.
