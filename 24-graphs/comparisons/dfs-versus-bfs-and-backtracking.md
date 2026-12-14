# Depth first against the other walks

## Three walks and one idea

Breadth first, depth first and backtracking all read a graph from one vertex, and all three mark what they have entered. They differ in what the frontier holds and in what happens when the walk backs up.

| Walk | Frontier | Answers |
| --- | --- | --- |
| Breadth first | Queue | Shortest steps |
| Depth first | Stack | Reach and order |
| Backtracking | Stack plus undo | Every choice |

## Where depth first earns its place

A question about what is reachable, what finishes before what, or what sits below a vertex is a depth-first question. The postorder is the part that answers the last two, because everything below a vertex is read before the vertex itself.

Depth first also answers whether a graph has a cycle, by meeting a vertex that is still being walked, and that is the same mechanism that finds the unsafe vertices in this row's second problem.

## Where it stops

Depth first cannot answer a distance, because the first path it finds is not the shortest. It also cannot answer a question that needs every path in a large graph, because the number of paths is not the size of the graph.

Backtracking is depth first with a record of the choice made at each vertex and an undo when the walk returns. The two problems of this row use exactly that: the path is built on the way in and taken back on the way out.

![Diagram: three frontiers](../diagrams/dfs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One source] --> B{What does the frontier hold?}
    B -->|a level| C[Breadth first]
    B -->|a path| D[Depth first]
    B -->|a choice| E[Backtracking]
    C --> F[Shortest steps]
    D --> G[Reach and order]
    E --> H[Every path]
```

</details>

## Where to read next

- [The row itself](../notes/05-depth-first-search.md).
- [What the walk costs](../explanations/dfs-costs.md).
- [The recursion guide](../../patterns/recursive-dfs.md).
- [Chapter 24](../README.md).
