# What a cell means

## One cell, one pair

The table has a cell for every ordered pair of vertices, including the pair of a vertex with itself. The cell at row a and column b is true exactly when the graph has an edge from a to b, and false otherwise.

Because the pair is ordered, the two cells of a pair are separate answers. In a directed graph one of them can be true while the other is false, and that is what an edge with a direction looks like in a table.

## The diagonal

The cells where the row and the column are the same vertex are the diagonal. A true cell on the diagonal is a self-loop, an edge from a vertex to itself.

The first row of the chapter counts a self-loop as two ends towards an undirected degree, because both of its ends are the same vertex. The table records the edge rather than its ends, so a self-loop is one cell and the row count sees it once; a caller that needs the end count adds the diagonal cell a second time. The two rows are not in disagreement, they are counting different things.

## Symmetry

An undirected edge fills both of its cells, so the table of an undirected graph reads the same when it is flipped across its diagonal. A table that is not symmetric therefore describes a directed graph, or a directed graph written as if it were undirected.

The code checks that property rather than assuming it, so a caller can tell which kind of graph a table describes.

## A repeated edge

Setting a cell that is already true changes nothing, so a repeated edge is the same edge. The table cannot hold two edges between the same pair, which is the property the first row called a set rather than a list.

![Diagram: one cell, the diagonal and the symmetry](../diagrams/am-cells.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Cell at row a and column b] --> B{True?}
    B -->|yes| C[Edge from a to b]
    B -->|no| D[No edge]
    C --> E{Row equals column?}
    E -->|yes| F[Self-loop]
    E -->|no| G[Ordinary edge]
    A --> H[Undirected: both cells true]
    H --> I[Table is symmetric]
```

</details>

## Where to read next

- [The row itself](../notes/02-adjacency-matrix.md)
- [What the table costs](am-costs.md)
- [Three ways to hold a graph](../comparisons/am-forms.md)
