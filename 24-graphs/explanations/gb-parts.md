# Vertices, edges and the two counts

## The two sets

A graph is a set of vertices and a set of edges, and every edge names two of the vertices. Nothing else is needed to describe it: no order, no positions, no distances.

Because both are sets, adding the same vertex twice or the same edge twice does not make the graph bigger. A graph that counted repeats would answer a degree question with a number that depends on how the input was written rather than on what the input describes.

## The degree of a vertex

The degree of a vertex in an undirected graph is the number of edge ends that touch it. In the row's own graph the edges are a to b, b to c and b to d, so the degrees are one for a, three for b, one for c and one for d.

Adding those up gives six, which is twice the three edges. That is not a coincidence: every edge has two ends, so every edge is counted exactly twice in the sum of the degrees. The identity holds for every undirected graph, and it is worth carrying because it turns a count of degrees into a count of edges and back.

## The case that looks wrong

A self-loop is an edge from a vertex to itself. It touches its vertex twice, once as the tail and once as the head, so it adds two to that vertex's degree, not one.

The code keeps that: the row's graph counts an undirected self-loop as two ends. If it counted one, the sum of the degrees would fall short of twice the number of edges, and the identity above would stop holding for a graph that is perfectly ordinary.

## The two problems are the two counts

1791 is the undirected count. A star has one centre joined to every other vertex, so the centre is the only vertex whose degree is the number of vertices minus one. Counting the ends of every edge finds it without building the graph, and a set of edges that is not a star is refused rather than answered.

997 is the directed count. A trust is an edge that leaves the person who trusts and enters the person trusted. The judge is trusted by everyone else and trusts nobody, so the judge is the vertex whose in degree is the number of people minus one and whose out degree is zero.

![Diagram: the two counts, and the identity that holds for each](../diagrams/gb-parts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Edges] --> B[Undirected: two ends per edge]
    A --> C[Directed: one tail and one head]
    B --> D[Degree of a vertex: ends touching it]
    D --> E[Self-loop adds two]
    D --> F[Degrees sum to twice the edges]
    C --> G[Out degree and in degree]
    G --> H[Each sums to the number of edges]
```

</details>

## Where to read next

- [The row itself](../notes/01-graph-basics.md)
- [What a direction changes](gb-directions.md)
- [1791. Find Center of Star Graph](../solutions/find-center-of-star-graph-1791.md)
- [997. Find the Town Judge](../solutions/find-the-town-judge-997.md)
