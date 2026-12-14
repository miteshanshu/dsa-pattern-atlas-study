[Trees](../README.md) | [Repository root](../../README.md)

# The column a node sits in

## How the column is decided

The root sits at column zero. A left child sits one column to the left of its parent, and a right child one column to the right. Every node therefore has exactly one column, decided by the turns taken on the path from the root.

Nothing about the node's value matters. Two nodes with the same column and the same row are simply side by side on the page, and the walk meets them in left to right order.

## Why it is carried, not computed

A column could be recomputed from a node's path, but the walk already knows the parent's column when it reaches a child. Carrying the number costs one integer per node in the queue and saves every node a second walk.

## What the counters say

On the lesson tree the columns run from minus two to plus two, five columns for six nodes, because one and five share column zero.

## Where it goes wrong

- Moving a left child right and a right child left, which mirrors the tree.
- Giving both children the same column, which flattens the page.
- Starting the root at one, which shifts every column without changing the order.
- Reading a column's values in the order the walk met them rather than row by row, when the two differ.

![Diagram: the column rule](../diagrams/vrt-columns.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The root sits at column zero] --> B[A left child moves one left]
  B --> C[A right child moves one right]
  C --> D[So each node knows its column]
```

</details>
