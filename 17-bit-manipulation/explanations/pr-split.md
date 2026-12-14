[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Splitting the array on one bit

## The split

Take the lowest set bit of the combined value, which is one for three and four. Walk the array again and send each value to one of two running values: those with the bit clear to the first, those with it set to the second.

## The lesson, side by side

- Bit clear: one, three, one. XOR them and three is left.
- Bit set: two, two, four. XOR them and four is left.

Each side held a pair and one single, and each pair cancelled inside its own side, which is why each side ends with one value.

## Why the pairs cannot split

Both copies of a pair have the same bits, so they always land on the same side. That is the whole reason the split works: the only thing that separates is the bit where the two singles disagree.

## Where it goes wrong

- Splitting on a bit the two singles agree on, which puts both on the same side.
- Forgetting to XOR each side, and reporting the first value seen instead.
- Reading the array once and reusing the first pass's running value as a partition.

![Diagram: two sides, each cancelling to one](../diagrams/pr-split.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Bit one set: one three one] --> B[XOR them: three]
  B --> C[Bit one clear: two two four]
  C --> D[XOR them: four]
  D --> E[Pair three and four]
```

</details>
