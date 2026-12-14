# Suffix Sum Ledger

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The array

The array is `5 -2 7 1 -4 3 6`, with 7 values. The cells and the queries `[2, 4]` and the tail from position 3 were printed by a run of `SuffixSumDemo`, and the cells are pinned in `SuffixSumTest`. The cell `suf[i]` is the sum of the values from position `i` to the end.

![Diagram: Suffix Sum Ledger](../diagrams/suffix-sum-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["suf[7] = 0"] --> B
 B["Add 6: suf[6] = 6"] --> C
 C["Add 3: suf[5] = 9"] --> D
 D["Add -4: suf[4] = 5"]
```

</details>

[Editable diagram](../diagrams/suffix-sum-ledger.mmd).

## Cell by cell, from the right

| i | value added | suf[i] |
| --- | --- | --- |
| 7 | none | 0 |
| 6 | 6 | 6 |
| 5 | 3 | 9 |
| 4 | -4 | 5 |
| 3 | 1 | 6 |
| 2 | 7 | 13 |
| 1 | -2 | 11 |
| 0 | 5 | 16 |

The total is the first cell, 16. The prefix cells of the same array are `0 5 3 10 11 7 10 16`, and `16 - pre[i]` gives `16 11 13 6 5 9 6 0`, the same as the suffix cells.

## Range queries with inclusive ends

- `[2, 4]` covers `7 1 -4`. The rule gives `suf[2] - suf[5] = 13 - 9 = 4`. A direct loop gives 4.
- `[0, 6]` is the whole array. The rule gives `suf[0] - suf[7] = 16`.
- `[6, 6]` is the single value 6. The rule gives `suf[6] - suf[7] = 6`.
- The tail from position 3 is one cell, `suf[3] = 6`, which is `1 - 4 + 3 + 6`.

## Problem 1422 on 011101

Flag each character that is `1`. The flags are no, yes, yes, yes, no and yes. The suffix counts of ones are `4 4 3 2 1 1 0`. A cut before position `c` has score `zerosLeft + onesFrom[c]`.

| cut before | zeros on the left | ones on the right | score |
| --- | --- | --- | --- |
| 1 | 1 | 4 | 5 |
| 2 | 1 | 3 | 4 |
| 3 | 1 | 2 | 3 |
| 4 | 1 | 1 | 2 |
| 5 | 2 | 1 | 3 |

The best score is 5, as in the official example.

## Problem 2483 on YYNY

The busy hours are yes, yes, no and yes, so the suffix counts are `3 2 1 1 0`. The quiet hours before each closing hour are 0, 0, 0, 1 and 1.

| close at | quiet before | busy from | penalty |
| --- | --- | --- | --- |
| 0 | 0 | 3 | 3 |
| 1 | 0 | 2 | 2 |
| 2 | 0 | 1 | 1 |
| 3 | 1 | 1 | 2 |
| 4 | 1 | 0 | 1 |

The smallest penalty is 1, at hours 2 and 4. The earliest is 2, as in the official example.

## Problem 123 on 3 3 5 0 0 3 1 4

The best trade using only days from `i` on, built from the right, is `4 4 4 4 4 3 3 0` for days 0 to 7. The best trade using only days up to `i`, built from the left, is `0 0 2 2 2 3 3 4`. The sum for each day is `4 4 6 6 6 6 6 4`, and the largest is 6, as in the official example. Buying at 0 and selling at 3, then buying at 1 and selling at 4, earns 3 and 3.

## What to do with your own array

Pick five values with some negatives. Build the cells by hand from the right, one add per row. Read one tail and one range off them. Then pick a string of zeros and ones, write the suffix counts of ones, and score every cut.
