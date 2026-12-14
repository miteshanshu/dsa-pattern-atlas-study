# Topological Sorting

## What the row asks

The last three rows asked whether a walk comes back to where it started. This row asks a different question about the same edges: can the vertices be written in a line so that every edge points forward along it?

A line like that is a topological order, and it exists exactly when the graph has no cycle. The row builds one two ways, and the two ways disagree about almost everything except the answer.

## The order as a promise

An edge from one vertex to another is a promise that the first comes before the second. An order keeps every promise at once, which is what makes it useful: a build system, a course plan and a spreadsheet all ask for one.

A cycle is a set of promises that cannot all be kept, because each vertex would have to come before itself. So a graph with a cycle has no order, and the row's two methods both answer an empty array rather than a partial line.

## Two ways to build one

Kahn's algorithm works from the front. A vertex that nothing points at can go first, because no promise stops it. Take it, remove it, and see which vertices are now free; repeat. The order is the order vertices become free, and a cycle is what is left when nothing becomes free.

The depth-first way works from the back. Finish a vertex only after everything it points at has finished, and the finishing order has every edge pointing backwards; reverse it and every edge points forwards. The two methods therefore produce different lines for the same graph, and both are correct.

![Diagram: two ways to build an order](../diagrams/14-topological-sorting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A graph with edges"] --> B["Kahn: take what nothing waits on"]
    A --> C["Postorder: finish, then reverse"]
    B --> D["An order, or nothing on a cycle"]
    C --> D
```

</details>

## Where cycles show up

Kahn's method notices a cycle by counting: if fewer vertices come free than the graph holds, the ones left are all waiting on each other. The postorder method notices it during the walk: an edge back to a vertex still on the current path closes a loop.

Both are the same fact read at different moments, which is why the row checks one against the other and against a third, independent computation.

## The row's code

`TopoSort.kahnOrder` keeps a count of the edges still pointing at each vertex and takes the ones whose count is zero; `TopoSort.postorderOrder` finishes a vertex after everything it points at and reverses the finishing order; `TopoSort.isOrder` checks a line against the edges. `Q310` peels a tree's leaves to find its middle, `Q851` peels the richer graph and reads the order forward, and `TopoSortDemo` prints the lesson and both official example sets.

## Where the row sits

This is the fourteenth row of chapter 24. It is the first row in the chapter whose answer is not a yes or a no but a whole line, and the two practice problems show what a line is worth: a tree's middle, and a person's quietest richer neighbour.
