[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Masking the bits that differ

## The idea

The XOR of the two ends marks every bit where they differ. Those bits, and every bit below the highest of them, change somewhere in the range, so the AND clears them. The mask of the low bits up to the highest difference is built by shifting a one in for each differing bit.

## The lesson

- Five is `101` and seven is `111`, so their XOR is `010`.
- The differing bits are one place, so the mask is `011`.
- Five and-ed with the complement of that mask is `100`, which is four.

## Why it agrees with the shifting route

Both routes find the same boundary: the highest bit where the two ends differ. Above it the numbers agree, and at it and below they do not. Shifting strips the low part; masking clears it.

## Where it goes wrong

- Masking the bits above the difference, which clears the shared prefix.
- Building the mask from the XOR without accounting for the bits below the highest difference.
- Using the mask on the right end instead of the left, when they differ in the low bits.

![Diagram: XOR, mask, clear](../diagrams/cp-mask.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Five and seven] --> B[XOR gives the differing bits]
  B --> C[Mask the low bits that differ]
  C --> D[Clear them from five]
  D --> E[Four remains]
```

</details>
