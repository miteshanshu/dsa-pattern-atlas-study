# 1791. Find Center of Star Graph

## The statement

An undirected star graph has one centre joined to every other vertex, and it is given as its list of edges. Return the centre.

The official examples answer two for the edges one to two, two to three and four to two, and one for the edges one to two, five to one, one to three and one to four.

## Hints

A star has one centre, and every edge touches it.

So the centre is the vertex whose degree is the number of vertices minus one.

The number of vertices is the number of edges plus one, so the answer can be read from the counts of the edge ends alone.

## The solution

Each edge adds one to the count of each of its two ends. The guards around these two lines refuse a null edge, an edge that does not join two different vertices, and a set of edges whose largest count is not the number of vertices minus one.

```java
            degree.merge(edge[0], 1, Integer::sum);
            degree.merge(edge[1], 1, Integer::sum);
```

The largest count is then the centre, and it is accepted only when it is the number of vertices minus one. A set of edges that gives nobody that degree is not a star and is refused.

## Why the largest count is the answer

In a star every edge touches the centre, so the centre's degree is the number of edges, which is the number of vertices minus one. Every other vertex is touched by exactly one edge, the one joining it to the centre, so its degree is one. The centre is therefore the only vertex at the largest degree, and checking that the largest degree is the expected one is what separates a star from any other list of edges.

## What it costs

One pass over the edges counts the ends and one pass over the vertices finds the largest count, so the time is the number of edges plus the number of vertices. The map holds one entry per vertex, so the space is the number of vertices.

![Diagram: counting ends to find the centre](../diagrams/gb-solution-1791.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Edges] --> B[Add one to each end]
    B --> C[Count per vertex]
    C --> D[Largest count]
    D --> E{Equals vertices minus one?}
    E -->|yes| F[That vertex is the centre]
    E -->|no| G[Refuse, not a star]
```

</details>

## Where to read next

- [The practice route](../problem-sets/gb-practice.md)
- [997. Find the Town Judge](find-the-town-judge-997.md)
- [Vertices, edges and the two counts](../explanations/gb-parts.md)
- [The row itself](../notes/01-graph-basics.md)
