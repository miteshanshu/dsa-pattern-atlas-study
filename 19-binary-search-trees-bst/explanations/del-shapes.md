[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The three shapes of removal

## What the node looks like decides the work

A removal finds a node and then has to answer one question: what takes its place? The answer depends only on how many children the node has, and the three cases cost very different amounts of thought.

- No children: the link that points at the node becomes null. One assignment, and nothing below it can be lost because there is nothing below it.
- One child: the child takes the node's place, so the link that pointed at the node points at the child instead. The subtree below the child moves up one level and keeps its order.
- Two children: neither child can be lifted, because the left child is smaller than everything on the right and the right child is larger than everything on the left. Whatever takes the place has to sit between the two sides.

## Why the third case is the hard one

The first two cases are local: they change one link and nothing else. The third case cannot be local, because a value that sits between two sides has to come from one of them, and moving a node up means removing it from where it was.

That is why the third case is described as a replacement rather than a removal. The value in the node changes, and a second, easier removal happens below it.

## The three cases in the lesson

The lesson tree shows each one. Twenty is a leaf, so it costs three comparisons and one link. Thirty has two children, so it is replaced and its successor is removed, which costs three comparisons and one replacement. Fifty is the root and has two children, so it costs four comparisons and one replacement, and the tree's top changes.

## What does not change

Every removal keeps the order of the values that remain, and every removal keeps the tree a search tree. Those two facts are what the row's tests check on two hundred random trees: the order after a removal is the order before it with the removed value taken out, and the bounded reading accepts the result.

![Diagram: the three cases](../diagrams/del-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A leaf] --> B[Clear one link]
  B --> C[A node with one child]
  C --> D[Lift that child]
  D --> E[A node with two children]
  E --> F[Replace, then remove again]
```

</details>

## Where to read next

[Why the successor works](del-successor.md) shows the replacement from the rule's side, and the [ledger](../worked-examples/del-ledger.md) records every count this row prints.
