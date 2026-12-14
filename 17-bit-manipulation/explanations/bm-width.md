[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# The Width a Complement Needs

## What the width is

A width is a number of bits a value is read over, and the mask of that width is that many ones in the low bits. A mask of four is fifteen, a mask of one is one, and a mask of thirty is the largest width this chapter uses.

## Why NOT needs it

- A machine's not turns every bit of the word, including the bits above the value's own.
- A reader's complement turns only the bits the value occupies, which is the value's own width.
- The two agree only when the width is the whole word, which is why the row never uses a bare not.
- So the complement is `~value & mask(width)`, and the mask is what keeps the answer inside the width.

## Why the width is also a check

- A value that does not fit its width is a value whose width is wrong, so the row refuses it rather than writing it short.
- Writing a value over a width is how a reader sees the leading zeros, and a value that needs more bits than the width has none.
- That check is what makes the text of twelve over four bits `1100` rather than `1100` with a silent fifth bit.

## What the numbers say

On the lesson the complement of fourteen inside four bits is one, and the complement of fifteen inside four bits is zero. A mask of zero or of thirty-one is refused, because a width is at least one bit and the chapter stops below the sign bit.

## Where it goes wrong

- Using a bare not, which answers a negative number for every positive input.
- Taking the mask of the value instead of the mask of the width, which is the value itself and changes nothing.
- Reading a width of zero as "no bits", which the row refuses rather than answering zero.
- Forgetting that the mask is what makes the complement's answer fit the width, so a wider value slips through.

![Diagram: a width is a mask, the complement stays inside](../diagrams/bm-width.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A width is a mask"]
 A --> B["The complement stays inside"]
 B --> C["Not is mask and not"]
```

</details>
