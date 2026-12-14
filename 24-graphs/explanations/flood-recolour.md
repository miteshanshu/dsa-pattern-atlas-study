# Recolouring one region

[The row itself](../notes/08-flood-fill.md) · [Chapter 24](../README.md)

![Diagram: recolouring one region](../diagrams/flood-recolour.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Start cell of colour old"] --> B["Take it and write new"]
    B --> C["Four sides of colour old"]
    C --> D["Take each and write new"]
    D --> C
    C --> E["Frontier empty"]
    E --> F["The region is recoloured"]
```

</details>

## The old colour is the boundary

A fill needs two colours and it only ever tests one of them. The old colour is what decides whether a neighbour belongs to the region, and the new colour is only ever written. A spread that tested the new colour instead would follow its own trail round the grid.

That is why the operation refuses to run when the two colours are equal. The refusal is not a nicety: with equal colours the spread writes a cell it has already written, finds it still matching the boundary test, and runs until the queue is the whole grid.

## Why marking as it is taken is enough

A cell is written the moment it is taken rather than when it is read off the queue, so no cell is ever added twice. The queue therefore holds each cell of the region once, which is what makes the fill's time the size of the region rather than the number of edges inside it.

The alternative, marking when the cell leaves the queue, would add a cell once per neighbour that reaches it, and the queue would then hold the same cell four times over.

## The two shapes

A queue recolours the region one ring at a time, and a recursion recolours it by going as deep as it can along one line. Both write each cell once and both answer the number of cells they changed, which is the check the row's tests make on the same grid.

The recursion is shorter to read and the queue is the one to reach for when a region could be a long line, for the same reason as the previous row: the recursion's depth is the region's length.

## What the answer is worth

A fill that answers how many cells it changed gives the region's size for free, and that number is what several harder problems need. The row's own lesson fills a region of three cells and answers three, which is the smallest case that shows the count and the recolour are the same walk.
