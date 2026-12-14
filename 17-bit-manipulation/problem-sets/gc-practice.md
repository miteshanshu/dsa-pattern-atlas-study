[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: write the sequence, and count the steps

One Medium and one Hard, both free, neither used earlier in this repository.

## 89. Gray Code

[Solution](../solutions/gray-code-89.md)

An n-bit sequence where every neighbour, including the last and the first, differs in one bit. It is this row's encode direction written out in order, and the problem accepts any valid sequence, so the tests check the property rather than one fixed list. The official examples answer zero, one, three, two for two bits and zero, one for one bit.

## 1611. Minimum One Bit Operations to Make Integers Zero

[Solution](../solutions/minimum-one-bit-operations-to-make-integers-zero-1611.md)

A value has to be turned into zero with moves that flip a bit only when the bits below it allow it. The minimum count turns out to be the decode direction applied to the value, which is the row's second route read as a number rather than a lookup. The official examples answer two for three and four for six.

## How to work them

- For 89, write the eight codes for three bits and say which bit each step flips.
- For 1611, take six and apply the allowed moves by hand until it reaches zero, counting them.
- Then read both solutions and say which direction of the formula each one uses.

![Diagram: the practice route](../diagrams/gc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[89 build the sequence]
  B --> C[1611 count the steps to zero]
  C --> D[Both use the same formula]
```

</details>
