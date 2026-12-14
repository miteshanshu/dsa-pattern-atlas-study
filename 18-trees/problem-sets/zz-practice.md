[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the zigzag walk

## Two problems, one walk

Both problems keep every level separate and then change the order of what the walk found.

- [103, Binary Tree Zigzag Level Order Traversal](../solutions/binary-tree-zigzag-level-order-traversal-103.md) turns every other level round.
- [107, Binary Tree Level Order Traversal II](../solutions/binary-tree-level-order-traversal-ii-107.md) turns the order of the levels round, leaving each level as it read.

## How to work them

For 103, read the queue's size at the start of each level, take exactly that many nodes into a list, push their children, and reverse the list when the level number is odd. The empty tree answers an empty list.

For 107, the same walk collects the levels in the usual order and reverses the list of levels at the end. Nothing inside a level changes.

## Order

Do 103 first, because it is the row's technique. Then do 107, which is the same walk with one reversal at the end, and notice that the two answers on the same tree are different.

## What to watch

- 103 must reverse by level number, not by the number of nodes seen so far.
- 107 must reverse the levels, not the values inside a level.
- Both must handle an empty tree without entering the loop.

![Diagram: the two problems](../diagrams/zz-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[103 keeps every level and turns alternate ones] --> B[107 keeps every level and turns the order of levels]
  B --> C[Both are the level order walk]
  C --> D[Both need the level's width]
```

</details>
