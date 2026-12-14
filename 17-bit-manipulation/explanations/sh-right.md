[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Right Shift Does

## What moves

Every bit moves one place to the right, and a zero arrives in the highest place. A value's fourth bit becomes its third, its third becomes its second, which is why a right shift by one halves the value and drops the remainder.

## Why the low bits matter

- The bits that leave the low end are gone, and they are the remainder of the division the shift performs.
- That is the operation every count of ones uses: shift right by one and read the low bit, or shift until nothing is left.
- A right shift never widens a value, so it needs no mask, but it still loses bits and the loss is worth counting.
- A right shift by the whole width empties the value, for the same reason a left shift by the whole width does.

## What the counters show

- One step per move made.
- One right per right shift, however far it moved.
- The bits lost are the ones that left the low end, which is the same count the division's remainder would suggest.

## What the numbers say

On the lesson twenty is `10100`. A right shift by two gives `00101`, five, and one low bit is lost. A right shift by one more gives `00010`, two, and another low bit is lost.

The two moves therefore read two rights and two lost bits, and the scaling oracle agrees because dividing by four and then by two gives the same two values.

## Where it goes wrong

- Expecting the dropped low bits back, which is a division's remainder and not the shift's business.
- Reading a right shift as a rotation, which keeps every bit and moves the lowest to the highest.
- Using an arithmetic shift on a value that is meant to be unsigned, which brings ones in on the left.
- Counting the bits lost only on the left, so a right shift looks free.
- Shifting a value by more than its width and expecting a defined answer.

![Diagram: shift right, a zero arrives, a low bit is dropped](../diagrams/sh-right.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Shift right by one"]
 A --> B["A zero arrives at the left"]
 B --> C["A low bit is dropped"]
```

</details>
