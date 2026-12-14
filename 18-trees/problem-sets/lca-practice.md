[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for shared ancestors

## Two problems, two walks

Both problems answer with a node and both need one walk over the tree, and they differ in what the walk can assume.

- [235, Lowest Common Ancestor of a Binary Search Tree](../solutions/lowest-common-ancestor-of-a-binary-search-tree-235.md) knows the values are in search order, so it descends without looking at both sides.
- [1123, Lowest Common Ancestor of Deepest Leaves](../solutions/lowest-common-ancestor-of-deepest-leaves-1123.md) knows nothing about the order, so it returns the depth and the node together.

## How to work them

For 235, compare both values with the current node. If both are smaller, go left; if both are larger, go right; otherwise the current node is where the paths part, so it is the answer. No recursion is needed.

For 1123, each subtree returns the depth of its deepest leaf and the node that is the shared ancestor of those leaves. The deeper side is passed up unchanged, and equal depths make the current node the answer.

## Order

Do 235 first, because the search order removes the need to look at both sides. Then do 1123, where both sides must be compared and the answer is a pair rather than a single report.

## What to watch

- 235 must compare both values with the same node before moving.
- 235 must answer with the node where the values part, not the node below it.
- 1123 must pass the deeper side up without replacing it.
- 1123 must answer with the current node only when the two depths are equal.

![Diagram: the two walks](../diagrams/lca-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[235 descends a search tree] --> B[1123 returns depth and node]
  B --> C[Both answer with one walk]
  C --> D[Both are checked against the array form]
```

</details>
