# Four readings of an edge

An edge is a pair of vertices, and the pair can be written in four ordinary ways. The kind of graph and the way the edge is recorded decide what it counts as.

| Form | What it counts | Example |
| --- | --- | --- |
| Undirected | one at each end | a to b |
| Directed | out one, in one | a to b |
| Self-loop | two at one vertex | a to a |
| Repeated | nothing | a to b twice |

## The first row

An undirected edge is a connection. It can be walked either way, it counts once at each end, and a graph that records it once still answers both directions, because the code stores the pair in both directions while the edge itself is one edge.

## The second row

A directed edge is a move. It counts once as a departure from its tail and once as an arrival at its head, and the two counts belong to different vertices. The pair a to b and the pair b to a are two different edges in a directed graph, and both can exist at once.

## The third row

A self-loop is the case that decides whether a degree count is honest. Its two ends are the same vertex, so it touches that vertex twice and adds two to its degree. The code counts it that way, which is what keeps the sum of the degrees equal to twice the number of edges.

## The fourth row

A repeated pair is not a second edge. A graph is a set of edges, so the repeat is refused and changes nothing, including the degrees. A graph that counted repeats would answer the same question differently depending on how the input was written.

![Diagram: four readings of one pair of vertices](../diagrams/gb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Pair of vertices] --> B[Undirected]
    A --> C[Directed]
    A --> D[Self-loop]
    A --> E[Repeated]
    B --> F[One edge, both ways]
    C --> G[Two counts, two vertices]
    D --> H[Two ends, one vertex]
    E --> I[Same edge, no change]
```

</details>

## Where to read next

- [The row itself](../notes/01-graph-basics.md)
- [Vertices, edges and the two counts](../explanations/gb-parts.md)
- [What a direction changes](../explanations/gb-directions.md)
- [The counts ledger](../worked-examples/gb-ledger.md)
