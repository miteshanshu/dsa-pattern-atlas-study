# What a fill costs

[The row itself](../notes/08-flood-fill.md) · [Chapter 24](../README.md)

![Diagram: what a fill costs](../diagrams/flood-costs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Fill route"] --> B["Each region cell once"]
    B --> C["Frontier is one ring"]
    C --> D["Border route"]
    D --> E["Perimeter to seed"]
    E --> F["Then the same walk"]
```

</details>

## The time

A fill reads the start cell, writes it, and then reads the four sides of every cell it takes, so the work is the size of the region times a constant. A grid where the region is the whole grid therefore costs the whole grid, and a grid where the region is one cell costs four comparisons.

Written for a grid of r rows and c columns, the worst case is r times c, and the same walk repeated for every region is also r times c in total, because a written cell is never read again as part of a region.

## Where the memory goes

The queue holds the frontier, which for a fill is one ring of the region and can be as wide as the grid's diagonal. The recursion holds one frame per cell of the current path, which for a region shaped like a snake is its whole length.

That is the same trade as the previous two rows, and it is the reason both shapes are in the row's code. A grid of five hundred by five hundred, which is the limit of the second practice problem, is fine for the recursion only while the region is not one long line.

## What the border walk adds

The border walk costs the perimeter to seed and then the same walk as a fill, so on a grid where the outside region is everything open, it costs the whole grid. Its extra pass afterwards is another r times c, which changes the constant and not the order.

The saving is that it never starts a walk from a cell it has already marked, so no region is walked twice, and the count of regions is never needed.

## What a third colour costs

A mark colour costs nothing in memory and one write per cell in time. A separate boolean array of the grid's shape costs the grid again in memory and a second lookup per test, which is why the row's code marks the cell and puts it back rather than carrying an array.
