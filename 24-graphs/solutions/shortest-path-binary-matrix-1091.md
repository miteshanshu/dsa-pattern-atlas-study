# 1091 Shortest Path in Binary Matrix

[The row itself](../notes/10-shortest-path-in-binary-matrix.md) · [The practice pair](../problem-sets/gridbfs-practice.md) · [Chapter 24](../README.md)

![Diagram: the shortest path route](../diagrams/gridbfs-solution-1091.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Count the start cell"] --> B["Queue the eight neighbours"]
    B --> C["One ring a step"]
    C --> D["Stop at the corner"]
```

</details>

## The problem

A grid of zeros and ones, where zero is open and one is blocked, and the question of how many cells lie on the shortest clear path from the top left corner to the bottom right. A step may go to any of the eight neighbours, the path counts its own cells, and minus one stands for no path.

## The route

The compiled Q1091 hands the grid to the eight-way walk, which counts a ring at a time and stops when the destination comes out of the queue:

```java
            int ring = queue.size();
            for (int at = 0; at < ring; at++) {
                int[] cell = queue.pollFirst();
```

The ring is what makes every cell of a step the same distance from the start, and the count is the number of cells taken rather than the number of rings passed, which is why the start is counted before the loop.

## Why the first arrival is the shortest

The queue holds one ring at a time and the rings are one layer apart, so a cell taken in the third ring is three steps from the start and cannot be closer by another route. That is the same argument the chapter's earlier rows made, and it is what lets the walk stop at the destination instead of finishing the board.

The eight neighbours are why the ring is the set of cells at one step and not two. A diagonal step is a single step here, so a board whose only way through is a diagonal gap is a path of cells rather than a wall.

## The official examples

The first board has two open cells on a diagonal and answers two, which is the diagonal step on its own. The second is the row's lesson and answers four. The third has a blocked start, so it answers minus one before the walk begins.

All three are covered by the practice tests, with a single open cell that answers one, a single blocked cell that answers minus one, and a wall with no gap that answers minus one after the queue empties.

## Costs

Each cell is queued once and taken once, and each take looks at eight neighbours, so the time is the number of cells and the space is the mark plus the queue. The queue holds one ring, which on this grid is the diagonal of the ring rather than the whole board.

The mark is a second grid of booleans, which is the one cost this problem adds to the chapter's earlier rows. Writing the grid instead would answer the same thing and would destroy the caller's board, which the statement does not allow.
