[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# AND, OR, XOR, NOT

## The row and what it asks

This is the chapter's first row, and it starts with the four operations every later row is built from. A number is read as a row of bits, and each operation answers one bit per position from the bits of its operands: AND keeps a position only where both are one, OR keeps it where either is, XOR keeps it where exactly one is, and NOT turns each bit into the other one.

The row's whole difficulty is that NOT has no width of its own. A machine's not of a value turns every bit of the machine's word, which is not what a reader means by the complement of a four-bit number. So the row pairs NOT with a width: the complement is taken inside a mask of that many ones.

## The guide this row maps

The technique already has a guide, [Bitwise Operations](../../patterns/bit-flags.md), so this row reuses it and adds no new page.

## The two forms and their rules

- The operator form: apply the machine's `&`, `|`, `^` and `~` to the whole value, with NOT masked to a width.
- The per-bit form: read each position of both operands and decide that position's answer from the four-row table.
- Both answer the same bits, and the per-bit form is what proves the operator form rather than assuming it.

## The lesson

The value twelve over four bits, then a chain of four operations.

```
step  operation  operand  result  bits
0     start        -       12     1100
1     and         10        8     1000
2     or           3       11     1011
3     xor          5       14     1110
4     not         width 4    1     0001
```

- Twelve is `1100`; AND with ten (`1010`) keeps only the third bit, which is `1000`, eight.
- OR with three (`0011`) fills the two low bits, which is `1011`, eleven.
- XOR with five (`0101`) flips the first and third bits, which is `1110`, fourteen.
- NOT inside four bits turns `1110` into `0001`, which is one.
- The walk reads four steps, sixteen bits and one flip, and a per-bit oracle gives the same five results.

The last step is the row's point: the complement of fourteen inside four bits is one, and the complement of fourteen in a machine word would be a large negative number.

## The table, and what it shows

```
a b  and or xor
0 0   0  0  0
0 1   0  1  1
1 0   0  1  1
1 1   1  1  0
```

- AND has a one in exactly one row, and OR in three.
- XOR has a one wherever the two bits differ, which is why it is the operation behind every "count the differences" problem.
- NOT is the fourth operation and needs only one bit, so the table above covers the other three.

## What the answer has to keep true

- A value written over a width must fit that width, or the width is a lie.
- A complement is always taken inside a mask, never with a bare `~`.
- A chain agrees with a per-bit oracle on five hundred random chains.
- A step that changes nothing is not counted as a step, which is why the counters read four and not the length of the chain.

## Where this goes next

The next row moves a value left and right, where the bits that leave the width are lost and the ones that arrive are zeros.

![Diagram: four bits, four operations, one answer](../diagrams/01-and-or-xor-not.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four bits side by side"]
 A --> B["Each operation reads them"]
 B --> C["One answer comes out"]
```

</details>
