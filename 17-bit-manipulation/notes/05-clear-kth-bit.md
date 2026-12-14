[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Clear Kth Bit

## The row and what it asks

The row before this one wrote a one into a position. This row writes a zero: given a value, a width and a position, make the bit at that position zero and leave every other bit alone. The mask is the same mask, and the operation is and with its complement inside the width.

The row's difficulty is the complement. A machine's not turns every bit of its word over, so the mask has to be complemented inside the width the value lives in, or the and would clear the bits above the width as well. That is why this row carries the width everywhere and builds its clear mask from both the position and the width.

## The guide this row creates

The technique had no guide, so this row creates [Bitmask and And With Complement](../../patterns/bitmask-and-with-complement.md) for the mask, the complement inside a width, and the and that clears.

## The clear mask and the and

- The mask is built from the position: one shifted left by the position gives a mask with a single one.
- Its complement inside the width is the width's mask of ones with that one bit taken out, which is every bit of the width except the named one.
- The and keeps a bit only where both sides have one, so the clear mask keeps every bit except the named one and clears that one.
- Clearing a bit that is already zero leaves the value exactly as it was, so a clear is safe to repeat.

## The lesson

Thirteen over five bits, then three clears.

```
step  clear      clear mask  value  what happened
0     start               -     13  nothing yet
1     clear bit 1        29     13  unchanged
2     clear bit 2        27      9  changed
3     clear bit 3        23      1  changed
```

- Thirteen is `01101`, so bit one is already zero and the first clear leaves the value at thirteen.
- Bit two is one, so the second clear takes it out and the value becomes `01001`, nine.
- Bit three is one too, so the third clear takes it out and the value becomes `00001`, one.
- The pass reads three steps, two changes and one bit that was already clear, and a subtracting oracle gives the same four values.
- Clearing every position of an all-ones value of width five answers thirty, twenty-eight, twenty-four, sixteen and zero.

## Three more clears, and what they show

- Clearing bit zero of thirteen answers twelve, because that bit was one.
- Clearing bit three of thirteen answers five, because that bit was one and every other bit stays.
- A clear mask of bit three inside five bits is twenty-three, which is thirty-one with eight taken out.

The first two show that a clear changes exactly one bit, and the third shows that the complement is taken inside the width rather than across the word.

## What the answer has to keep true

- A clear is one and with a mask, and it costs the same whatever the position.
- Every bit except the asked one is untouched, which is what makes a clear safe to compose.
- The value and its width travel together, and a value that does not fit is refused.
- The pass agrees with a subtracting oracle on five hundred random values.
- The steps are the clears made, and the changes are the clears that altered the value.

## Where this goes next

The next row flips one bit with XOR, which sets a clear bit and clears a set one.

![Diagram: thirteen, clear bit two, nine](../diagrams/05-clear-kth-bit.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Clear bit two"]
 B --> C["Nine"]
 C --> D["Bit two is now zero"]
```

</details>
