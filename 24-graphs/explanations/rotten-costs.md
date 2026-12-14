# What the spread costs

[The row itself](../notes/09-rotting-oranges.md) · [Chapter 24](../README.md)

![Diagram: what the spread costs](../diagrams/rotten-costs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Each cell once"] --> B["Four sides per cell"]
    B --> C["Queue one ring wide"]
    C --> D["No distance table"]
```

</details>

## The time

Every cell enters the queue once and is taken once, and each take looks at four sides, so the work is the number of cells times a constant. Seeding adds one pass over the board, which changes the constant and not the order.

The count of fresh cells is the same pass, so the negative answer costs nothing extra. A second scan afterwards would add another pass, and the row avoids it for that reason as much as for the cleaner failure.

## Where the memory goes

The queue holds one ring, and a ring of a grid is at most the shorter side's worth of cells for a spread that started from a single source. For a seeded walk the first ring is every source, so the queue is the number of rotten cells at its widest, which is still bounded by the board.

The distance form adds one number per cell, which is the board again. The minutes form adds nothing beyond the queue, which is why the row's first method writes the grid rather than building a table: the rotten cells themselves are the mark, and a cell that has been turned is a two.

## Why not a recursion

A recursion would hold one frame per cell of the current path, and a path on this board can be the whole board, which is ten thousand frames on the statement's largest test. The queue holds a ring instead, and a ring is the board's width rather than its area.

That is the same trade the last two rows made, and it is why the chapter's grid rows all use the queue. The recursion appears in the chapter only where the depth is known to be small, which is not the case for a spread that has to cover the board.

## What the answer costs to read

Nothing. The minutes are the count the walk already keeps, and the matrix is the table the walk already fills, so neither answer needs a pass of its own. That is worth stating because the obvious alternative for the matrix, a walk per cell, would answer the same thing and cost the board squared.
