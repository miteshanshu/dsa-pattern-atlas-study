# The parent exception

[The row itself](../notes/11-cycle-detection-in-undirected-graph.md) · [Chapter 24](../README.md)

![Diagram: the parent exception](../diagrams/cycle-parent.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Take a vertex"] --> B["Its neighbours"]
    B --> C["Unvisited: carry the parent"]
    C --> D["Visited: compare the parent"]
```

</details>

## Why a visited neighbour is not enough

Every edge of an undirected graph is stored twice, once from each end. A walk that started at one vertex and took its only edge would arrive at the other vertex, see the first one already visited, and report a cycle that is really one edge.

The parent is what tells the two apart. The vertex the walk arrived from is always visited, and it is never a cycle, because the edge back to it is the edge the walk just used.

## What the walk carries

The queue carries a pair rather than a vertex: the vertex, and the vertex it was reached from. That pair is the whole state the test needs, and it is why the walk is written with an array of two numbers rather than a single one.

A recursion carries the same pair for free, because the parent is the caller's frame. That is the one place where the recursion is simpler than the queue, and the row's code has both so the difference can be read.

## The test in the compiled walk

The row's walk compares a visited neighbour against the parent and reports a cycle for anything else:

```java
            } else if (next != parent) {
                return true;
            }
```

Nothing else in the walk is unusual. Cells are marked when they are queued, the ring order is irrelevant here because the question is not a distance, and the walk returns as soon as the comparison succeeds.

## What the exception costs

Nothing in time and nothing in space: the pair is one extra number in the queue, and the comparison is one per edge. The alternative, deleting edges as they are walked, needs a structure the statement does not give and mutates the graph.

The exception also explains the second row of this kind: a directed graph cannot use it, because there a visited neighbour really is a cycle even when it is the parent. That row is later in the chapter and it is the reason this one is stated for undirected graphs.
