# 797. All Paths From Source to Target

## The statement

A directed acyclic graph held as lists, where the list of a vertex holds the vertices it points to. Return every path from vertex zero to the last vertex, in the order the walk finds them.

The official examples answer two paths for four vertices and five paths for five vertices.

## Hints

The graph already arrives in the shape an adjacency list would have, so nothing has to be built.

The walk keeps one path as a list and adds a copy of it whenever it reaches the last vertex.

Taking the last vertex back off the path on the way out is what lets the same vertex sit on another path later.

## The solution

The walk records the path when it arrives at the last vertex, and otherwise follows each neighbour in turn.

```java
        if (vertex == graph.length - 1) {
            found.add(List.copyOf(path));
            return;
        }
```

The copy matters: the path list is changed after this point, so adding the list itself would leave every answer holding the same, final, path.

```java
        for (int next : graph[vertex]) {
            path.add(next);
            walk(graph, next, path, found);
            path.remove(path.size() - 1);
        }
```

The removal after the call is the undo. It is what makes the next neighbour start from the same prefix rather than from the tail of the path just finished.

## What it costs

The walk reads each edge once, so the cost is the edges plus the work of copying each path, and the space is the depth of the recursion plus the paths themselves. The paths can be exponential in the vertex count, which is why the answer is returned rather than counted.

![Diagram: the path built and taken back](../diagrams/dfs-solution-797.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Path holds 0] --> B{At the last vertex?}
    B -->|yes| C[Copy the path into the answer]
    B -->|no| D[Add a neighbour]
    D --> E[Walk from it]
    E --> F[Remove it again]
    F --> D
```

</details>

## Where to read next

- [The row itself](../notes/05-depth-first-search.md).
- [The other practice problem](find-eventual-safe-states-802.md).
- [The practice route](../problem-sets/dfs-practice.md).
- [Chapter 24](../README.md).
