[Trees](../README.md) | [Repository root](../../README.md)

# Rewiring in place

## The idea

The iterative form never recurses and never stores a node outside the tree. It walks the chain it is building and, at each node with a left child, moves that left subtree to the right.

## The four moves

At a node with a left child:

- Find the rightmost node of the left subtree.
- Hang the node's right subtree under that rightmost node.
- Move the left subtree to the right of the node.
- Clear the left reference, then step to the right.

The rightmost node of the left subtree is the last value of that subtree in preorder, so the right subtree belongs directly after it. Nothing else has to move.

## Why the order survives

The preorder reads the node, then everything in its left subtree, then everything in its right subtree. After the moves, the node's right child is the old left subtree, and the old right subtree hangs at the end of it, so the chain reads node, left subtree, right subtree, which is the preorder.

## The steps

The outer loop takes one step per node of the chain. The inner walk to the rightmost node of a left subtree costs a step per right edge it crosses, so the total is larger than the number of nodes. On the lesson tree the six nodes take six steps and six reference writes, because only two nodes have a left child and each of those walks one edge.

## Why it is worth having

The extra space is constant: no recursion, no stack, no list. On a deep tree that is the difference between a walk that finishes and one that overflows the call stack.

![Diagram: the rewiring loop](../diagrams/flat-rewire.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the rightmost of the left] --> B[Hang the right subtree there]
  B --> C[Move the left to the right]
  C --> D[Clear the left]
  D --> E[Step right and repeat]
```

</details>
