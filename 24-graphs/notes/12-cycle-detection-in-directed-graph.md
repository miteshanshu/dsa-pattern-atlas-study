# Cycle Detection in Directed Graph

## What the row asks

The last row asked whether an undirected graph closes on itself, and its answer rested on the parent: a visited neighbour was a cycle only when it was not where the walk came from. This row asks the same question of a directed graph, and the parent exception stops working.

A directed edge is stored once, from its tail to its head, so the vertex a walk came from is not automatically a neighbour of the vertex it reached. A visited neighbour really can close a cycle here, and the walk needs a second piece of state to tell a cycle from a path that merely meets an earlier vertex.

## Three colours

The walk paints each vertex as it goes. White is unvisited, grey means the vertex is on the path the walk is currently walking, and black means the walk has finished with it and left.

A grey neighbour is a cycle, because the walk is standing on a path that already contains it. A black neighbour is not, because the walk left that vertex by finishing it, and an edge to it is an edge to somewhere already explored. The colour is the whole of the difference between the two rows.

## The peel

The second form asks the question the other way round. A vertex with nothing pointing at it cannot be part of a cycle, so it can be taken and removed, which lowers the count of every vertex it points at, and the process repeats.

If every vertex is taken, the order they were taken in is a topological order and there is no cycle. If some vertices are never taken, each of them waits on another that also waits, and that is a cycle. The peel therefore answers both questions the row's practice problems ask.

![Diagram: detecting a directed cycle](../diagrams/12-cycle-detection-in-directed-graph.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A directed edge, once"] --> B["Paint the vertex grey"]
    B --> C["Grey neighbour?"]
    C --> D["Yes: a cycle"]
```

</details>

## The row's code

`DirectedCycle.hasCycle` colours its vertices and recurses, `topologicalOrder` peels with a queue of the vertices nothing points at, and `hasCycleByPeel` reads the same peel as a yes or no. `Q207` turns each prerequisite pair into the edge it means and asks for a cycle, `Q210` answers the peel's order, and `DirectedCycleDemo` prints the lesson and both official example pairs.

The refusals are the chapter's usual ones: a null or ragged edge list, an endpoint outside the graph, and a negative vertex count.

## Where the row sits

This is the twelfth row of chapter 24, and the pair to the eleventh. The two rows say the same sentence about two kinds of graph and the difference is one colour, which is why they are read together: an undirected graph needs a parent, a directed graph needs a state.
