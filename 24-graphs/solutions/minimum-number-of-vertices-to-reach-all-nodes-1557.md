# 1557. Minimum Number of Vertices to Reach All Nodes

## The statement

A directed graph of n vertices given as its edges, with the promise that a unique smallest set of vertices reaches every vertex. Return that set.

The official examples answer zero and three for six vertices, and zero, two and three for five vertices.

## Hints

A vertex that some edge enters can be reached from the vertex the edge leaves.

A vertex that nothing enters cannot be reached from anywhere, so it has to be in the answer.

So the answer is every vertex with an in degree of zero.

## The solution

One boolean per vertex records whether any edge enters it, and one pass over the edges fills it.

```java
                entered[edge[1]] = true;
```

The answer is then every vertex whose flag is still false.

```java
            if (!entered[vertex]) {
                answer.add(vertex);
            }
```

## Why nothing enters means it must be in the set

Take a vertex with nothing entering it. If it is not in the set, then it must be reached from some vertex in the set, which means some edge enters it, which contradicts the assumption. So it is in every valid set.

Take a vertex with something entering it. Following the edges backwards can only stop at a vertex with nothing entering it, because the graph is finite and acyclic, so that vertex is reachable from a vertex already in the set. So the vertices with nothing entering them are also enough.

## What it costs

One pass over the edges and one over the vertices, so the time is the number of edges plus the number of vertices. The flags need one boolean per vertex, which is one column of the adjacency table rather than the whole table: the question never asks about a pair, so the rest of the cells would be wasted.

![Diagram: one column of the table as the answer](../diagrams/am-solution-1557.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Edges] --> B[Mark the head of each edge]
    B --> C[Column of who is entered]
    C --> D{Entered?}
    D -->|yes| E[Reachable, leave it out]
    D -->|no| F[Add to the answer]
```

</details>

## Where to read next

- [The practice route](../problem-sets/am-practice.md)
- [1462. Course Schedule IV](course-schedule-iv-1462.md)
- [Three ways to hold a graph](../comparisons/am-forms.md)
- [The row itself](../notes/02-adjacency-matrix.md)
