# Shortest Path in Unweighted Graph

## What the row asks

A graph where every edge costs the same, and one vertex to start from. How far is every other vertex, and which vertices lie on the shortest way to a chosen one?

Because every edge costs one, the fewest edges and the shortest distance are the same number.

## Why one layer at a time answers it

A breadth-first walk finishes every vertex one step from the source before it looks at anything two steps away. That order is the whole argument: a vertex is written the first time the walk reaches it, and nothing later can reach it in fewer steps, because anything that could has to come through a vertex the walk has already finished.

The walk therefore answers the distance question without comparing candidates. It never asks which of two routes is shorter; it simply arrives in order.

## Three answers from one walk

The same walk answers three questions, and the difference is only what gets written down.

- The distance of every vertex: a number per vertex, with a marker for the ones no path reaches.
- One shortest path to a target: the vertex each arrival came from, walked back from the target.
- The vertices grouped by layer: the rounds the walk made, which is the shape of the graph seen from the source.

## Where the technique is taught

The walk itself is taught in [Breadth-first search](../../patterns/breadth-first-search.md), which covers the queue, the visited mark and the level order. This page is the application of that walk to distance and to the path, and a reader who wants the technique from first principles should start there.

## The row's code

`ShortestPath.distances` answers the distance of every vertex, `ShortestPath.path` answers one shortest path by walking the parents back, and `ShortestPath.layers` groups the vertices by distance. `Q127` walks a graph it never builds, and `Q1129` carries the colour of the arriving edge in the state. `ShortestPathDemo` prints the lesson and both official examples.

## Where the row sits

This is the sixteenth row of chapter 24. The rows before it asked whether a graph could be ordered or closed; this one asks how far apart two of its vertices are, which is the first question in the chapter whose answer is a number.
![Diagram: one source, one walk, three answers](../diagrams/16-shortest-path-in-unweighted-graph.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["One source, every edge costs one"] --> B["Walk one layer at a time"]
    B --> C["The distance array marks what is seen"]
    C --> D["The path is the parent chain"]
```

</details>
