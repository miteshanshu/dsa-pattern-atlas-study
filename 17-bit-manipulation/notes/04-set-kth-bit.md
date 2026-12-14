[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Set Kth Bit

## The row and what it asks

The row before this one read a bit. This row writes one: given a value, a width and a position, make the bit at that position one and leave every other bit alone. The mask is the same mask, built from the position, and the operation is or instead of and.

The row's difficulty is that writing is not reading. A read answers zero or the mask and changes nothing; a write changes the value, so the same write made twice has to be harmless, and the counters have to say which writes changed something and which found the bit already set.

## The guide this row creates

The technique had no guide, so this row creates [Bitmask or Or](../../patterns/bitmask-or.md) for the mask, the or, and the two things a write can do.

## The mask and the or

- The mask is built from the position: one shifted left by the position gives a mask with a single one.
- The or turns a bit on where either side has one, so a mask of one bit turns that bit on and changes nothing else.
- A write to a bit that is already one leaves the value exactly as it was, which is why a write is safe to repeat.
- The width still bounds the position, so a position outside the width is refused rather than written.

## The lesson

Thirteen over five bits, then three writes.

```
step  write    value  bits   what happened
0     start       13  01101  nothing yet
1     set bit 1   15  01111  changed
2     set bit 4   31  11111  changed
3     set bit 3   31  11111  unchanged
```

- Thirteen is `01101`, so bit one is clear and the write turns it on, giving `01111`, fifteen.
- Bit four is clear too, so the second write turns it on and the value becomes `11111`, thirty-one.
- Bit three was already one, so the third write leaves the value at thirty-one and the counters call it unchanged.
- The pass reads three steps, two changes and one bit that was already set, and an adding oracle gives the same four values.
- Setting every position of a width of five from zero answers one, three, seven, fifteen and thirty-one.

## Three more writes, and what they show

- Writing bit zero into an even value changes it, and writing it again does not.
- Writing a bit that is already one is the only case where the value stands still, and it is a success rather than a mistake.
- A position equal to the width is refused, because a width of five has no bit five.

The first two show why the counters separate changes from writes, and the third shows that the width is checked before anything is written.

## What the answer has to keep true

- A write is one mask and one or, and it costs the same whatever the position.
- Every bit except the asked one is untouched, which is what makes the write safe to compose.
- The value and its width travel together, and a value that does not fit is refused.
- The pass agrees with an adding oracle on five hundred random values.
- The steps are the writes made, and the changes are the writes that altered the value.

## Where this goes next

The next row writes the other way, turning one bit off with a mask and a complement.

![Diagram: thirteen, set bit one, fifteen](../diagrams/04-set-kth-bit.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Set bit one"]
 B --> C["Fifteen"]
 C --> D["Bit one is now one"]
```

</details>
