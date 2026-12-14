[Trees](../README.md) | [Repository root](../../README.md)

# The threaded form

## Borrowing the empty references

A tree of n nodes has n+1 empty references, and inorder needs somewhere to keep the nodes it has descended past. Morris's walk uses those empty references instead of a stack. For a node with a left subtree, it finds the rightmost node of that left subtree, points that node's empty right reference back at the current node, and walks left. That reference is a thread, and it marks the way back.

When the walk later arrives at the borrowed reference, the left subtree is finished. The walk removes the thread, records the node, and turns to the right subtree. A node with no left subtree is recorded at once, because there is nothing to its left to read first.

## The two threads on the lesson tree

The lesson tree is one with two and three below it, four and five below two, and six as the right child of three. The walk starts at one, whose left subtree ends at five, so it threads five's empty right reference to one and walks left. At two it threads four's empty right reference to two and walks left. Four has no left child, so it is recorded and the walk follows the thread back to two, removes it, records two, and moves to five. Five follows its thread back to one, removes it, records one, and moves to three, which has no left child and is recorded, then six.

Two threads are made and both are removed, and the order is `4 2 5 1 3 6`, the same as the other two walks.

## What it costs

The walk visits every node once and every edge at most twice, so the cost is still linear, and the extra space is two references, which is constant. That is the whole point: on a tree of a million nodes, the recursion and the stack would both need a million places in the worst case, and this walk needs none.

The price is that the tree is changed while the walk runs. A reader who stops in the middle leaves a thread behind, and a thread left behind turns a later walk into a loop, so the removal is not optional.

## Where it goes wrong

- Threading a node with no left subtree, which has no predecessor to thread from.
- Searching for the predecessor without stopping at the thread itself, which walks past it.
- Leaving a thread in place, which changes the tree and can loop a later walk.
- Recording the node before the left subtree, which is preorder again.

![Diagram: thread, walk, unthread](../diagrams/in-morris.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A node with no left child is recorded] --> B[Otherwise find the node before it]
  B --> C[Point that node's empty right at this one]
  C --> D[Walk left, and later follow the thread back]
  D --> E[Give the reference back before recording]
```

</details>
