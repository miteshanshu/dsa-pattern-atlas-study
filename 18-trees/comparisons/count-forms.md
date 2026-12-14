[Trees](../README.md) | [Repository root](../../README.md)

# Two ways to count a tree

## The forms

Both forms count the same nodes and differ in how much of the tree they touch.

| Form | What it visits | Time |
| --- | --- | --- |
| Height comparison | One node per level | Height squared |
| Plain walk | Every node | Linear |

## Height comparison

At each node the walk reads both heights and adds one perfect subtree without visiting it, then descends into the only side that can still be partial. It needs the tree to be complete, because that promise is what makes one side perfect.

## Plain walk

A counter over every node. It is three lines long, needs no promise about the shape, and costs one visit per node. On a small tree it is faster in practice, because the height readings are not free.

## Which to choose

The height comparison is worth writing when the tree is large and known to be complete, which is the case for a heap's array form or a tree filled level by level. The plain walk is the default everywhere else, and it is the answer for a tree that is not complete.

![Diagram: the two forms](../diagrams/count-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One visit per level] --> B[Height squared]
  B --> C[Or one visit per node]
  C --> D[Linear, no promise needed]
```

</details>
