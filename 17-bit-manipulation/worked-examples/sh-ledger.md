[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked Example: Thirteen Through Four Moves

## The chain

Thirteen over five bits, then left one, left one, right two and right one.

```
step  move      result  bits
0     start       13    01101
1     left 1      26    11010
2     left 1      20    10100
3     right 2      5    00101
4     right 1      2    00010
```

Each move is written out bit by bit, and a scaling oracle runs beside it as a check.

## The moves, one at a time

- Thirteen is `01101`. A left shift moves every bit one place up, so the run becomes `11010`, twenty-six, and the width of five has room for all of it.
- A second left shift would make `110100`, which needs six bits, so the width keeps `10100`, twenty, and one bit leaves the top.
- A right shift by two moves the run down two places, which gives `00101`, five, and the two low bits leave the bottom.
- A right shift by one more gives `00010`, two, and the last low bit leaves.

## What the counters say

- Four steps, two of them left and two right.
- Two bits lost in total, one at the top on the second left shift and one at the bottom on the first right shift.

The walk counts losses rather than moves because a move that loses nothing and a move that loses a bit are the same instruction and different outcomes.

## The oracle beside it

The scaling form multiplies by two, multiplies by two again and masks, then divides by four and by two. It gives the same five results, and the tests run that comparison on five hundred random chains.

## The two problems, traced

The first problem asks for the fewest single-bit flips between two numbers.

- Ten is `1010` and seven is `0111`, so three positions differ and the answer is three.
- Three is `011` and four is `100`, so again three positions differ and the answer is three.

The second problem asks whether a number's bits alternate.

- Five is `101`, so its neighbours always differ and the answer is true.
- Seven is `111`, so the first pair repeats and the answer is false.
- Eleven is `1011`, so the last pair repeats and the answer is false.

![Diagram: thirteen, four moves, two bits lost](../diagrams/sh-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen in five bits"]
 A --> B["Left left right right"]
 B --> C["Twenty six, twenty, five, two"]
```

</details>
