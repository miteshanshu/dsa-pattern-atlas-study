[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the edges

## Two problems, one node per level

Both problems read one node from each level of the tree, and they differ in which node they keep.

- [199, Binary Tree Right Side View](../solutions/binary-tree-right-side-view-199.md) keeps the last node met at each depth, which is what you see from the right.
- [513, Find Bottom Left Tree Value](../solutions/find-bottom-left-tree-value-513.md) keeps the first node of the deepest row.

## How to work them

For 199, walk the right child before the left and record a value the first time the walk reaches a new depth. The first value at a depth is the rightmost one, because the right side was visited first.

For 513, walk the left child before the right and record a value only when the walk reaches a depth deeper than any seen so far. The first value on a deeper row is its leftmost node.

## Order

Do 199 first, because the depth rule is a comparison with the answer's size. Then do 513, where the rule is a comparison with the deepest depth seen so far.

## What to watch

- 199 must visit the right child first, or it records the leftmost value of each depth.
- 199 must record before descending, not after.
- 513 must visit the left child first, so the first value on a deeper row is the leftmost.
- 513 must record only on a strictly deeper row, or a later node on the same row replaces the answer.

![Diagram: the two problems](../diagrams/bnd-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[199 keeps the last node of each level] --> B[513 keeps the first node of the last level]
  B --> C[Both read one node per level]
  C --> D[Both are checked against the array form]
```

</details>
