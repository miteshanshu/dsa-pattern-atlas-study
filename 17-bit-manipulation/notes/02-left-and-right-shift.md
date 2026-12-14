[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Left and Right Shift

## The row and what it asks

The first row read bits in place. This row moves them: a shift takes every bit of a value and moves it by a fixed number of positions, a left shift bringing zeros in on the right and a right shift bringing zeros in on the left. The move is one instruction whatever the distance, which is why a power of two is written as a shift rather than as a loop.

The row's difficulty is the width. A left shift can push a high bit past the width and a right shift drops a low bit, and neither loss is visible in the result alone. So the row carries the width with the value and reports what each shift lost, which is the difference between a move and a truncation.

## The guide this row creates

The technique had no guide, so this row creates [Binary Shifting](../../patterns/binary-shifting.md) for the width, the two directions and the loss each one can cause.

## The two forms and their rules

- The shift form: move the bits, mask to the width, and count what left the width.
- The scaling form: multiply or divide by a power of two and mask, which answers the same value and says nothing about the loss.
- Both agree on the value, and only the shift form can say what was dropped.

## The lesson

Thirteen over five bits, then two moves left and two right.

```
step  move      result  bits
0     start       13    01101
1     left 1      26    11010
2     left 1      20    10100
3     right 2      5    00101
4     right 1      2    00010
```

- Thirteen is `01101`; a left shift gives `11010`, twenty-six, and nothing leaves the width.
- A second left shift would give `110100`, which is thirty-four, so the width keeps `10100`, twenty, and one bit is lost.
- A right shift by two gives `00101`, five, and one low bit is lost.
- A right shift by one gives `00010`, two, and another low bit is lost.
- The walk reads four steps, two each way and two bits lost, and a scaling oracle gives the same five results.

## Three more shifts, and what they show

- A shift by the whole width empties the value, because every bit leaves the width.
- A shift by nothing keeps the value, which is the one case the walk refuses to call a move.
- Sixteen needs five bits, so a width of four refuses it rather than silently dropping its top bit.

The first shows that a shift's distance is bounded by the width, and the third shows why the width is checked before anything moves.

## What the answer has to keep true

- A value and its width travel together, and a value that does not fit is refused.
- A left shift's loss is the bits pushed past the width, and a right shift's loss is the bits dropped from the low end.
- A chain agrees with a scaling oracle on five hundred random chains.
- The steps are the moves made, and the bits lost are reported beside them.

## Where this goes next

The next row uses one shift and one mask to look at a single bit, which is the first of the chapter's four single-bit rows.

![Diagram: thirteen, two moves each way](../diagrams/02-left-and-right-shift.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Two moves each way"]
 B --> C["Two bits are lost"]
```

</details>
