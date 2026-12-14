[Trees](../README.md) | [Repository root](../../README.md)

# The horizontal distance

## How it is decided

The root sits at distance zero. A left child sits one to the left of its parent and a right child one to the right, so every node has exactly one distance, decided by the turns on its path.

The number is the same one a vertical order walk uses for its columns. What changes is the question: this row wants one node per distance, not every node.

## Why it is carried

The walk already knows the parent's distance when it reaches a child, so carrying the number costs one integer per queue entry and saves every node a second walk. Recomputing it from a value would be meaningless, because two nodes can share a value at different distances.

## What the counters say

On the lesson tree the distances run from minus two to plus two, and the walk reports six visits.

## Where it goes wrong

- Moving both children the same way, which collapses the distances into a chain.
- Starting the root at one, which shifts every distance without changing the order.
- Reading a distance as a depth, which counts down the tree rather than across it.
- Forgetting that distances can be negative, so a map keyed by position misses the left side.

![Diagram: the distance rule](../diagrams/top-distance.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The root sits at distance zero] --> B[A left child moves one left]
  B --> C[A right child moves one right]
  C --> D[So each node has one distance]
```

</details>
