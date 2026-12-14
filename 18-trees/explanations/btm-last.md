[Trees](../README.md) | [Repository root](../../README.md)

# The last value at a distance

## How it is decided

Every node carries the distance it was given when its parent pushed it into the queue. The map is written on every visit, so a second node at a distance replaces the first, and a third replaces the second.

## Why the last one is the deepest

The walk is level by level. Every node at depth one is met before any node at depth two, and every node at depth two before any at depth three. Two nodes at the same distance therefore arrive in order of depth, and the one that writes last is the deepest of them, which is the node you would see if you looked at the tree from underneath.

The root is a special case only in that it is alone at its distance until something below it shares the distance. On the lesson tree five takes distance zero from one, because it is met later and is deeper.

## What keeping only one value costs

One entry per distance, which is at most the number of distances and never more than the number of nodes. Keeping every value at every distance instead would answer the full column listing of the [vertical order row](../notes/17-vertical-order-traversal.md), a different question whose cost is the nodes in the widest column.

## Where it goes wrong

- Writing the first value only, which gives the top view.
- Reading the map in insertion order, which follows the walk rather than the page.
- Forgetting that a distance can be negative, so a map keyed by position misses the left side.
- Stopping at the leaves, which leaves the inner distances empty.

![Diagram: why the last value is the deepest](../diagrams/btm-last.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each distance keeps one value] --> B[A deeper node arrives later]
  B --> C[So the last write is the deepest]
  C --> D[That is the view from below]
```

</details>
