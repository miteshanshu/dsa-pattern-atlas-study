# Breadth first against the other walks

## The three walks

All three read a graph from one vertex, and they differ only in which waiting vertex is read next. Breadth first takes the oldest, depth first takes the newest, and Dijkstra takes the one with the smallest known distance.

## Side by side

| Walk | Frontier | Answers | Cost |
| --- | --- | --- | --- |
| Breadth first | Queue | Shortest steps | V + E |
| Depth first | Stack | Reachability | V + E |
| Dijkstra | Priority queue | Shortest weight | E log V |

The first two cost the same and answer different questions. Breadth first knows the distance because the queue keeps the levels in order; depth first does not, because the stack dives and the first arrival is not the shortest.

## When the weights are all one

A weighted graph whose weights are all one is an unweighted graph, and Dijkstra on it does the same work as breadth first with a heavier frontier. That is why breadth first is the right first answer to a shortest-path question, and why the weighted version is a later row rather than a different idea.

## What each one is for

A question that says fewest steps, nearest, or the first time something happens is a breadth-first question. A question about a path, a cycle, an ordering, or every possibility is a depth-first question. A question with weights, or with a cost per edge, is a Dijkstra question.

![Diagram: three frontiers](../diagrams/bfs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One source] --> B{Which waits first?}
    B -->|oldest| C[Breadth first]
    B -->|newest| D[Depth first]
    B -->|cheapest| E[Dijkstra]
    C --> F[Shortest steps]
    D --> G[Reachability]
    E --> H[Shortest weight]
```

</details>

## Where to read next

- [The row itself](../notes/04-breadth-first-search.md).
- [What the walk costs](../explanations/bfs-costs.md).
- [The guide](../../patterns/level-order-queue.md).
- [Chapter 24](../README.md).
