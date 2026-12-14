# What a row means

## One row, one vertex

The list of vertex a answers one question: which vertices does an edge from a leave. Every entry is a neighbour, and every neighbour is one entry, so the length of the row is the out degree of the vertex.

The row is not sorted unless a caller sorts it. It holds the neighbours in the order the edges were added, which is what makes the demo's rows read as they do: vertex one has the entries nought and two because those were the edges added.

## Walking and looking up

The two operations the row supports are not the same cost.

Walking reads every entry and visits every neighbour, so it costs the length of the row and nothing more. Looking up one pair scans the row until it finds the vertex or reaches the end, so it also costs the length of the row, and that cost is paid even when the answer is no.

That asymmetry is the row's whole character. A graph that is walked often and asked about rarely suits it; a graph that is asked about constantly does not.

## A self-loop

A self-loop is an entry in the vertex's own row. The code stores it once, so the out degree grows by one, and the arriving count grows by one as well.

The first row of the chapter counts a self-loop as two ends towards an undirected degree, because both ends are the same vertex. This row counts entries, and the entry is one. The two counts are not in disagreement, they are counting different things, exactly as the table's diagonal cell did.

## A repeated edge

An entry that is already in the row is not added again, so a repeated pair is the same edge. The row therefore behaves like a set with an order, which is what the first row meant when it said the edges of a graph are a set.

![Diagram: the row of one vertex and its two operations](../diagrams/adjlist-rows.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Row of one vertex] --> B[One entry per neighbour]
    B --> C[Kept in the order added]
    A --> D[Walk: read every entry]
    A --> E[Lookup: scan the row]
    E --> F{Found?}
    F -->|yes| G[The edge exists]
    F -->|no| H[No edge, full scan paid]
    A --> I[Self-loop is one entry]
```

</details>

## Where to read next

- [The row itself](../notes/03-adjacency-list.md)
- [What the list costs](adjlist-costs.md)
- [Three ways to hold a graph](../comparisons/adjlist-versus-matrix-and-edge-list.md)
