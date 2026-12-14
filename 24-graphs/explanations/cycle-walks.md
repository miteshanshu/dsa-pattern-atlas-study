# Two walks, one answer

[The row itself](../notes/11-cycle-detection-in-undirected-graph.md) · [Chapter 24](../README.md)

![Diagram: two walks, one answer](../diagrams/cycle-walks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Same graph"] --> B["Queue with a parent"]
    A --> C["Recursion with a parent"]
    B --> D["The same answer"]
    C --> D
```

</details>

## The question does not care about order

A breadth-first walk reaches a vertex by the shortest route and a depth-first walk goes as far as it can first. For a distance question the difference matters, and for a cycle question it does not: both reach every vertex of a component, and both see every edge from both ends.

That is why the row can answer the same question twice with the same test. The walk's order changes which edge is found first, not whether one exists.

## The queue and the stack

The queue holds one ring and carries a pair per vertex. The recursion holds the current path and carries the parent in the frame. On a graph whose longest path is long, the recursion's stack is the risk and the queue's ring is not, which is the same trade the chapter's grid rows made.

The row's code has both because a reader who has seen only one of them tends to think the parent is a property of the queue. It is a property of the test.

## The early return

Both forms return as soon as the comparison succeeds, so a graph with a cycle near the start is answered in a few steps and a graph without one costs the whole component. That asymmetry is worth knowing when the graph is large and the answer is usually yes.

The disjoint set has the same asymmetry in the other direction: it reads the edges in order and stops at the first one that closes a cycle, so it never builds the graph at all.

## When to choose which

Choose the walk when the graph is given as adjacency lists and the question is about reachability as well as cycles, because the walk answers both in one pass. Choose the recursion when the graph is known to be shallow. Choose the set when the graph is given as an edge list and the question is which edge is redundant or how many parts there are, because the set answers those without a graph at all.

The row's two practice problems are the set's two shapes, and the walk is the row's lesson because it is the form a reader meets first.
