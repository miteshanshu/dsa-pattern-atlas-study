# The queue read closely

## One row of the walk

The frontier is a queue of vertices, and a pass of the walk is three steps: read its size, take that many vertices out, and put their unread neighbours in at the back.

The queue holds the boundary between two distances. At the start of a pass its size is the width of the level about to be read, and at the end of the pass it holds exactly the level after it.

## Front and back

A queue is first in, first out: a vertex added now waits behind every vertex added before it. A stack would take the newest first, which is the depth-first walk of the next row, and a priority queue would take the cheapest first, which is Dijkstra's algorithm later in the chapter.

The code uses the double-ended queue from the standard library as a plain queue, adding at the back and removing at the front.

## The mark, and when it is set

The mark is a boolean per vertex, and the only question it answers is whether the vertex has ever entered the queue.

It is set at the moment of entry. Set it on the way out instead and two neighbours at the same distance can both queue the same vertex, so the queue grows and the vertex leaves twice.

## What the walk cannot do

The queue has no memory of the path, only of the vertex, so the walk answers how far and never how. A path needs a parent per vertex, written when the vertex enters, and then a walk back from the destination.

A weighted graph breaks the walk outright: the first arrival is no longer the shortest, because a cheap long route can arrive before a dear short one.

![Diagram: one pass of the queue](../diagrams/bfs-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart LR
    A[Read the size] --> B[Take that many out]
    B --> C[Add unread neighbours]
    C --> D[Next level waits]
    B --> E[Mark on entry]
    E --> F[One entry per vertex]
```

</details>

## Where to read next

- [The row itself](../notes/04-breadth-first-search.md).
- [What the walk costs](bfs-costs.md).
- [The guide](../../patterns/level-order-queue.md).
- [Chapter 24](../README.md).
