[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the minimum depth walk

## Two problems, one height walk

Both problems are answered by a walk that carries a height, and they differ in what they do with it.

- [111, Minimum Depth of Binary Tree](../solutions/minimum-depth-of-binary-tree-111.md) asks for the shortest path to a leaf.
- [110, Balanced Binary Tree](../solutions/balanced-binary-tree-110.md) asks whether every node's two subtrees differ in height by at most one.

## How to work them

For 111, the queue reads level by level and returns as soon as it meets a node with no children. The recursion needs the one-child case written out, or a node with a single child is mistaken for a leaf.

For 110, every node asks its two subtrees for their heights, and a node reports failure upward as soon as one of its sides has failed or its two heights differ by more than one. Carrying the failure in the return value keeps the walk to one pass instead of recomputing heights.

## Order

Do 111 first, because it is the row's technique. Then do 110, which is the same height walk used as a check rather than a count.

## What to watch

- 111 must not treat a one-child node as a leaf.
- 111's queue must return at the first leaf rather than finishing the tree.
- 110 must propagate a failure from a lower node, not only check the root.

![Diagram: the two problems](../diagrams/mind-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[111 asks for the shortest path to a leaf] --> B[110 asks whether every node is balanced]
  B --> C[Both are answered by the height walk]
  C --> D[111 stops early, 110 reads every node]
```

</details>
