# The practice route

## What the pair is for

This row counts rather than searches, so a pair that searched would teach a later row twice. The pair takes the two counts instead: an undirected degree, and a pair of directed degrees read together.

## 1791. Find Center of Star Graph

A star graph is given as its edges, and the centre is the one vertex joined to every other. Counting the two ends of every edge gives each vertex its degree, and the centre is the only vertex whose degree is the number of vertices minus one.

The number of vertices is the number of edges plus one, so the answer is read from the counts alone: no graph is built and no adjacency is kept. A set of edges that does not give one vertex that degree is refused rather than answered.

## 997. Find the Town Judge

A trust is a directed edge, and the judge is the vertex trusted by everyone else and trusting nobody. That is one in degree and one out degree read together, which is why this problem cannot be answered from a single count per person.

Both counts are kept in arrays, and the judge is found in one pass over the people after one pass over the trusts.

## Why these two and not the obvious pair

The obvious pair for a chapter on graphs is a search, and the searches have their own rows later in the chapter. 1791 and 997 are the two free problems whose whole answer is the counts this row teaches, one undirected and one directed, and neither appeared in the atlas before this row.

## What it costs

1791 costs one pass over the edges to count the ends and one pass over the vertices to find the largest count, so the time is the number of edges plus the number of vertices. 997 costs one pass over the trusts and one pass over the people. Both keep one entry per vertex, so the space is the number of vertices.

![Diagram: the two counts the pair reads](../diagrams/gb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Edges] --> B[1791: count both ends]
    A --> C[997: count tail and head]
    B --> D[Degree per vertex]
    C --> E[In degree and out degree]
    D --> F[The one with the largest]
    E --> G[The one with in n-1 and out 0]
```

</details>

## Where to read next

- [The row itself](../notes/01-graph-basics.md)
- [1791. Find Center of Star Graph](../solutions/find-center-of-star-graph-1791.md)
- [997. Find the Town Judge](../solutions/find-the-town-judge-997.md)
- [The counts ledger](../worked-examples/gb-ledger.md)
