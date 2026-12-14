[Trees](../README.md) | [Repository root](../../README.md)

# Practice route for the level order walk

## Two problems, one idea

Both problems keep every level separate, which is what the size form gives for free.

- [102, Binary Tree Level Order Traversal](../solutions/binary-tree-level-order-traversal-102.md) asks for the levels themselves, one list per level.
- [637, Average of Levels in Binary Tree](../solutions/average-of-levels-in-binary-tree-637.md) asks for one average per level, which is the same walk with a sum and a division.

## How to work them

For 102, read the queue's size at the start of each level, take exactly that many nodes into a list, push their children, and add the list. The empty tree answers an empty list, which is the base case the walk handles by never entering its loop.

For 637, the same walk keeps a running sum of the level's values and divides by the width when the level ends. The sum must be a long or a double, because a level of large values can overflow an int, and the division must be a real one rather than an integer one.

## Order

Do 102 first, because it is the levels themselves. Then do 637, which is the same walk with arithmetic. Together they cover the row's one technique, with the marker form practised on the [worked ledger](../worked-examples/lo-ledger.md).

## What to watch

- 102 must not mix two levels in one list, which happens if the size is read inside the loop.
- 637 must divide by the level's width, not by the number of nodes read so far.
- 637 must return real numbers, so `sum / width` with two integers is the wrong expression.

![Diagram: the two problems](../diagrams/lo-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[102 keeps every level as a list] --> B[637 keeps each level's average]
  B --> C[Both read a level before its children]
  C --> D[Both need the level's width]
```

</details>
