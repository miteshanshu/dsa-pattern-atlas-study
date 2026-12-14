[Patterns](../README.md) | [Repository root](../README.md)

# Kahn's peel

## Central idea and why it works

A vertex with no edge pointing at it cannot be on a cycle, because a cycle would need an edge into it. Taking such a vertex out of the graph is safe: it cannot create a cycle and cannot hide one, and every vertex it pointed at loses one waiting edge. Repeat until nothing is left to take.

If every vertex is taken, the order they were taken in is a topological order and the graph has no cycle. If some vertices remain, each waits on another that also waits, and a finite set of such waits closes a loop. The peel therefore answers the cycle question and writes the order in the same pass.

The rules:

- Count, for every vertex, how many edges point at it.
- Queue every vertex whose count is zero, and take them one at a time.
- Lower the count of every vertex the taken one points at, and queue it when the count reaches zero.
- Keep the order the vertices come out in; that order respects every edge by construction.
- Compare the number taken with the number of vertices, and answer an empty order when the counts differ.

## Complexity and when to choose it

Each vertex is taken once and each edge followed once, so the time is the vertices plus the edges. The space is one count per vertex, one queue and the order, and there is no recursion at all.

Choose it when a topological order is wanted, when the graph may be deep, or when the answer is a count of what can be finished before the graph stalls. Choose the colour walk when the graph is given as adjacency lists and only a yes or no is wanted, because it needs no incoming counts and no second pass.

## Template implementation

The compiled peel, verbatim: the queue is seeded with the vertices nothing points at, and the order is filled as they come out.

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

## Where it goes wrong

- Counting outgoing edges instead of incoming ones, which peels the sinks and answers the reverse order.
- Answering the partial order when the counts differ, instead of an empty order, which the statement reads as a valid answer.
- Lowering a vertex's count when it is queued rather than when its predecessor is taken, so a vertex with two prerequisites is queued too early.
- Forgetting the self-loop, whose vertex has a count of one and is never ready, which is the smallest cycle a graph can hold.
- Building the counts from one direction of the edge and the adjacency from the other, which peels a graph nobody drew.
- Reading the order as unique, when several orders respect the same edges and a statement accepts any of them.

![Diagram: the pattern in three steps](diagrams/kahn-topological-peel.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count incoming edges"]
 A --> B["Take the zeros"]
 B --> C["Full order means no cycle"]
```

</details>
