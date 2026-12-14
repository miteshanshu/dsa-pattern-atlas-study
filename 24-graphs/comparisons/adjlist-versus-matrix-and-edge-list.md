# Three ways to hold a graph

A graph can be held as its edges, as a table of cells, or as a list of neighbours per vertex. The three differ in what they cost and in what they make easy, and this row's place is the third.

| Form | Space | Lookup | Walk |
| --- | --- | --- | --- |
| Edge list | edges | edges | edges |
| Table | n squared | one cell | n cells |
| Neighbour list | edges | one list | neighbours |

## The edge list

The edges themselves, as pairs. It costs exactly the number of edges and answers a count question in one pass, which is why the practice of the first row read it directly.

An edge lookup costs a scan of every edge, so a graph asked about its edges often wants one of the other two.

## The table

One cell per ordered pair, so a lookup is constant and a walk reads a whole row. The space is the square of the vertex count, which is why it suits dense graphs and small graphs, and why the transitive closure of the previous row's first problem is at home in it.

## The neighbour list

One list per vertex, holding only the vertices it is joined to. The space is the number of entries, a walk costs the size of the neighbourhood, and an edge lookup costs a scan of one list.

This is the form the rest of the chapter uses. Every walk that follows reads the neighbours of a vertex and nothing else, so the list is what those walks are built on.

## Which one

The question decides. Counting something over all the edges wants the edge list. Asking many pair questions wants the table. Walking the graph wants the neighbour list, which is why the rows after this one hold the graph this way.

![Diagram: the three forms and what each costs](../diagrams/adjlist-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Graph] --> B[Edge list]
    A --> C[Table of cells]
    A --> D[Neighbour list]
    B --> E[Space: edges]
    C --> F[Space: n squared]
    D --> G[Space: entries]
    E --> H[Lookup: scan]
    F --> I[Lookup: one cell]
    G --> J[Lookup: scan a row]
```

</details>

## Where to read next

- [The row itself](../notes/03-adjacency-list.md)
- [What a row means](../explanations/adjlist-rows.md)
- [What the list costs](../explanations/adjlist-costs.md)
- [The table ledger](../worked-examples/am-ledger.md) for the row before this one
