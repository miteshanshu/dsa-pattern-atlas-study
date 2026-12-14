[Trees](../README.md) | [Repository root](../../README.md)

# The queue that counts levels

## Measuring from the outside

The queue form never asks a subtree anything. It drains the tree one level at a time, and the number of levels it drains is the depth, because the deepest node is the last one to be read.

The queue's size at the start of a pass is the width of the level about to be read, so taking exactly that many nodes keeps one pass to one level. Every pass that ends without emptying the queue means another level exists.

## What the counters say

On the lesson tree the queue reports six visits, a largest queue of three and three levels, so the depth is three. The largest queue is the widest level, which on a full tree is larger than the depth: a complete tree of seven nodes has a depth of three and a widest level of four.

## When to use it

Use the queue when the tree is deep and a recursion would go too deep, or when the answer is needed level by level anyway. Use the recursion when the tree is shallow and the shortest statement of the rule is wanted.

## Where it goes wrong

- Reading the queue's size inside the loop, which mixes two levels in one pass and undercounts the depth.
- Counting the nodes instead of the levels.
- Pushing the children before reading the node, which reads a level twice.

![Diagram: count the levels](../diagrams/md-bfs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Put the root in a queue] --> B[Drain one level and count it]
  B --> C[Push the children of that level]
  C --> D[Repeat until the queue is empty]
  D --> E[The number of levels is the depth]
```

</details>
