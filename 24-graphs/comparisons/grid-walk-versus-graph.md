# Walking a grid as a graph

[The row itself](../notes/07-number-of-islands.md) · [Chapter 24](../README.md)

![Diagram: walking a grid as a graph](../diagrams/grid-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A cell"] --> B["Four neighbours by arithmetic"]
    B --> C["No structure built"]
    C --> D["A stored graph"]
    D --> E["Neighbours read from a list"]
    E --> F["Built once, walked many times"]
```

</details>

## The same walk over a different store

Both pages describe one walk: take a thing, mark it, take the things joined to it, repeat. What differs is where the neighbours come from. A stored graph answers with a list it was built with, and a grid answers with arithmetic on the row and the column.

The two agree on everything the walk asks, which is why the components row's code and this row's code have the same shape: an outer loop, a mark, a frontier. Only the neighbour step is different.

## What the grid saves

A stored graph of n cells has about four n edges for a grid, and building it costs a pass over the cells and the memory for the lists. The grid needs neither: the neighbours of a cell are computed when they are asked for, and the only memory is the frontier.

That is the reason grid questions are asked as grids. The graph is implied by the shape, and the shape is already in memory.

## What the stored graph buys

A stored graph can hold edges a grid cannot express: a jump from one cell to a distant one, a weighted move, a direction that only goes one way. The moment a problem adds any of those, the arithmetic stops being the whole representation and a stored graph comes back.

A grid with diagonal moves is the small case: the four sides become eight offsets, and the walk is unchanged. A grid where some moves cost more than others needs weights, and weights need a stored graph or a second table.

## Reading the row's tests

The row's tests use the grid form for everything, and the comparison is worth keeping in mind when a problem statement says grid but means graph: the arithmetic version is shorter and faster, and the stored version is the one to reach for when the moves are not the four sides.
