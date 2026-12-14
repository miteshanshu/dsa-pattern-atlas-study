# The peel

[The row itself](../notes/12-cycle-detection-in-directed-graph.md) · [Chapter 24](../README.md)

![Diagram: the peel](../diagrams/dircycle-peel.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Count what points at each vertex"] --> B["Take the ones with none"]
    B --> C["Lower their targets"]
    C --> D["Nothing left: no cycle"]
```

</details>

## Taking what nothing waits on

A vertex with no edge pointing at it cannot be on a cycle, because a cycle would need an edge into it. Taking it out of the graph cannot create a cycle and cannot hide one, so the removal is safe, and every vertex it pointed at loses one waiting edge.

Repeat that until nothing is left to take. If the graph empties, there was no cycle; if some vertices remain, each waits on another that also waits, and a finite set of such waits has to close a loop.

## The count that drives it

The peel keeps one number per vertex: how many edges still point at it. A vertex whose number falls to zero joins the queue of vertices ready to be taken, and taking it lowers the numbers of its targets.

Nothing is marked and nothing is coloured. The counts are the whole state, which is why the peel needs no recursion and no path.

## The order it leaves

The order the vertices are taken in is a topological order: every edge goes from a vertex taken earlier to one taken later, because a vertex is only ready once everything pointing at it has been taken.

That is why the row's second practice problem is answered by the peel rather than by a separate pass. The same walk that decides the cycle question writes the order as a side effect.

## The compiled peel

The compiled peel seeds the queue with the vertices nothing points at and then takes them one at a time:

```java
                if (waiting[vertex] == 0) {
                    ready.addLast(vertex);
                }
            }
            int[] order = new int[vertices];
            int placed = 0;
            while (!ready.isEmpty()) {
                int vertex = ready.pollFirst();
                order[placed++] = vertex;
```

The array is filled as the vertices come out, and the count of placed vertices is the test at the end: a count short of the vertices is a cycle.

## What it costs

One number per vertex, one queue, and each edge followed once, so the time is the graph and the space is linear in the vertices. There is no recursion, so a graph with a very long path costs no stack at all.

That is the trade the two forms make: the colour walk is shorter to write and the peel is safer on a deep graph, and the row's code has both so the trade is visible.
