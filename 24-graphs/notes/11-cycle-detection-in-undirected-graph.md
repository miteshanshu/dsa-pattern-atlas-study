# Cycle Detection in Undirected Graph

## What the row asks

The chapter has counted components, walked grids and measured distances. This row asks whether a graph that is given as a list of edges closes back on itself: is there a path that returns to where it started without reusing an edge.

The question has two shapes and the row gives both. A walk answers it by going round and remembering where it came from, and a disjoint set answers it without walking at all, by joining the ends of each edge and refusing an edge whose ends are already joined.

## The edge seen twice

In an undirected graph every edge appears from both of its ends. A walk that treated every visited neighbour as a cycle would report one for any two vertices joined by an edge, which is the mistake the row exists to correct.

The fix is one comparison: a visited neighbour is a cycle only when it is not the vertex the walk arrived from. That is the whole of the walk, and it is why the queue carries a pair, the vertex and its parent, rather than a vertex alone.

## The set that refuses

A disjoint set keeps one group per connected part. Reading the edges in order, an edge whose two ends are already in one group closes a cycle, because a path already joins them and this edge makes a second one.

Nothing is walked and nothing is marked: the answer is a comparison of two group numbers. That is why the set is the shorter of the two answers, and why it is the one a statement about a redundant edge asks for.

![Diagram: detecting a cycle](../diagrams/11-cycle-detection-in-undirected-graph.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Each edge, both ends"] --> B["Visited neighbour?"]
    B --> C["Is it the parent?"]
    C --> D["No: a cycle"]
```

</details>

## The row's code

`UndirectedCycle.hasCycle` walks the graph breadth first with a parent in the queue, `hasCycleByParent` does the same by a recursion that carries the parent down the call stack, `redundantEdge` reads the edges through a disjoint set and answers the first one that closes a cycle, and `networkOperations` counts the groups the set ends with. `Q684` hands its edges to the set, `Q1319` answers one fewer than the number of groups, and `UndirectedCycleDemo` prints the lesson and both official example pairs.

The refusals are the chapter's usual ones: a null or ragged edge list, an endpoint outside the graph, a negative vertex count, and an edge list that holds no cycle at all when one was asked for.

## Where the row sits

This is the eleventh row of chapter 24, and the first that answers a yes or no about a whole graph rather than a number about part of it. The two practice problems take the set's two answers: which edge is redundant, and how many groups have to be joined.
