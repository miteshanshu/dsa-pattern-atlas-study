[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Check Kth Bit

## The row and what it asks

The row before this one moved bits. This row asks about one bit and leaves the value alone: given a value, a width and a position, is the bit at that position set? The answer is one question with one answer, and the whole technique is a mask that carries a single one in the place being asked about.

The row's difficulty is that a mask and a value are both just numbers. The and of the two keeps only the bit they share, so the answer arrives as zero or as the mask itself, and reading it as a yes or a no is a decision the reader has to make explicitly rather than by comparing against one.

## The guide this row creates

The technique had no guide, so this row creates [Bitmask and And](../../patterns/bitmask-and.md) for the mask, the and, and the two answers it can give.

## The mask and the and

- The mask is built from the position, not from the value: one shifted left by the position gives a mask with a single one.
- The and keeps only the bits both numbers have, so a mask of one bit leaves that bit or nothing.
- The answer is the mask itself when the bit is set and zero when it is clear, which is why the test is against zero.
- The value is never changed, so the same value answers every position asked about it.

## The lesson

Thirteen over five bits, asked from bit zero up.

```
bit  mask  and  answer
0      1    1   set
1      2    0   clear
2      4    4   set
3      8    8   set
4     16    0   clear
```

- Thirteen is `01101`, so bits zero, two and three are set and bits one and four are clear.
- The mask column is one shifted to the position, and the and column is the value and the mask.
- Every and answers either zero or the mask, never anything in between.
- The pass reads five checks, three set, two clear and three as the highest position that answered set.
- A written-out bit string answers the same five questions, and the two agree on five hundred random values.

## Three more questions, and what they show

- Zero over three bits answers clear everywhere, because there is no bit to keep.
- Seven over three bits answers set everywhere, because every bit is one.
- Asking about bit three twice answers set twice and counts two checks, because a question is a question however often it is asked.

The first two show that the mask does all the work and the value only decides, and the third shows that the counters count questions rather than positions.

## What the answer has to keep true

- A position outside the width is refused, because a width of five has no bit five.
- A value that does not fit the width is refused before anything is asked.
- A mask of one bit is one shifted to the position, and a width of ones is that many ones.
- The pass agrees with a written-out bit string on five hundred random values.
- The value is unchanged by the question, which is what makes this row a read rather than a write.

## Where this goes next

The next row writes one bit instead of reading it, and it uses the same mask with a different operation.

![Diagram: thirteen, ask bit three, eight](../diagrams/03-check-kth-bit.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Thirteen over five bits"]
 A --> B["Ask bit three"]
 B --> C["And with eight"]
 C --> D["Eight, so set"]
```

</details>
