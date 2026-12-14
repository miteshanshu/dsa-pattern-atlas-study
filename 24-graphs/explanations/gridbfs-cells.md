# Counting cells, not steps

[The row itself](../notes/10-shortest-path-in-binary-matrix.md) · [Chapter 24](../README.md)

![Diagram: counting cells, not steps](../diagrams/gridbfs-cells.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Start counts as one"] --> B["Each ring adds a step"]
    B --> C["Answer at the corner"]
    C --> D["Blocked start: -1"]
```

</details>

## The start is a cell

The statement asks for the number of cells on the path, so the start is counted before the walk moves. A board of one open cell therefore answers one, and a board whose path is four cells answers four rather than three.

Getting that wrong is invisible on a board of a few cells and wrong on every board, which is why the smallest case is the one to check first. The row's code counts the cells it has taken rather than the rings it has passed, so the two cannot drift apart.

## Where the count is read

The answer is read the moment the destination is taken, not when the queue empties. That is the shortest-path habit: the first time the destination comes out of the queue it is at its smallest distance, because the rings are one layer apart, so stopping early is correct rather than an optimisation.

Reading it at the end would need the destination's level kept, which the cell count does not keep, so the early read is also the simpler code.

## The two blocked cases

A start that is a wall has no path out of it, and an end that is a wall has no path into it. Both answer minus one before the walk begins, and both are worth a test because a walk that only checks the start would happily reach a wall at the corner and count it.

The third negative case is the one the walk discovers: the queue empties without the destination ever being taken. That is the case where a wall cuts the board in two, and the row's second official example is exactly that shape.

## The same count in the table

The table form does not count cells at all: it answers steps, with the start at zero. That is not an inconsistency, because the two methods answer different questions, and the row keeps them apart in the code so a reader cannot confuse a path length with a distance from the start.

The relation between them is one: the number of cells is the number of steps plus one, and the demo prints both numbers for the same board so the relation is visible.
