# Kahn's algorithm: take what nothing waits on

## The rule

Keep a count for every vertex: how many edges still point at it. A vertex whose count is zero has nothing left to wait for, so it can go next. Take it, write it down, and lower the count of every vertex it points at. Whatever reaches zero joins the queue.

The queue is the whole algorithm. No recursion, no colours, no path to remember.

## Why the count is enough

The count is the number of promises not yet kept. A vertex whose promises are all kept is free, and a vertex whose count never reaches zero is waiting on something that is waiting too, which in a finite graph closes a loop.

That is why a cycle shows up as a shortfall rather than as an error: the queue empties, and vertices remain.

## The loop

```java
        while (!ready.isEmpty()) {
            int vertex = ready.pollFirst();
            order[taken++] = vertex;
            for (int next : out.get(vertex)) {
                if (--waiting[next] == 0) {
                    ready.addLast(next);
                }
            }
        }
```

![Diagram: the count drops to zero](../diagrams/topo-kahn.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Count every incoming edge"] --> B["Zero? It is free"]
    B --> C["Take it, lower its targets"]
    C --> D["New zeros join the queue"]
```

</details>

## What the order looks like

Among vertices that are free at the same moment, any order works, so the algorithm's answer depends on the order the queue is fed. Feeding vertices by number gives the smallest line in the common case, which is what the tests pin down.

## The shortfall

When the loop ends, `taken` is the number of vertices written. If it is smaller than the graph, the rest were never free, and the row answers an empty array because a partial line keeps only some of the promises.

## Where it goes wrong

- Lowering a count before the vertex is taken, so a vertex joins the queue twice.
- Answering the partial line on a cycle, which a caller reads as a valid order.
- Forgetting a vertex with no edges at all, which is free from the start and belongs in the queue.
- Counting both directions of an edge in a directed graph, which makes every vertex look busy.
