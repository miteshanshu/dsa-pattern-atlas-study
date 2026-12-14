[Trees](../README.md) | [Repository root](../../README.md)

# Why the children are crossed

## What mirroring means

Two subtrees are mirrors when one looks like the other reflected in a vertical line. Reflection swaps left and right at every level, so the left child of one subtree sits opposite the right child of the other, and the pairing has to be crossed all the way down, not only at the root.

## Why the crossing is enough

If the values match and both crossed pairs are mirrors, then the two subtrees are reflections: the outer children agree on one side and the inner children on the other, and the same argument holds below them. The proof is the recursion itself, with the empty pair as the base case.

## Why the root is not compared

A node is always equal to itself, so comparing the root with itself would prove nothing. The check starts with its two children, which is where a tree can first fail to be symmetric.

## Where it goes wrong

- Crossing only the first level, which passes trees that differ lower down.
- Treating a missing child on one side as a match with a present child on the other.
- Comparing values after the recursion, which can walk the whole tree to answer false.

![Diagram: left against right](../diagrams/sym-mirror.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two subtrees to compare] --> B[Values must match]
  B --> C[Left of one against right of the other]
  C --> D[Crossing at every level]
```

</details>
