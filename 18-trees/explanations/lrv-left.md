[Trees](../README.md) | [Repository root](../../README.md)

# Why the first of a level is the left edge

## How the level is built

The queue holds a whole level before the next one is built. Every node of the level is taken in left to right order, because a parent pushes its left child before its right child, and the level before it was itself built in that order. So the list for a level is already the row as it appears on the page.

## Why the ends are the views

The first entry of that list is the node furthest left on its level, and the last entry is the node furthest right. A viewer standing at one side sees exactly those nodes, because every other node of the level sits behind one of them.

## Why one walk is enough

The same round that records the two ends also builds the next level, so the walk never repeats work. The counters say the cost: one visit per node and one round per level.

## Where it goes wrong

- Taking the head of the queue rather than the head of the level, which drifts as children are pushed.
- Recording after the level is finished, when the list already holds the next level.
- Assuming the level is full, so a level with one node is read as an empty edge.

![Diagram: the ends of each level](../diagrams/lrv-left.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each level is a list] --> B[Its first node is the left edge]
  B --> C[Its last node is the right edge]
  C --> D[Both come from one walk]
```

</details>
