# Connected components

[Lesson](../24-graphs/notes/06-connected-components.md) · [Repository](../README.md)

![Diagram: connected components](diagrams/connected-components.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Clue: how many groups does the graph fall into?"] --> B["Loop over the vertices"]
B --> C{"Already labelled?"}
C -->|"yes"| B
C -->|"no"| D["Start a component id"]
D --> E["Walk and label every member"]
E --> B
B --> F["Count is the number of walks"]
```

</details>

## Recognition and preconditions

Use this when a question asks how many separate groups a graph falls into, which group a vertex is in, how big the groups are, or whether two vertices are joined at all. The precondition is an undirected graph, because a path one way is not a path back and a directed graph needs a different question.

The tell in a problem statement is a graph given as pairs or as a matrix with no source vertex named, and a question about groups, provinces, islands, networks or accounts rather than about a path from one place to another.

## Template implementation

The compiled [ConnectedComponents](../24-graphs/src/main/java/atlas/graphs/ConnectedComponents.java) is the template. The outer loop reads every vertex once, a vertex without a label starts a new component, and the walk from it labels the whole component.

```java
        label[source] = id;
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int vertex = queue.pollFirst();
```

The label is written when a vertex enters the walk rather than when it leaves, so a vertex belongs to the component that first reached it. That is what makes one array answer the membership, the count and the sizes.

## Costs and variants

The loop reads every vertex once and the walks together read every entry of every list once, so the time is the vertex count plus the entries. The space is one label per vertex plus the frontier, which holds one component at a time.

Replacing the walk with a disjoint set gives the same count without a label, and keeping a list per component id gives the members rather than only their number. Reading a matrix instead of lists costs the square of the vertex count before any walk starts.

## Failure conditions and alternatives

A directed graph has no components in this sense, so the loop there counts the sets that reach each other, which is a different and harder question. A graph that changes between questions wants a disjoint set, which joins an arriving edge without repeating the walk.

A graph too deep for a recursive walk wants the explicit stack, and a graph too wide for a queue wants nothing at all, because the frontier is one component rather than the whole graph.

## Practice and related patterns

Run the [row's practice pair](../24-graphs/problem-sets/cc-practice.md). Compare [walking against joining](../24-graphs/comparisons/cc-walk-versus-join.md), then read [the outer loop read closely](../24-graphs/explanations/cc-outer-loop.md). The [disjoint set guide](disjoint-set-union.md) is the same answer from the other side.
