[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What the And Answers

## The and keeps what both numbers have

The and of a value and a mask is one only where both are one. A mask with a single one therefore leaves exactly one bit of the value, and every other position answers zero. The result is either zero, when the value's bit was zero, or the mask itself, when it was one.

## Why the answer is not simply one

- The and answers a number, not a yes or a no, and the number it answers is the mask.
- Comparing that number with one would be right only for bit zero, which is the one position where the mask is one.
- The test is against zero, because zero is the only answer a clear bit can give.
- That is also why the result is read as set or clear rather than as a value.

## What a shifted read does differently

Reading the bit by shifting the value right and looking at its low bit answers the same question. The difference is what it costs and what it says: a shift moves every bit, so the value has to be rebuilt or a copy made, and the reader has to remember how far it was shifted. The mask form changes nothing and keeps the position in the mask, which is why this row teaches the mask.

A third form divides by a power of two and reads the remainder, which is the same shift written as arithmetic and loses the position in the same way.

## What the numbers say

- Thirteen and the mask of bit three is eight, which is the mask itself, so the bit is set.
- Thirteen and the mask of bit four is zero, so the bit is clear.
- Thirteen and the mask of bit one is zero, and thirteen and the mask of bit two is four.

## Where it goes wrong

- Testing the answer against one, which is right for bit zero and wrong for every other position.
- Shifting the value and then testing the original, so the answer belongs to a bit nobody asked about.
- Reading a negative value's high bits as if the width were thirty-two, when the row's width is the one that was given.
- Answering a value instead of a yes or a no, so a caller has to work out what the number meant.

![Diagram: the and leaves zero or the mask](../diagrams/kb-read.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value and one mask"]
 A --> B["And keeps only that bit"]
 B --> C["Zero or the mask"]
 C --> D["Clear or set"]
```

</details>
