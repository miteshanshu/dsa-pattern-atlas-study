[Trees](../README.md) | [Repository root](../../README.md)

# The left edge that stops at a leaf

## How the edge is read

The left edge is the chain of nodes you meet walking down the left side of the tree. It starts at the root's left child, adds each node it passes, and stops when it reaches a leaf, because a leaf belongs to the leaf part of the boundary.

At each step it prefers the left child and takes the right child only when there is no left one. A tree may be missing its left child anywhere, and the outline then follows the only side that exists.

## Why it stops at a leaf

A corner node is both on an edge and a leaf. If the edge walk added it, the leaf walk would add it again, and the boundary would show it twice. Skipping leaves in the edge walk is what keeps each node to one appearance.

## What the counters say

On the lesson tree the left edge holds one node, two, because the next node below it is a leaf. The right edge holds one node, three, for the same reason.

## Where it goes wrong

- Continuing past a leaf and adding its children, which there are none of, so the walk ends anyway but the leaf is recorded twice.
- Taking the right child when a left child exists, which walks into the inside of the tree.
- Starting at the root, which prints the root twice.
- Adding the right edge top-down, which reverses the order the outline needs.

![Diagram: the left edge](../diagrams/bnd-left.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Start below the root] --> B[Add each node that is not a leaf]
  B --> C[Prefer the left child]
  C --> D[Stop at a leaf]
```

</details>
