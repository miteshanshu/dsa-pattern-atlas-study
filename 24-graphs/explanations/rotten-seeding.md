# Seeding every source

[The row itself](../notes/09-rotting-oranges.md) · [Chapter 24](../README.md)

![Diagram: seeding every source](../diagrams/rotten-seeding.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Every rotten cell queued"] --> B["Marked as it is queued"]
    B --> C["One ring per pass"]
    C --> D["No cell queued twice"]
```

</details>

## Why all of them, before any reading

A single-source walk answers what one cell can reach. Seeding every source answers a different question, the nearest of them all, and it answers it without comparing anything: the walk spreads in rings, the ring that reaches a cell first is the closest source's ring, and so the ring number is the distance.

That is why the seeds all go in before the first cell is read. If a source were added later, its ring would be counted from the moment it was added rather than from the start, and the cell it reached would get a distance that is too large.

## The mark happens on the way in

A cell is marked when it is queued, not when it is taken. With one source the difference is small; with many it is the difference between a walk that is linear and one that can queue the same cell several times, because two sources can reach the same cell in the same pass.

Marking on the way in also makes the seeds themselves safe. Each seed is marked as it is queued, so a seed is never queued again by another seed's pass, and the walk does not need a separate rule for the first ring.

## What the seeds cost

Seeding is one pass over the grid, so it costs the grid and nothing more. The queue's width is still one ring, not the number of sources, because the ring that is being read is bounded by the ring outside it, and the seeds are only ever the first ring.

The one thing seeding changes is the answer's shape. A single-source walk answers one number; a seeded walk answers either one number for the whole board, as the rotting board does, or a number per cell, as the matrix does, and that choice decides whether the walk keeps a table at all.

## What goes wrong without it

Run the walk once per source and take the smallest answer, and the work becomes the number of sources times the board. On a board where most cells are rotten that is the whole board squared, which is exactly the case the seeded form makes cheap, and it is the case the statement's largest tests contain.

The other mistake is seeding the sources but leaving them unmarked, which lets a seed be queued again by a neighbour's pass. The walk then still answers correctly on a small board and slows down on a large one, which is the kind of fault that only shows up in the tests that matter.
