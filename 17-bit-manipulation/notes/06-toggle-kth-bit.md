[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Toggle Kth Bit

## The row and what it asks

The rows before this one set a bit and cleared a bit, each with its own operation. This row flips one: given a value, a width and a position, turn the bit at that position into its opposite and leave every other bit alone. The operation is XOR, which answers one where the two sides differ, so a mask of one bit flips exactly that bit.

The row's difficulty is that a toggle has two directions. A set bit becomes clear and a clear bit becomes set, so the counters have to say which way each flip went, and the only way to know is to look at the value before the flip. That is also why a toggle is the one single-bit write that undoes itself: flipping twice returns the value it started from.

## The guide this row reuses

The technique already has a guide, [XOR Cancellation](../../patterns/xor-cancellation.md), written for the cancellation that makes a single value fall out of a list of pairs. This row reuses it rather than writing a second one, because a toggle is the same operation seen at one position.

## The mask and the xor

- The mask is built from the position: one shifted left by the position gives a mask with a single one.
- The XOR answers one where the two sides differ, so a one in the mask flips that position and a zero leaves the value's bit alone.
- A flip of a set bit clears it, and a flip of a clear bit sets it, so one operation does both of the earlier rows' work.
- Flipping the same position twice returns the value it started from, which makes a toggle its own inverse.

## The lesson

Thirteen over five bits, then three flips.

```
step  toggle     value  bits   what happened
0     start         13  01101  nothing yet
1     toggle bit 1  15  01111  clear to set
2     toggle bit 4  31  11111  clear to set
3     toggle bit 3  23  10111  set to clear
```

- Thirteen is `01101`, so bit one is clear and the first flip sets it, giving `01111`, fifteen.
- Bit four is clear too, so the second flip sets it and the value becomes `11111`, thirty-one.
- Bit three was set, so the third flip clears it and the value becomes `10111`, twenty-three.
- The pass reads three steps, one bit set to clear and two bits clear to set, and an adding and subtracting oracle gives the same four values.
- Flipping every position of an all-ones value of width five answers thirty, twenty-eight, twenty-four, sixteen and zero.

## Three more flips, and what they show

- Flipping bit two of thirteen answers nine, and flipping it again answers thirteen.
- Flipping bit zero of thirteen answers twelve, because that bit was one.
- Flipping every position of zero answers one, three, seven, fifteen and thirty-one.

The first shows that a toggle is its own inverse, and the third shows that a pass of toggles builds a value one bit at a time.

## What the answer has to keep true

- A toggle is one XOR with a mask, and it costs the same whatever the position.
- Every bit except the asked one is untouched, which is what makes a toggle safe to compose.
- The value and its width travel together, and a value that does not fit is refused.
- The pass agrees with an adding and subtracting oracle on five hundred random values.
- The steps are the flips made, and the counters say which way each one went.

## Where this goes next

The next row counts the ones in a value, which is the first row of the chapter that reads every position rather than one.

![Diagram: thirteen, toggle bit three, twenty-three](../diagrams/06-toggle-kth-bit.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Toggle bit three"]
 B --> C["Twenty-three"]
 C --> D["Bit three is now zero"]
```

</details>
