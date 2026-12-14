# The eight neighbours

[The row itself](../notes/10-shortest-path-in-binary-matrix.md) · [Chapter 24](../README.md)

![Diagram: the eight neighbours](../diagrams/gridbfs-neighbours.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["One cell"] --> B["Eight neighbours"]
    B --> C["Four sides, four corners"]
    C --> D["Every step costs one"]
```

</details>

## Why eight changes the answer

With four neighbours a step changes one coordinate, so the distance between two cells is the sum of the row and column differences. With eight it changes one or both, so the distance is the larger of the two differences, and a diagonal step is as cheap as a straight one.

That single change is what the statement means by a clear path, and it is the whole reason the row's lesson answers four cells rather than five. A walk written with four neighbours would compile, pass a hand-checked example and answer the wrong number on every board that has a diagonal gap.

## The steps table

The eight offsets are written once, as a table, and the walk loops over it. That is the chapter's habit and it keeps the neighbour rule in one place: the four-neighbour rows of the chapter use a four-row table, and this row uses an eight-row one.

The table is also where a reader checks the wrap-around. A step that leaves the grid is dropped by a bounds test on both coordinates, which is why the walk does not need padding or a border of blocked cells around the grid.

## What does not change

The queue, the mark and the level count are the same as the chapter's earlier rows. A cell is marked when it is queued, so it is queued once, and the level is read from the ring width so every cell of a ring is the same distance from the start.

That is worth stating because the eight neighbours look like a different algorithm and are not. The walk is the same; the graph is denser.

## Where the extra work goes

Eight neighbours is twice the work of four per cell and the same order, because each cell is still taken once. On a grid of a million cells the difference is a constant, and the constant is why the walk stays linear rather than becoming a search over paths.

The table form pays the same cost. It writes one number per cell and reads a neighbour's number to answer the next, so the eight offsets appear once in the loop and once in nothing else.
