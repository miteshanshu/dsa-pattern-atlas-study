# Product Except Self Ledger

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The array

The array is `3 2 5 4`, with 4 values. The results below were printed by a run of `ProductExceptSelfDemo`, and `ProductExceptSelfTest` pins the cells and the answer and compares the answers with the oracle. The prefix cell `pre[i]` is the product before position `i`, and the suffix cell `suf[i + 1]` is the product after it.

![Diagram: Product Except Self Ledger](../diagrams/product-self-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Cells pre: 1 3 6 30 120"] --> B
 B["Cells suf: 120 40 20 4 1"] --> C
 C["Position 2: pre 6 times suf 4"] --> D
 D["Answer: 40 60 24 30"]
```

</details>

[Editable diagram](../diagrams/product-self-ledger.mmd).

## Position by position

| i | value | before | after | answer |
| --- | --- | --- | --- | --- |
| 0 | 3 | 1 | 40 | 40 |
| 1 | 2 | 3 | 20 | 60 |
| 2 | 5 | 6 | 4 | 24 |
| 3 | 4 | 30 | 1 | 30 |

The first position has the empty product 1 before it, and the last has the empty product 1 after it.

## The two passes on the same array

The left pass stores `1 3 6 30` in the answer. The right pass starts with the running product 1.

- Position 3: answer `30 * 1 = 30`, then the running product becomes 4.
- Position 2: answer `6 * 4 = 24`, then it becomes 20.
- Position 1: answer `3 * 20 = 60`, then it becomes 40.
- Position 0: answer `1 * 40 = 40`.

## One zero: 2 0 3 4

The cells are `1 2 0 0 0` for the prefix and `0 0 12 4 1` for the suffix. The answer is `0 24 0 0`. Only position 1, which holds the zero, gets a non-zero answer, `2 * 12 = 24`. The division form agrees by using the product of the non-zero values, 24, at that position and 0 elsewhere. With two zeros, `2 0 3 0`, every answer is 0.

## Problem 1822 on -1 2 -3 4 3

The two negative values give a positive sign, and no value is zero, so the sign is 1. The official examples are `-1 -2 -3 -4 3 2 1`, with four negatives, sign 1, then `1 5 0 2 -3`, which has a zero, sign 0, and `-1 1 -1 1 -1`, with three negatives, sign -1.

## Problem 1352 on the stream 3 0 2 5 4

The list of prefix products starts as `1`. After the five values it is, step by step, `1 3`, then back to `1` at the zero, then `1 2`, `1 2 10` and `1 2 10 40`.

| query | list size | calculation | result |
| --- | --- | --- | --- |
| last 2 | 4 | 40 / 2 | 20 |
| last 3 | 4 | 40 / 1 | 40 |
| last 4 | 4 | k is not below the size | 0 |

After adding 8 the list is `1 2 10 40 320`, and the last 2 values give `320 / 10 = 32`. These are the official numbers 20, 40, 0 and 32.

## Problem 2012 on 1 3 2 5 4 6 7

The largest value before, the smallest value after, and the beauty of each inner position:

| i | value | largest before | smallest after | beauty |
| --- | --- | --- | --- | --- |
| 1 | 3 | 1 | 2 | 0 |
| 2 | 2 | 3 | 4 | 0 |
| 3 | 5 | 3 | 4 | 0 |
| 4 | 4 | 5 | 6 | 0 |
| 5 | 6 | 5 | 7 | 2 |

Position 5 is larger than everything before it and smaller than everything after it, so it gets 2. The others get 0, because their neighbours do not bracket them either. The sum is 2, which `ProductExceptSelfDemo` printed, matching its oracle.

## What to do with your own array

Pick four values with a zero or a negative one. Write the prefix cells, then the suffix cells. Multiply the right cells for each position and compare with a direct product of the other values. Then try two zeros, and write down which answers are non-zero.
