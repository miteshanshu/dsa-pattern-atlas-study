[Trees](../README.md) | [Repository root](../../README.md)

# The array form

## One slot per position

The array form numbers the positions of a tree and stores one value per position. The root sits in slot zero, the left child of slot `i` sits at `2i + 1`, the right child at `2i + 2`, and the parent of slot `i` is `(i - 1) / 2`. No reference is stored, because the arithmetic is the reference.

On the lesson's tree the seven values fill seven slots in order: four, two, seven, one, three, six and nine. The root is slot zero, its children are slots one and two, the children of slot one are slots three and four, and the children of slot two are slots five and six. Asking for the parent of slot six gives two, which is the slot holding seven.

## Gaps keep their place

A tree that is not complete leaves gaps, and a gap is not skipped: it keeps the slot its position implies. The sparse lesson tree writes one, two, a gap, three, which is four slots for three values. The three sits at slot three, so its parent is slot one, and the value two has no right child because slot two is the gap. Dropping the gap would move three to slot two and make it the right child of the root, which is a different tree.

That is the cost of the form: a chain of `n` nodes needs `2^n` slots, because each step down doubles the positions. It is the reason the array form is chosen for complete trees, where every position up to the last is used, and for heaps, which keep themselves complete on purpose.

## Building one

Two conversions cover every use. From slots to references, read the array from the last slot backwards and give each node its children by index, so a child is built before the parent that points at it. From references to slots, walk breadth first and record each node at the index its position implies, then trim the array to the widest index reached. Both are one walk, and both keep the gaps where they were.

## Where it goes wrong

- Skipping a gap, which shifts every value after it and changes the tree.
- Using `2i` and `2i + 1` as the children, which is the rule for a one-based array and moves every node.
- Trimming the array at the number of values instead of the widest index, which drops the last gaps and shortens a subtree.
- Assuming a slot exists because its index is small, when the array ends earlier.
- Using the array form for a deep chain, where the slot count explodes.

![Diagram: children at twice the slot](../diagrams/rp-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The root sits in slot zero] --> B[Its left child sits in slot one]
  B --> C[Its right child sits in slot two]
  C --> D[A node's children are twice its slot]
  D --> E[A gap keeps the slot of a missing child]
```

</details>
