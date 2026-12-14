# What the list costs

## Space

The lists hold one entry per directed edge, two entries per undirected edge, plus one empty list per vertex. The space therefore follows the edges rather than the square of the vertex count.

A graph with a hundred thousand vertices and a hundred thousand edges holds about two hundred thousand entries in an undirected reading, which is a small thing to store. The same graph as a table would be ten billion cells, so this representation is what makes a large sparse graph possible at all.

## Lookups

Whether an edge exists costs a scan of one row, so it costs the degree of the vertex it starts from. On a sparse graph the degree is small and the scan is short; on a dense graph the row is nearly the vertex count and the scan is the table's whole column.

Adding an edge is the same scan followed by one append, so it is not constant either. That is the price of not keeping a cell for every pair.

## Walking

Walking the neighbours of a vertex reads its row, so it costs the number of neighbours and nothing else. A walk of the whole graph therefore costs the entries, which is the sum of the degrees, and that is what makes the next rows' walks cheap.

On a dense graph this advantage mostly disappears, because the degree is close to the vertex count and the row is close to a table row.

## What it makes easy

Holding a graph that is mostly unjoined, walking the neighbours of a vertex in time proportional to how many there are, and copying a graph as a structure rather than as a grid.

## What it makes hard

Answering whether a particular pair is joined without scanning, holding two edges between the same pair, and reading what arrives at a vertex, which needs either a second list per vertex or a count kept beside the first.

![Diagram: the costs of a list](../diagrams/adjlist-costs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Cost of a list] --> B[Space: one entry per edge]
    A --> C[Lookup: scan one row]
    A --> D[Walk: read one row]
    B --> E{Sparse?}
    E -->|yes| F[Cheap to hold]
    E -->|no| G[Table wins per lookup]
    C --> H[Costs the degree]
    D --> I[Costs the neighbours]
```

</details>

## Where to read next

- [The row itself](../notes/03-adjacency-list.md)
- [What a row means](adjlist-rows.md)
- [Three ways to hold a graph](../comparisons/adjlist-versus-matrix-and-edge-list.md)
