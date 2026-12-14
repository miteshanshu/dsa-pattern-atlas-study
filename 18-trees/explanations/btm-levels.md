[Trees](../README.md) | [Repository root](../../README.md)

# Why a level walk keeps the deepest last

## The order the walk gives

A queue with the root in it, taken from the front and refilled at the back with the children, hands out nodes in order of depth. That is the same property the [level order row](../notes/06-level-order-traversal.md) uses to print one level per line, and here it is used for something smaller: it decides which of two nodes at one distance writes last.

## Why depth only grows

A node is pushed when its parent is taken, so a child is always behind its parent in the queue. Every node at depth two is behind every node at depth one that was already there, and in front of the nodes at depth three, which are pushed while depth two is being taken. Depth therefore never goes back down during the walk, which is why a later write at one distance is always a deeper write.

## Why one pass is enough

Nothing needs to be remembered about depth. The distance alone decides the entry, and the order of the walk decides which of the nodes at that distance survives. One queue, one map and one visit per node answer the question, and the map is read in key order at the end, which puts the left side first because its distances are negative.

## What the counters say

On the lesson tree the walk reports six visits and five distances, so one distance holds two nodes. That distance is zero, where one is met first and five replaces it.

![Diagram: one pass is enough](../diagrams/btm-levels.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The walk finishes a level first] --> B[So depth only grows]
  B --> C[Overwriting keeps the deepest]
  C --> D[One pass is enough]
```

</details>
