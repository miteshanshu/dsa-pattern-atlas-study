[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: zero to five

## The values

Six values, and their counts in binary: zero is `0`, one is `1`, two is `10`, three is `11`, four is `100`, five is `101`.

## Filling the table

- Zero is the base cell, with no bits: count zero.
- One halves to zero and its low bit is one, so its count is one.
- Two halves to one and its low bit is zero, so its count is one.
- Three halves to one and its low bit is one, so its count is two.
- Four halves to two and its low bit is zero, so its count is one.
- Five halves to two and its low bit is one, so its count is two.

The table is `[0, 1, 1, 2, 1, 2]`, the last cell is two and the total is seven.

## The same table by clearing

- One clears to zero and adds one: one.
- Two clears to zero and adds one: one.
- Three clears to two, whose count is one, and adds one: two.
- Four clears to zero and adds one: one.
- Five clears to four, whose count is one, and adds one: two.

Every cell matches the halving route, and the oracle that shifts each value agrees on the total.

## The same walk on other limits

- A limit of zero is a single cell holding zero.
- A limit of one fills one cell and totals one.
- A limit of sixty-four fills sixty-four cells, and its total matches the sum of the oracle's table.

![Diagram: the table and its total](../diagrams/cb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Zero to five] --> B[Table: zero one one two one two]
  B --> C[Total seven]
  C --> D[Both routes agree]
```

</details>
