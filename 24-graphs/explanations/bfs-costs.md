# What the walk costs

## The time

Every vertex enters the queue once, so the walk takes one vertex out per vertex. Every stored entry is read once, when its vertex leaves the queue, so the walk reads one entry per edge.

The cost is therefore the vertex count plus the entries of the lists, written as V plus E, and it does not depend on the order the vertices are visited in.

## The space

The queue holds at most one level plus the level being built, so on a wide graph it holds a large share of the vertices and on a deep thin graph only a few. The mark array is one boolean per vertex, and the distance array is one number per vertex.

That is the difference from the depth-first walk of the next row, whose frontier is a stack that holds a path rather than a level: on a wide graph the stack is short and the queue is long, and on a deep graph it is the other way round.

## Against the table and the lists

On a graph held as a table, reading the neighbours of one vertex is a whole row, so the walk costs the square of the vertex count whether or not edges exist. On a graph held as lists it costs the entries, which is why the walk follows the list representation in this chapter rather than the table.

## When the walk is wasted

A question about one pair only, with no distance asked, is answered by a scan of one list or one cell. A question about a single component on a graph that arrives as an edge list needs no distance at all, only a mark.

The walk earns its cost when the question is a distance, a level, a shortest number of steps, or a reachability question whose answer is yes and which stops at the first arrival.

![Diagram: what the walk pays for](../diagrams/bfs-costs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One entry per vertex] --> C[Time V plus E]
    B[One read per entry] --> C
    D[Queue holds a level] --> E[Space V]
    F[Marks and distances] --> E
```

</details>

## Where to read next

- [The row itself](../notes/04-breadth-first-search.md).
- [The queue read closely](bfs-queue.md).
- [Breadth first against the other walks](../comparisons/bfs-versus-dfs-and-dijkstra.md).
- [Chapter 24](../README.md).
