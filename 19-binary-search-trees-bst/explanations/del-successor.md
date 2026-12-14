[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why the successor works

## The value that fits between two sides

A node with two children needs a value larger than everything on its left and smaller than everything on its right. The rule guarantees exactly one candidate that is closest to the node from above: the smallest value of the right subtree.

That value is the leftmost node of the right subtree. Because it is leftmost, it has no left child, so removing it is one of the easy cases. Because it is in the right subtree, it is larger than the node, and because it is leftmost, nothing in the right subtree is smaller than it.

## The two facts that make the removal easy

- It is the smallest value on the right, so it is larger than everything on the left.
- It has no left child, so lifting its right child into its place keeps the order.

Both facts come from the same place: the leftmost node of a subtree has nothing smaller below it.

## The mirror case

The predecessor is the largest value of the left subtree, which is the rightmost node there. It has no right child, so it also leaves cleanly, and it is smaller than everything on the right and larger than everything else on the left. Either replacement produces a valid tree, and the two choices give different shapes with the same values.

## On the lesson tree

Removing the root fifty by its successor gives a root of sixty, because sixty is the smallest value on the right. Removing it by its predecessor gives a root of forty, because forty is the largest value on the left. Both trees read back as twenty, thirty, forty, sixty, seventy and eighty, and both pass the bounded reading.

## What it costs

The replacement adds one descent to the removal, because the successor has to be found and then removed. That descent is the height of the right subtree, so a two-child removal costs the depth of the tree plus that height, and the extra space is still the recursion's depth.

![Diagram: the successor](../diagrams/del-successor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The smallest value on the right] --> B[It has no left child]
  B --> C[So it is easy to remove]
  C --> D[The order survives]
  D --> E[The predecessor works too]
```

</details>

## Where to read next

[The two forms](../comparisons/del-forms.md) compares the recursion with a loop, and the [practice route](../problem-sets/del-practice.md) uses both problems of the row.
