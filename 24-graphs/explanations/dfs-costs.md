# What the walk costs

## The time

Every vertex is entered once, because the mark is set on entry, and every stored entry is read once, when its vertex is entered. The walk therefore costs the vertex count plus the entries of the lists, the same as the breadth-first walk of the previous row.

The cost does not depend on the order the neighbours happen to sit in, and it does not depend on the shape of the graph: a chain and a star of the same size cost the same.

## The space

The frontier is the difference. Breadth first keeps a queue whose size is a level, and depth first keeps a stack whose size is the longest path the walk is following, so a wide graph is cheap here and a deep graph is expensive.

The recursive form spends the call stack on that path, and that is a real limit: a chain of a hundred thousand vertices does not fit in a default stack, while the same chain is nothing to a breadth-first queue.

## Against the other walks

| Walk | Frontier | Space |
| --- | --- | --- |
| Breadth first | Queue | One level |
| Depth first | Stack | One path |
| Dijkstra | Priority queue | Every vertex |

The first two cost the same in time and differ only in what they answer and what they hold while answering.

## When the walk is wasted

A question about a distance wants the queue, not the stack: depth first reaches a vertex by some path, not the shortest one, so it cannot answer how far without extra work.

A question about one pair only, with no order asked, needs neither walk: a scan of one row or one cell is enough, and the walk earns its cost when the question is about every vertex reachable, an order of finishing, or a path that has to be built.

![Diagram: what each walk holds](../diagrams/dfs-costs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One entry per vertex] --> C[Time V plus E]
    B[One read per entry] --> C
    D[Stack holds a path] --> E[Space is the depth]
    F[Queue holds a level] --> G[Space is the width]
```

</details>

## Where to read next

- [The row itself](../notes/05-depth-first-search.md).
- [The recursion read closely](dfs-recursion.md).
- [The stack read closely](dfs-stack.md).
- [Chapter 24](../README.md).
