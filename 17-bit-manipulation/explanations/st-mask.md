[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a Mask of One Bit Is for Writing

## The mask is the same mask

A write uses the mask a read uses: one shifted left by the position, so bit zero is one, bit three is eight, and bit thirty is a number just over a billion. The mask is built from the position alone, which is why the same mask can be used to ask about a bit and to turn it on.

## Why or is the writing operation

- The or answers one where either side has one, so a one in the mask is enough to make that position one in the result.
- A zero in the mask leaves the value's own bit alone, because zero or either bit is that bit.
- That is exactly a write: the asked position becomes one and every other position keeps what it had.
- An and cannot write, because a zero anywhere in the mask clears that position, which is the next row's job with a complement.

## What a width of ones is

A mask of five ones is thirty-one, and it is built here by shifting and or-ing one bit at a time rather than by subtracting one from a power of two. The two forms agree, and the or form says what the mask is made of.

The single-bit mask writes one position, and the width of ones writes all of them at once, which is why a value or-ed with its width's mask is all ones.

## What the numbers say

- Bit zero is one, bit one is two, bit two is four, bit three is eight, bit four is sixteen.
- Thirteen or the mask of bit one is fifteen, and thirteen or the mask of bit four is twenty-nine.
- Thirteen or the mask of bit three is thirteen, because that bit was already one.

## Where it goes wrong

- Building the mask from the value instead of the position, so the write changes with the value.
- Counting positions from one, which writes the bit above the one that was meant.
- Using an and to write, which clears every position the mask does not cover.
- Treating a write that changed nothing as a failure, when it means the bit was already set.

![Diagram: a position, a mask, an or, a bit on](../diagrams/st-mask.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A position"]
 A --> B["A mask with one bit"]
 B --> C["Or with the value"]
 C --> D["That bit becomes one"]
```

</details>
