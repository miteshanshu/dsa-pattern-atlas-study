[Trees](../README.md) | [Repository root](../../README.md)

# Why a depth-first walk finds the same edges

## What the depth carries

A recursion that passes the depth plus one into each call knows how far below the root it is standing. The first node it meets at a depth is the node that a viewer on that side would see, because the walk has already visited everything to that side of it at that depth.

## Why the call order decides the side

Visiting the left child first means that, at every depth, the leftmost node is reached before any other node at that depth. Visiting the right child first does the same on the other side. The two views are therefore the same walk with its two calls swapped, and nothing else changes.

## Why the first visit is the one to keep

A later visit at the same depth is further from the chosen side. Recording only when the depth is new keeps the first one, which is the edge, and it needs no map because the values are recorded in depth order as the walk goes down.

## Where it goes wrong

- Recording on the way back up, which keeps the deepest node at each depth rather than the edge.
- Comparing the depth against the height rather than against the number of values already recorded.
- Walking into a null child, which adds a depth with no node in it.
- Assuming the two orders give the same answer, which is only true for a chain.

![Diagram: left first or right first](../diagrams/lrv-depth.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the depth down] --> B[Record the first visit at each depth]
  B --> C[Left first gives the left edge]
  C --> D[Right first gives the right edge]
```

</details>
