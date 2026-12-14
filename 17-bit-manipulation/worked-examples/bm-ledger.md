[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked Example: Twelve Through Four Operations

## The chain

The value twelve over four bits, then AND with ten, OR with three, XOR with five and NOT inside four bits.

```
step  operation  operand  result  bits
0     start        -       12     1100
1     and         10        8     1000
2     or           3       11     1011
3     xor          5       14     1110
4     not         width 4    1     0001
```

Each step is written out bit by bit, and a per-bit walk runs beside the operators as a check.

## The steps, position by position

- Twelve is `1100` and ten is `1010`. AND keeps a position only where both are one, so only the third bit survives, and the answer is `1000`, eight.
- Eight is `1000` and three is `0011`. OR keeps a position where either is one, so the two low bits are filled, and the answer is `1011`, eleven.
- Eleven is `1011` and five is `0101`. XOR keeps a position where the bits differ, so the first and third bits flip and the second stays, and the answer is `1110`, fourteen.
- Fourteen is `1110` and the width is four. NOT turns each bit, and the mask of four keeps the answer inside the width, so the answer is `0001`, one.

## What the counters say

- Four steps, because every step changed the value.
- Sixteen bits read, because each step reads the whole width of four.
- One flip, because only the NOT step changes the meaning of a position rather than combining two.

A step that leaves the value alone is not counted, which is why the counters measure the changes rather than the length of the chain.

## The oracle beside it

The per-bit walk reads each position of both operands and applies the table, and it gives the same five results. The tests run that comparison on five hundred random chains, with the width carried as the operand of every NOT.

## The two problems, traced

The first problem counts the positions where two numbers differ.

- On one and four the differing positions are the first and third, so the answer is two.
- On three and one only the second position differs, so the answer is one.

The second problem flips the bits of a number's own binary form and ignores the leading zeros.

- Five is `101`, so its complement is `010`, which is two.
- One is `1`, so its complement is `0`, which is zero.

![Diagram: twelve, four operations, one](../diagrams/bm-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Twelve over four bits"]
 A --> B["And, or, xor, not"]
 B --> C["One comes out"]
```

</details>
