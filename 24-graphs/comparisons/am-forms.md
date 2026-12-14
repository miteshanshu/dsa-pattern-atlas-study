# Three ways to hold a graph

A graph can be held as its edges, as a table of cells, or as a list of neighbours per vertex. The three differ in what they cost and in what they make easy, and the row after this one takes the list.

| Form | Space | Edge lookup | Walk |
| --- | --- | --- | --- |
| Edge list | edges | edges | edges |
| Table | n squared | one cell | n cells |
| Neighbour list | edges | one list | neighbours |

## The edge list

The edges themselves, as pairs. It costs exactly the number of edges and it answers a count question in one pass, which is why both practice problems of the previous row read it directly.

An edge lookup costs a scan, so a graph that is asked about its edges often wants one of the other two.

## The table

One cell per ordered pair, so a lookup is constant and a walk reads a whole row. The space is the square of the vertex count, which is why it suits dense graphs and small graphs, and why the transitive closure of 1462 is at home in it.

## The neighbour list

One list per vertex, holding only the vertices it is joined to. The space is the number of edges, a walk costs the size of the neighbourhood, and an edge lookup costs a scan of one list.

## Which one

The question decides. Counting something over all the edges wants the edge list. Asking many pair questions wants the table. Walking the graph, which is what every remaining row of this chapter does, wants the neighbour list.

![Diagram: the three forms and what each one buys](../diagrams/am-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Graph] --> B[Edge list]
    A --> C[Table of cells]
    A --> D[Neighbour list]
    B --> E[Space: edges]
    C --> F[Space: n squared, lookup one cell]
    D --> G[Space: edges, walk neighbours]
```

</details>

## Where to read next

- [The row itself](../notes/02-adjacency-matrix.md)
- [What the table costs](../explanations/am-costs.md)
- [What a cell means](../explanations/am-cells.md)
- [The table ledger](../worked-examples/am-ledger.md)
