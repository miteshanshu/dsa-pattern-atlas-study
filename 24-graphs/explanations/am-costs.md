# What the table costs

## Space

The table holds one cell for every ordered pair of vertices, so its size is the square of the vertex count whether or not any edges exist.

That is the trade the representation makes. A graph with a hundred thousand vertices and a hundred thousand edges has ten billion cells, so the table is a hundred thousand times larger than the edge list it describes. A graph with a thousand vertices and two hundred thousand edges is the opposite case: the table is a million cells and the edges fill a fifth of it, which is what a dense graph looks like.

## Lookups

Whether an edge exists is one cell read, so it costs the same at any size. Adding an edge is one assignment, and removing one is another.

## Walking

Walking the neighbours of a vertex means reading its whole row, so it costs the vertex count rather than the number of neighbours. For a dense graph those are nearly the same. For a sparse one the row is mostly false cells, and reading them is wasted work.

## What it makes easy

The table is a matrix, so anything that is easy on a matrix is easy here. The transitive closure of 1462 is three nested loops over the table, and the reachability of every pair is one lookup afterwards. An all-pairs shortest path is the same three loops with numbers in the cells instead of booleans. Counting the edges entering a vertex is one column, which is what 1557 reads.

## What it makes hard

Storing a large sparse graph, listing the neighbours of a vertex quickly, and holding two edges between the same pair are all awkward. The next row holds the graph as a list of neighbours per vertex instead, which answers the walking question in the size of the neighbourhood and gives up the constant-time edge lookup.

![Diagram: what the table buys and what it costs](../diagrams/am-costs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Table of n squared cells] --> B[Edge lookup: one cell]
    A --> C[Add an edge: one assignment]
    A --> D[Walk neighbours: one row, n cells]
    A --> E[Space: n squared whatever the edges]
    B --> F[Dense graphs suit it]
    E --> G[Sparse graphs do not]
    D --> G
```

</details>

## Where to read next

- [The row itself](../notes/02-adjacency-matrix.md)
- [What a cell means](am-cells.md)
- [Three ways to hold a graph](../comparisons/am-forms.md)
