[Trees](../README.md) | [Repository root](../../README.md)

# The leaves in order

## Why a separate walk

The leaves of a tree are scattered at different depths, so they cannot be read by following one chain. They need a walk over the whole tree, and the only thing that matters is the order: left side before right side, so the leaves come out in the order the outline needs.

The rule is simple: a node is added when it has no children, and every other node is only passed through.

## Why the order holds

A walk that visits the left subtree before the right one meets every leaf of the left side before any leaf of the right side, and the same holds at every level. The leaves therefore come out left to right, which is what the boundary needs between the two edges.

## What the counters say

On the lesson tree the leaf walk adds three values, four, five and six, and the tree has three leaves in all, so nothing is missed or repeated.

## Where it goes wrong

- Adding a node with one child, which is not a leaf.
- Walking the right subtree first, which reverses the leaves.
- Running the leaf walk from the root and forgetting that the root is a leaf in a one-node tree.
- Adding leaves during the edge walks as well, so corner leaves appear twice.

![Diagram: the leaves](../diagrams/bnd-leaves.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the whole tree] --> B[Add a node only when it has no children]
  B --> C[Left side first]
  C --> D[So the leaves run in order]
```

</details>
