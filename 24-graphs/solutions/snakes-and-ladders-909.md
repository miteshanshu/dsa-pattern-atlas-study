# 909 Snakes and Ladders

[The row itself](../notes/10-shortest-path-in-binary-matrix.md) · [The practice pair](../problem-sets/gridbfs-practice.md) · [Chapter 24](../README.md)

![Diagram: the snakes and ladders route](../diagrams/gridbfs-solution-909.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Square one"] --> B["Six throws"]
    B --> C["Follow any jump"]
    C --> D["Fewest throws to the end"]
```

</details>

## The problem

A square board read from the bottom left, one row up at a time, with every second row read right to left. A square holding minus one is ordinary and any other value is the square a snake or a ladder moves the walker to. The question is the fewest throws of a die to reach the last square, or minus one when no sequence of throws reaches it.

## The route

The compiled Q909 walks the squares rather than the cells, and its neighbours are the six throws. The board is read by turning a square number into a row and a column:

```java
        int rowFromBottom = (square - 1) / size;
        int within = (square - 1) % size;
```

The row from the bottom decides the direction, so every second row reverses the column. That mapping is the whole of the board reading, and it is the part a one-row board cannot check.

## Why the walk is over squares

A square is a vertex and a throw is an edge, so the board is a graph that nobody builds: the six edges of a square are computed when the square is taken, and the jump on the landing square is applied before the next square is queued.

The jump is applied on arrival rather than on the next turn, which is what the statement means by moving up or down a snake or ladder. Applying it late would let the walker throw from a square they never stand on.

## The official examples

The first board is six rows with two ladders and answers four throws. The second is two rows with one ladder at the bottom right and answers one, because a single throw lands on the ladder's square and the ladder carries the walker to the last square.

Both are covered by the practice tests, with a board that has no jumps at all and answers its throws from the dice alone, and with the refusals for a null, empty or non-square board.

## Costs

Each square is queued once and taken once, and each take tries six throws, so the time is the number of squares and the space is one boolean per square plus the queue. Nothing depends on the shape of the board beyond the mapping from a square to its row and column.

The board itself is not modified, which matters here because a caller may want to walk it again. The walk keeps its own visited array, and the jumps are read from the board rather than written into it.
