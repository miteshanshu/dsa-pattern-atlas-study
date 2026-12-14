# What a grid patch costs

[The row itself](../notes/07-number-of-islands.md) · [Chapter 24](../README.md)

![Diagram: what a grid patch costs](../diagrams/grid-costs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Scan route"] --> B["Each cell read once"]
    B --> C["Each cell turned once"]
    C --> D["Queue route"]
    D --> E["Frontier is one ring"]
    E --> F["Recursion route"]
    F --> G["Frontier is one line"]
```

</details>

## The time

The scan reads every cell once, and the spreads together read every cell of every patch once, so the time is the number of cells: each cell is examined as a start and as a neighbour a fixed number of times, and nothing is examined twice as land.

Written for a grid of r rows and c columns, that is r times c. The four sides of a cell are a constant, so the shape of the grid changes the constant and never the order.

## Where the queue puts its memory

The queue holds the frontier, which is the cells that have been taken but whose neighbours have not been read. In the worst case that is a diagonal of the grid, so the queue grows with the smaller side and not with the number of cells.

On the row's own four by four lesson the queue never holds more than two cells, which is why the page can say the space is small even though the grid is not.

## Where the recursion puts its memory

The recursion holds one frame per cell on the current path, so a patch shaped like a long snake costs a frame per cell and a patch shaped like a square costs a frame per row. A grid of one long row is the case that hurts: the depth is the width, and a width of a hundred thousand overflows a call stack that the queue would never touch.

That is the same trade the earlier rows made between a recursive walk and an explicit stack, and it is why the row's code has both spreads and the guide says which to reach for.

## What a matrix would have cost

A grid is not stored as an adjacency matrix, and it should not be: the table would be r times c squared, which for the largest grid the row's first problem allows is ninety thousand cells described by eight billion slots. Reading the four sides of a cell is the whole representation, and it costs four comparisons.
