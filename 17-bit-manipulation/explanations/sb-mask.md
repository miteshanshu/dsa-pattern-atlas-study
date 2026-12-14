[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# What a submask is

## The definition

A submask of m is a number whose set bits are all set in m. It is not a smaller number: twelve and nine are submasks of thirteen, and eleven is not, even though eleven is between them.

## The count

The number of submasks is two to the popcount of m, because each set bit is either taken or not. Thirteen has three set bits and eight submasks; fifteen has four and sixteen; a single bit has two, itself and zero.

## Why the count is not two to the width

Two to the width counts every number the mask could be, not every subset of its bits. A sparse mask has far fewer submasks than its width suggests, which is why the walk is cheap for sparse masks.

## Where it goes wrong

- Reading the submask count as two to the width.
- Assuming a submask is smaller than the mask, when the mask itself is one of its submasks.
- Treating the empty submask as not a submask.

![Diagram: three bits, eight submasks](../diagrams/sb-mask.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Mask one one zero one] --> B[Three set bits]
  B --> C[Two to the three submasks]
  C --> D[Eight values from thirteen to zero]
```

</details>
