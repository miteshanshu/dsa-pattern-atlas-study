# Range Sum Ledger

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The array

The array is `3 -1 4 1 -5 9 2`, with 7 values. The cells and the queries `[2, 5]`, `[0, 6]` and `[3, 3]` were printed by a run of `RangeSumDemo` and are pinned in `RangeSumTest`. The queries `[1, 3]` and `[4, 6]` are read off the same cells by hand, and the random test against the oracle covers every range. The cell `pre[i]` is the sum of the first `i` values.

![Diagram: Range Sum Ledger](../diagrams/range-sum-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre[0] = 0"] --> B
 B["Add 3: pre[1] = 3"] --> C
 C["Add -1: pre[2] = 2"] --> D
 D["Add 4: pre[3] = 6"]
```

</details>

[Editable diagram](../diagrams/range-sum-ledger.mmd).

## Cell by cell

| i | value added | pre[i] |
| --- | --- | --- |
| 0 | none | 0 |
| 1 | 3 | 3 |
| 2 | -1 | 2 |
| 3 | 4 | 6 |
| 4 | 1 | 7 |
| 5 | -5 | 2 |
| 6 | 9 | 11 |
| 7 | 2 | 13 |

The total is the last cell, 13.

## Range queries with inclusive ends

- `[2, 5]` covers `4 1 -5 9`. The rule gives `pre[6] - pre[2] = 11 - 2 = 9`. A direct loop gives 9.
- `[1, 3]` covers `-1 4 1`. The rule gives `pre[4] - pre[1] = 7 - 3 = 4`.
- `[4, 6]` covers `-5 9 2`. The rule gives `pre[7] - pre[4] = 13 - 7 = 6`.
- `[0, 6]` is the whole array. The rule gives `pre[7] - pre[0] = 13`.
- `[3, 3]` is the single value 1. The rule gives `pre[4] - pre[3] = 7 - 6 = 1`.

## Flags for problem 2559

The words are `aba bcb ece aa e`. The flag says whether a word starts and ends with a vowel.

| position | word | flag | count after it |
| --- | --- | --- | --- |
| 0 | aba | yes | 1 |
| 1 | bcb | no | 1 |
| 2 | ece | yes | 2 |
| 3 | aa | yes | 3 |
| 4 | e | yes | 4 |

The cells are `0 1 1 2 3 4`. The queries then read:

- `[0, 2]`: `count[3] - count[0] = 2 - 0 = 2`.
- `[1, 4]`: `count[5] - count[1] = 4 - 1 = 3`.
- `[1, 1]`: `count[2] - count[1] = 1 - 1 = 0`.

The answers are 2, 3 and 0, as in the official example.

## Flags for problem 3152

The array is `4 3 1 6`. Position `i` stands for the pair of positions `i - 1` and `i`.

| position | pair | same parity | count after it |
| --- | --- | --- | --- |
| 0 | none | no | 0 |
| 1 | 4, 3 | no | 0 |
| 2 | 3, 1 | yes | 1 |
| 3 | 1, 6 | no | 1 |

The cells are `0 0 0 1 1`. A query `[from, to]` reads `count[to + 1] - count[from + 1]`.

- `[0, 2]`: `count[3] - count[1] = 1 - 0 = 1`, so it is not special.
- `[2, 3]`: `count[4] - count[3] = 1 - 1 = 0`, so it is special.

The answers are false and true, as in the official example.

## Odd-length windows for problem 1588

The array is `1 4 2 5 3`. The windows of length 1 sum to 1, 4, 2, 5 and 3, so 15. The windows of length 3 sum to 7, 11 and 10, so 28. The window of length 5 sums to 15. The total is 15 + 28 + 15 = 58. The counting formula gives 3, 4, 5, 4 and 3 windows per position, and `3 + 16 + 10 + 20 + 9 = 58` as well.

## What to do with your own array

Pick five values with some negatives. Build the cells by hand, one add per row. Read two queries off them, one that starts at the front and one that starts in the middle. Then pick a property, write the flag per position, and answer a count query from the flag cells.
