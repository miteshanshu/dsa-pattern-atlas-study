# 802. Find Eventual Safe States

## The statement

A directed graph held as lists. A vertex is safe when every path from it ends at a vertex with no outgoing edges. Return every safe vertex in ascending order.

The official examples answer four safe vertices for seven and one for five.

## Hints

A vertex with no outgoing edges is safe, and a vertex is safe exactly when all of its neighbours are safe.

A vertex met again while it is still being walked is on a cycle, so it cannot be safe.

A verdict per vertex, written when the walk finishes with it, means no vertex is walked twice.

## The solution

Three states are enough: unknown, safe and unsafe. A vertex is marked unsafe as soon as the walk enters it, so a return to it during the same walk reads as a cycle.

```java
        if (state[vertex] != UNKNOWN) {
            return state[vertex] == SAFE;
        }
```

A vertex that has already been settled answers from its verdict, and a vertex still being walked answers unsafe, because it is the one the walk is inside.

```java
        state[vertex] = UNSAFE;
        for (int next : graph[vertex]) {
            if (!settle(graph, next, state)) {
                return false;
            }
        }
        state[vertex] = SAFE;
```

The final line is the verdict written on the way out: every neighbour was safe, so this vertex is safe too. The answer is built by trying the vertices in order, so it comes out ascending.

## What it costs

Each vertex is settled once and each edge is read once, so the cost is the vertices plus the edges, and the space is one verdict per vertex plus the depth of the recursion.

## The second example read closely

Five vertices: nought points at one, two, three and four; one points at one and two; two points at three and four; three points at nought and four; and four points at nothing. The cycle through nought, one and two makes those three unsafe, and only four survives.

![Diagram: the verdict written on the way out](../diagrams/dfs-solution-802.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Enter a vertex] --> B{Verdict already known?}
    B -->|yes| C[Answer from it]
    B -->|no| D[Mark unsafe]
    D --> E[Walk each neighbour]
    E --> F{All safe?}
    F -->|yes| G[Mark safe]
    F -->|no| H[Stay unsafe]
```

</details>

## Where to read next

- [The row itself](../notes/05-depth-first-search.md).
- [The other practice problem](all-paths-from-source-to-target-797.md).
- [The practice route](../problem-sets/dfs-practice.md).
- [Chapter 24](../README.md).
