# 2685. Count the Number of Complete Components

## The statement

A vertex count and an undirected edge list. A connected component is complete when there is an edge between every pair of its vertices. Say how many components are complete.

The official examples answer three for six vertices in one triangle, one pair and one lone vertex, and one for six vertices where the second component of three vertices is missing the edge between its two outer vertices.

## Hints

The components come out of one walk per unvisited vertex, and the walk can collect the members as it goes.

A component of k vertices has k times k minus one over two pairs, so a complete component holds exactly that many edges.

Counting edge ends and halving gives the edge count of a component without a second structure, because every edge inside the component contributes two ends.

## The solution

Each component is read with the same queue as the row's lesson, and the walk hands back its members so the arithmetic has something to work on.

```java
            for (int vertex : members) {
                ends += graph.outDegree(vertex);
            }
```

The degree of a vertex is the number of entries in its list, and every edge inside the component is counted twice, once at each end, so half of the total is the edge count.

```java
            int size = members.size();
            int pairs = size * (size - 1) / 2;
            if (ends / 2 == pairs) {
                complete++;
            }
```

The comparison is exact rather than a bound: a component cannot hold more edges than the pairs of its vertices without repeating an edge, and the graph refuses a repeated edge, so equality is the whole test.

## What it costs

Every vertex enters a walk once and every entry is read once, so the walks together cost the vertices plus the entries. The space is the lists, one mark per vertex and the queue, and the members of one component at a time.

## The second example read closely

Six vertices and five edges: a triangle on nought, one and two, and a path three to four and three to five. The triangle holds three pairs and three edges, so it is complete. The other component holds three vertices and two edges, so it is not, and the answer is one.

![Diagram: one walk, then a count of pairs](../diagrams/bfs-solution-2685.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Unvisited vertex] --> B[Walk its component]
    B --> C[Collect members]
    C --> D[Sum the degrees]
    D --> E[Halve for edges]
    E --> F{Equals the pairs?}
    F -->|yes| G[Complete]
    F -->|no| H[Not complete]
```

</details>

## Where to read next

- [The row itself](../notes/04-breadth-first-search.md).
- [The other practice problem](the-time-when-the-network-becomes-idle-2039.md).
- [The practice route](../problem-sets/bfs-practice.md).
- [Chapter 24](../README.md).
