# What a direction changes

## One pair, two meanings

The same pair of vertices means two different things depending on the kind of graph. In an undirected graph it is a connection that can be walked both ways. In a directed graph it is a move from one vertex to the other and not back.

The row's own directed graph has the edges a to b, a to c and b to c. Walking a to c is allowed and walking c to a is not, even though both vertices are in the graph and both appear in edges.

## One count becomes two

Because a directed edge cannot be walked backwards, a single number per vertex is no longer enough. Every vertex carries the edges leaving it and the edges entering it.

In the row's directed graph, a has out degree two and in degree zero, b has one of each, and c has out degree zero and in degree two. The out degrees add to three and the in degrees add to three, which is the number of edges: each edge leaves one vertex and enters one vertex.

## Why the code refuses one degree

Asking for the degree of a vertex in a directed graph has no answer, so the code refuses the question instead of guessing which of the two counts was meant. That refusal is the row's own lesson: a number that could be either of two things is not an answer.

The undirected graph keeps the two counts as well, and they are equal there, because an undirected edge was recorded in both directions. The single degree reads the out count, which for an undirected graph is exactly the number of edge ends touching the vertex.

## What this costs later

The difference matters as soon as the chapter starts walking. A breadth-first search over an undirected graph reaches both ends of every edge, and the same search over a directed graph only follows edges forwards. A shortest path that exists in one direction may not exist in the other, and a component of an undirected graph is not the same thing as a strongly connected part of a directed one.

![Diagram: the same pair read in both kinds of graph](../diagrams/gb-directions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Pair of vertices] --> B{Kind of graph}
    B -->|undirected| C[Walked both ways]
    B -->|directed| D[Walked one way only]
    C --> E[One degree]
    D --> F[Out degree]
    D --> G[In degree]
    F --> H[Refuse a single degree]
```

</details>

## Where to read next

- [The row itself](../notes/01-graph-basics.md)
- [Vertices, edges and the two counts](gb-parts.md)
- [997. Find the Town Judge](../solutions/find-the-town-judge-997.md)
