# Adjacency Matrix

## What the row asks

The first row said what a graph is. This row says how to hold one. A graph of n vertices can be stored as a table of n rows and n columns, with a cell for every ordered pair of vertices, and the cell says whether the edge exists.

That is the whole idea, and the rest of the row is what the table costs and what it makes easy.

## The cell

The cell in row a and column b answers one question: is there an edge from a to b. Reading it is a single lookup, so the answer costs the same however many vertices the graph has.

A directed edge fills one cell, the one at its tail's row and its head's column. An undirected edge fills two cells, one in each direction, so the table of an undirected graph reads the same across its diagonal. That symmetry is the table's way of saying the edge can be walked both ways.

## What the table costs

The table holds n squared cells whether or not the graph has any edges. A graph with a hundred thousand vertices would need ten billion cells, so this representation is for graphs that are small or dense, not for the large sparse graphs the later rows of the chapter use.

The table pays for that space with speed. Whether an edge exists is one lookup, and adding an edge is one assignment. Walking the neighbours of a vertex means reading its whole row, so it costs n rather than the number of neighbours.

## The two problems

1462 is the table used as an answer table. Every query asks whether one course is a prerequisite of another, directly or through others, so the answer for every pair is a table of its own: it starts as the direct pairs and is closed over the courses until no new cell turns true. A query is then one lookup.

1557 is one column of the table. A vertex with an edge entering it can be reached from somewhere else, so it never has to be in the answer; a vertex with nothing entering it has to be. One pass over the edges fills that column, and one pass over the vertices reads it.

![Diagram: the table, its cells and its symmetry](../diagrams/02-adjacency-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Graph of n vertices] --> B[Table of n rows and n columns]
    B --> C{Directed?}
    C -->|no| D[Two cells, one each way]
    C -->|yes| E[One cell at tail and head]
    D --> F[Symmetric across the diagonal]
    E --> G[Not symmetric]
    B --> H[Lookup one cell]
    B --> I[Walk one whole row]
```

</details>

## What the code keeps

`atlas.graphs.AdjacencyMatrix` holds the table, the number of vertices and the number of edges. It fills two cells for an undirected edge and one for a directed one, refuses a vertex outside the table, reports whether the table is symmetric, and hands out a copy of its rows so a caller cannot change the graph by accident.

## Where to read next

- [What a cell means](../explanations/am-cells.md)
- [What the table costs](../explanations/am-costs.md)
- [Three ways to hold a graph](../comparisons/am-forms.md)
- [The table ledger](../worked-examples/am-ledger.md)
- [The practice route](../problem-sets/am-practice.md)
- [The guide](../../patterns/adjacency-matrix-representation.md)
- [Chapter 24](../README.md)
