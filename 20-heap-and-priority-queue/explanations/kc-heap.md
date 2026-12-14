[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why a max heap of the k nearest

## The furthest keeper is the one that leaves

A heap of exactly k points holds the k nearest seen so far, and the point that has to leave when something nearer arrives is the furthest of them. So the root has to be the furthest keeper, which makes the heap a max heap, and one comparison against the root decides whether a new point belongs.

That is the same argument as the kth smallest row, with a distance in place of a value: the answer is the k smallest of a key, so the bounded heap is a max heap over that key.

## What happens to each point

| Point that arrives | What happens | What it costs |
| --- | --- | --- |
| while the heap is filling | it is pushed with its distance | a walk up |
| no nearer than the root | it is dropped | one comparison |
| nearer than the root | it takes the root's place and is repaired down | a walk down |

The dropped point can never be in the answer, because k nearer points are already known.

## The lesson points by hand

The squared distances are 10, 8 and 50. With a k of one the heap holds the first point, the second replaces it because 8 is smaller than 10, and the third is dropped because 50 is larger than 8, so the heap ends holding the second point in two comparisons and two swaps.

![Diagram: the root is the furthest keeper](../diagrams/kc-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep exactly k points in a max heap] --> B[The root is the furthest keeper]
  B --> C[A further point is dropped at one comparison]
  C --> D[A nearer point takes the root and walks down]
  D --> E[At the end the heap holds the k nearest]
```

</details>

## Where to read next

- [How a partition keeps the near side](kc-partition.md)
- [Heap, partition or a full sort](../comparisons/kc-forms.md)
- [The row that teaches the reading](../notes/10-k-closest-points.md)
