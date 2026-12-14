# The practice route

## What the pair is for

This row is a representation, so the pair shows the lists doing two different jobs rather than repeating the previous row's counts. One problem builds the lists from an edge list and then reads them; the other starts from lists and copies them.

## 1971. Find if Path Exists in Graph

The input is a vertex count and the edges as pairs, which is the shape a graph arrives in when nobody has stored it yet. The first thing the answer needs is therefore the lists: one pass over the pairs, and each pair adds an entry to two rows.

The question is then whether two vertices are joined by a path, and the honest answer walks the lists. The walk is the next two rows' subject, so here it is only the reader of the lists, and the row says so.

## 133. Clone Graph

The input is already lists: every node carries its value and the nodes it is joined to. The copy has to be a copy of the structure, so every node is created again and then every list is filled with the copies.

That is the one thing only a list representation asks you to do. A table would be copied by copying its cells; a list is copied by copying the nodes first and then the entries, and the order matters, because an entry has to point at a copy rather than at an original.

## Why these two

Both are free and both are new to the atlas. Together they are the two directions a list is used in: built from pairs and then read, and copied from lists into lists. Neither repeats a pick already used in this chapter.

## What it costs

1971 costs one pass over the pairs to build the lists and then the entries of the component it walks, so the whole answer is linear in the input. 133 costs one visit per node and one entry per neighbour, so it is linear in the graph it copies, with a map from a value to its copy as the only extra space.

![Diagram: building the lists, then reading or copying them](../diagrams/adjlist-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Pairs] --> B[Build the lists]
    B --> C[Walk from the source]
    C --> D[1971: one answer]
    A --> E[Lists already given]
    E --> F[Copy every node]
    F --> G[Copy every entry]
    G --> H[133: a new graph]
```

</details>

## Where to read next

- [The row itself](../notes/03-adjacency-list.md)
- [1971. Find if Path Exists in Graph](../solutions/find-if-path-exists-in-graph-1971.md)
- [133. Clone Graph](../solutions/clone-graph-133.md)
- [The list ledger](../worked-examples/adjlist-ledger.md)
