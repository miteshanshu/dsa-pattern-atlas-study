# The practice route

## Two problems, one walk

Both problems read a directed graph with a depth-first walk, and both use the same trick: something is written when a vertex is entered and taken back when the walk returns.

| Problem | Asked | The walk's job |
| --- | --- | --- |
| 797 | every path | build the path and undo |
| 802 | safe vertices | write a verdict per vertex |

## 797 All Paths From Source to Target

A directed acyclic graph held as lists, and the answer is every path from vertex zero to the last vertex.

The walk keeps one path and adds a copy of it when it reaches the last vertex, then removes the vertex it added on the way out. Without the removal, the path would keep growing across branches and the second path would carry the first one's tail.

The official examples answer two paths for four vertices and five paths for five vertices. The second one is the case to read down, because every path ends at the same vertex and the middle differs.

## 802 Find Eventual Safe States

A directed graph held as lists, and the answer is every vertex from which every path ends at a vertex with no outgoing edge.

The walk writes a verdict per vertex: a vertex with no outgoing edges is safe, a vertex whose neighbours are all safe is safe, and a vertex met again while it is still being walked is unsafe. The third rule is the cycle rule, and it is the same mark the plain walk uses, with two extra values.

The official examples answer four safe vertices for seven and one for five. The second example has a cycle through nought, one and two, so only four survives.

## How to read the solutions

Each solution page quotes the part of the compiled source that carries the walk, states the cost, and checks the official examples. Neither problem claims an online verdict.

![Diagram: two uses of one walk](../diagrams/dfs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Lists of neighbours] --> B[Depth-first walk]
    B --> C[797: add the path at the end]
    C --> D[Remove it on the way out]
    B --> E[802: write a verdict]
    E --> F[Cycle means unsafe]
```

</details>

## Where to read next

- [797, every path](../solutions/all-paths-from-source-to-target-797.md).
- [802, the safe vertices](../solutions/find-eventual-safe-states-802.md).
- [The row itself](../notes/05-depth-first-search.md).
- [Chapter 24](../README.md).
