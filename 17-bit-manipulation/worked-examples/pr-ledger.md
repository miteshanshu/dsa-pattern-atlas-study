[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: one, two, three, two, one, four

## The array

Six values: one and two appear twice each, and three and four appear once each.

## The fold

- XOR everything: one, two and three and two and one cancel in pairs, leaving three XOR four, which is seven.
- Lowest set bit of seven: one.
- Bit clear: one, three, one, which folds to three.
- Bit set: two, two, four, which folds to four.

Two passes, six steps each, and the pair three and four.

## What the counters say

The split reports six steps, the bit one, and the pair three and four. Counting the same array reports the same pair and derives the same bit from it, so the two routes agree on every field.

## The same split on other arrays

- Nine, two, nine, two, seven, three: the fold is four, its lowest bit is four, and the split gives three and seven.
- A negative single splits the same way, because the partition is on a bit, not on the sign.
- An array with no two singles is refused, because the fold is zero and there is no bit to split on.

![Diagram: six values, bit one, pair three and four](../diagrams/pr-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Six values] --> B[Two pairs]
  B --> C[Steps six]
  C --> D[Bit one]
  D --> E[Pair three and four]
```

</details>
