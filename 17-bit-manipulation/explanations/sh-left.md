[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Left Shift Does

## What moves

Every bit moves one place to the left, and a zero arrives in the lowest place. A value's third bit becomes its fourth, its second becomes its third, and so on, which is why a left shift by one doubles the value.

## Why the high bits matter

- A value over a width has no room above its highest place, so a bit pushed past the width leaves.
- That is not an error, it is the width being honest: the value after the shift does not fit the width any more.
- Masking after the shift is what keeps the result inside the width, and counting what the mask removed is what reports the loss.
- A shift by the whole width loses every bit, which is why a distance is bounded by the width.

## What the counters show

- One step per move made.
- One left per left shift, however far it moved.
- The bits lost are the ones the mask removed, counted by their own ones rather than by their positions.

## What the numbers say

On the lesson thirteen is `01101`. A left shift by one gives `11010`, twenty-six, and nothing is lost. A second left shift would give `110100`, so the width of five keeps `10100`, twenty, and one bit is lost.

The walk therefore reads two lefts and one lost bit from the left side, and the same two moves read the same loss from the oracle.

## Where it goes wrong

- Shifting left without masking, so the value grows past its width.
- Counting the shift as a multiplication and forgetting that the width is what makes it a truncation.
- Treating a shift by the width as a shift by nothing.
- Reporting the result without the loss, so a truncation looks like a move.
- Assuming a left shift keeps the sign, which it does not for a value read as unsigned bits.

![Diagram: shift left, a zero arrives, a high bit may leave](../diagrams/sh-left.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Shift left by one"]
 A --> B["A zero arrives at the right"]
 B --> C["A high bit may leave"]
```

</details>
