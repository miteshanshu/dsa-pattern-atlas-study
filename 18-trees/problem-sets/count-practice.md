[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for a complete tree

## Two problems, one level arithmetic

Both problems work on a complete tree whose nodes are numbered level by level, and they differ in what they read off that numbering.

- [919, Complete Binary Tree Inserter](https://leetcode.com/problems/complete-binary-tree-inserter/) keeps a complete tree and adds a node at the first free place, so the count of nodes says which parent takes it.
- [1104, Path In Zigzag Labelled Binary Tree](https://leetcode.com/problems/path-in-zigzag-labelled-binary-tree/) walks up from a label in a tree whose rows alternate direction, so the row number and the mirrored position give the parent.

## How to work them

For 919, keep a queue of nodes that still have a free child. Insert at the front of that queue, left before right, and push the new node behind it. The root comes back unchanged.

For 1104, find the row of the label, mirror the position when the row is even, halve it to get the parent's position, and unmirror that position in the row above. Repeat until the label is one.

## Order

Do 919 first, because it stays inside one tree and only needs the free place. Then do 1104, where the same level arithmetic has to be mirrored at every step.

## What to watch

- 919 must fill a left child before a right one, and it must not keep a parent in the queue once both children exist.
- 919 returns the parent's value, not the new node's.
- 1104 must mirror on even rows only, and the root's row is odd.
- 1104 returns the path from the root down, not from the label up.

![Diagram: two problems on one numbering](../diagrams/count-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[919 fills the first free place] --> B[Left before right]
  B --> C[1104 climbs by row]
  C --> D[Even rows are mirrored]
```

</details>
