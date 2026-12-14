[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for positions

## Two problems, one position each

Both problems number the nodes by where they sit, and they differ in what they do with the numbers.

- [662, Maximum Width of Binary Tree](../solutions/maximum-width-of-binary-tree-662.md) asks for the widest level, measured between its end positions.
- [958, Check Completeness of a Binary Tree](../solutions/check-completeness-of-a-binary-tree-958.md) asks whether every level is full except the last, which is filled from the left.

## How to work them

For 662, give every node the position its parent implies, rebase each level at zero so the numbers stay small, and take the width of a level as its last position minus its first plus one. The answer is the largest of those widths.

For 958, walk the tree by level and put every child in the queue, missing ones included. Once a missing child has been seen, any later real node means the tree is not complete.

## Order

Do 958 first, because its state is one flag and the rule is easy to see. Then do 662, where the positions have to be rebased to keep them inside a machine word.

## What to watch

- 662 must rebase each level, or the positions double every level and overflow.
- 662 must count the gap between the ends, not the number of nodes on the level.
- 958 must add missing children to the queue, not skip them.
- 958 must return false at the first real node after a gap.

![Diagram: the two problems](../diagrams/vrt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[662 measures each level] --> B[958 looks for a gap]
  B --> C[Both carry a position per node]
  C --> D[Both are checked against the array form]
```

</details>
