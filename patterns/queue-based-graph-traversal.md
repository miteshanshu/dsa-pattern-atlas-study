[Patterns](../README.md) | [Repository root](../README.md)

# Queue-Based Graph Traversal

## Central idea and why it works

A graph is a set of cities joined by roads, and a queue hands things out in the order they arrived. Put the start city in the queue, and take each city out and queue its unvisited neighbours behind it. Because the queue is first in, first out, every city one road from the start comes out before any city two roads away, so the walk spreads outwards one layer at a time.

That layering is the reason the first distance a city receives is its shortest: any shorter route would have to come from a city that was taken earlier, and that city would already have queued it.

The rules:

- Queue the start with distance zero and mark it before anything else is queued.
- Take the city at the front and read every road from it.
- Mark a neighbour as it is queued and give it the distance of the city that found it plus one, so no city is queued twice.
- Stop when the queue is empty, because every city that can be reached has been reached.
- Leave every city that was never queued at `-1`, which is the answer for a city no route leads to.

## Complexity and when to choose it

Each city is queued once and taken once, and each road is read once from each of its two ends, so a walk over `n` cities and `m` roads costs `n + 2m` reads, which is linear in the size of the graph. The space is one distance and one mark per city plus a queue that never holds more than one layer.

Choose it when every road costs the same and the question is how few roads away something is, or which cities a start can reach at all. Choose a weighted shortest-path walk when roads carry different costs, and a stack when the question is a path that goes deep rather than the fewest roads.

## Template implementation

The row's walk: mark the source, queue it, then take each city and queue its unmarked neighbours.

```java
    public static Walk from(Graph graph, int source, WalkStats stats) {
        if (graph == null) {
            throw new IllegalArgumentException("graph must not be null");
        }
        if (source < 0 || source >= graph.nodes()) {
            throw new IllegalArgumentException("source out of range");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int[] distance = new int[graph.nodes()];
        Arrays.fill(distance, -1);
        int[] order = new int[graph.nodes()];
        int reached = 0;
        int layer = -1;
        WalkQueue frontier = new WalkQueue(graph.nodes());
        distance[source] = 0;
        frontier.offer(source);
        stats.recordEnqueue();
        while (!frontier.isEmpty()) {
            int node = frontier.poll();
            stats.recordDequeue();
            if (distance[node] != layer) {
                layer = distance[node];
                stats.recordLayer();
            }
            order[reached++] = node;
            for (int next : graph.neighbours(node)) {
                stats.recordEdge();
                if (distance[next] != -1) {
                    continue;
                }
                distance[next] = distance[node] + 1;
                frontier.offer(next);
                stats.recordEnqueue();
            }
        }
        return new Walk(distance, Arrays.copyOf(order, reached), stats);
    }
```

## Where it goes wrong

- Marking a city when it is taken rather than when it is queued, which lets one city enter the queue several times and makes the queue grow past the graph.
- Forgetting to mark the source, so its own neighbours queue it again.
- Giving a neighbour the city's own distance instead of one more, which reports every city one road short.
- Reading the roads of a city that is already marked again, which costs time and changes nothing.
- Using a stack, which follows one branch to its end and stops answering the fewest roads.
- Reporting every unreached city as distance zero rather than `-1`, which hides the cities no route leads to.
- Building a dense matrix for a graph with few roads, which costs more space than the graph itself.

![Diagram: the pattern in three steps](diagrams/queue-based-graph-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One start city"]
 A --> B["Queue the frontier"]
 B --> C["Distances in layer order"]
```

</details>
