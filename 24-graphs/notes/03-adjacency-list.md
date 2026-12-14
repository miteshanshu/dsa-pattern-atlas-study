# Adjacency List

## What the row asks

The previous row held a graph as a table with a cell for every pair of vertices. This row holds the same graph the other way: one list per vertex, and the list holds only the vertices that vertex is joined to.

Nothing is stored for a pair that is not joined, so the space follows the edges rather than the vertex count. That is the trade the row states.

## The list

A graph of n vertices has n lists. The list of vertex a holds every vertex that an edge from a leaves, in the order the edges were added.

Reading the list is walking the neighbours: one entry per neighbour, so the walk costs the degree rather than the vertex count. Asking whether a particular edge exists means scanning that list, because the list is the only place the answer lives.

## Directed and undirected

A directed edge appears in the list of its tail and nowhere else. The list of a vertex therefore says where it goes, and the question of what arrives at it is answered by looking at every list, which is why the code also keeps a count of the entries arriving at each vertex.

An undirected edge appears in both lists, one entry each way, so the two lists agree about the pair. The edge is one edge; the entries are two.

## A repeated edge and a self-loop

Adding an edge that is already in the list changes nothing, so a repeated pair is the same edge and the list holds one entry for it. A self-loop is an entry in the vertex's own list and it is one entry, which is the same count the previous row gave its diagonal cell.

## What it costs

The space is the number of stored entries plus one list per vertex, so a sparse graph is cheap and a dense graph pays nearly the table's price without the table's fast lookup.

The walk is cheap at any density, because it reads only the neighbours that exist. The lookup is the expensive side: it scans a list whose length is the degree.

## The two problems

1971 gives the edges of an undirected graph as pairs and asks whether a path joins two vertices. The lists are built from the pairs first, and the answer is then read by walking them; the walk itself is what the next two rows teach, so here it is only the reader of the lists.

133 gives a graph already held as lists and asks for a copy. Every node is copied, and then every list is copied onto the copies, so the copy has the same shape and shares no node with the original.

![Diagram: the list per vertex, its two directions and its costs](../diagrams/03-adjacency-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Graph of n vertices] --> B[One list per vertex]
    B --> C{Directed?}
    C -->|no| D[Two entries, one each way]
    C -->|yes| E[One entry at the tail]
    D --> F[Both lists agree]
    E --> G[List and column differ]
    B --> H[Walk reads one list]
    B --> I[Lookup scans one list]
```

</details>

## Where to read next

- [What a row means](../explanations/adjlist-rows.md) for the list of one vertex read closely.
- [What the list costs](../explanations/adjlist-costs.md) for the space and the two operations.
- [Three ways to hold a graph](../comparisons/adjlist-versus-matrix-and-edge-list.md) for the list beside the table and the edge list.
- [The table ledger](../worked-examples/adjlist-ledger.md) for this row's numbers and the practice output.
- [The practice route](../problem-sets/adjlist-practice.md) for the two problems.
- [The guide](../../patterns/adjacency-list-representation.md) for the representation as a template.
- [Chapter 24](../README.md).
