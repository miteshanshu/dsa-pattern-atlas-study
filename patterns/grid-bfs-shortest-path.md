[Patterns](../README.md) | [Repository root](../README.md)

# Grid BFS shortest path

## Central idea and why it works

A breadth-first walk spreads one layer at a time, so the layer a cell is reached in is its distance from the start. On a grid the vertices are cells and the edges are the steps a statement allows, which means the graph never has to be built: a cell's neighbours are computed from its row and its column, and the mark is a second grid or the grid itself.

Two decisions are made before the walk is written. The first is the neighbour rule, which is four for a statement that moves up, down, left and right and eight for one that allows a diagonal. The second is what the walk counts: a level per cell when the caller wants distances, or the cells on the path when the caller wants one journey.

The rules:

- Mark a cell when it is queued, not when it is taken, so every cell enters the queue once.
- Read the queue's width at the top of a pass, and spread exactly one layer from that many cells.
- Stop at the destination when the question is one path, because the first time it comes out of the queue it is at its smallest distance.
- Answer minus one when the start or the end is blocked before the walk runs, and when the queue empties without reaching the end.
- Count what the statement counts. A path of cells is a path of steps plus one, and a statement's smallest example is where that difference shows.

## Complexity and when to choose it

Each cell is queued once and taken once, and each take looks at four or eight neighbours, so the walk is linear in the cells. The space is one mark per cell plus a queue no wider than one ring.

Choose it when the question is about a fewest number of steps on a grid: the length of a path, the distance of every cell, or whether two cells are joined at all. Choose a depth-first walk when the question is which cells a region holds rather than how far away they are, and choose a relaxation when the graph has edge weights and a queue cannot be trusted to spread in order.

## Template implementation

The compiled walk from the row, verbatim: the start is marked and counted, and the ring loop takes one layer at a time. The destination test follows the poll, so the walk stops the first time the destination comes out of the queue.

```java
        Deque<int[]> queue = new ArrayDeque<>();
        seen[0][0] = true;
        queue.addLast(new int[] {0, 0});
        int cells = 1;
        while (!queue.isEmpty()) {
            int ring = queue.size();
            for (int at = 0; at < ring; at++) {
                int[] cell = queue.pollFirst();
```

For the table form, replace the counter with an array of levels written when a cell is first reached, and let a cell that is never reached keep minus one.

## Where it goes wrong

- Using four neighbours for a statement that allows eight, which answers a larger number on every board with a diagonal gap.
- Counting steps when the statement counts cells, which answers one too few on every board including the smallest.
- Reading the answer after the queue empties instead of at the destination, which is correct and does no less work than the table form.
- Forgetting that a blocked start or a blocked end answers minus one before the walk, and discovering it only when the queue empties.
- Writing the grid as the mark when the statement does not allow the input to change.
- Reading a board of squares in the same direction on every row, which passes a one-row board and answers the wrong square on every other.

![Diagram: the pattern in three steps](diagrams/grid-bfs-shortest-path.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One start on a grid"]
 A --> B["One ring a step"]
 B --> C["First arrival wins"]
```

</details>
