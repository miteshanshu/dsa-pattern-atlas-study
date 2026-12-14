[Patterns](../README.md) | [Repository root](../README.md)

# Zero-One BFS

## Central idea and why it works

A walk that measures a graph reads a cost on every road. When that cost is only zero or one, the frontier does not need a heap: it needs two places to put a node, one for a step that costs nothing and one for a step that costs one. A deque is exactly that pair of places, and the walk puts a node at the front when the road that reached it was free and at the back when the road cost one.

The order holds for a reason worth stating. The node at the front of the deque has the same cost as the node just taken, and the node at the back has one more, so the deque never holds more than two costs and always hands out the smaller one first. That is why the first time a node comes out of the front its distance is final, and why a later entry for the same node is stale.

The rules:

- Keep a distance per node and a settled flag, and put the source at the front with distance zero.
- Take the front, skip it if it is already settled, and otherwise settle it and read its roads.
- A free road that improves a node goes to the front, because it is the same distance away.
- A paid road that improves a node goes to the back, because it is one further.
- Stop when the deque is empty; a node that never came out was never reached.

## Complexity and when to choose it

Each node is settled once, so its roads are read once, and each read that improves a distance pushes one entry, so the pushes are bounded by the road reads. The walk is linear in the nodes and the roads, and its memory is a distance, a flag and a deque entry per node.

Choose it when every weight is zero or one, or when the weights can be scaled to two adjacent values. Use a plain breadth-first walk when every weight is the same, and a heap when the weights are arbitrary, because a heap pays a logarithm per push that the deque does not.

## Template implementation

The row's engine: the walk's loop, which settles the front and decides where each improved neighbour goes.

```java
        while (!frontier.isEmpty()) {
            int node = frontier.popFront();
            stats.recordPop();
            if (settled[node]) {
                stats.recordStale();
                continue;
            }
            settled[node] = true;
            stats.recordSettled();
            order[done++] = node;
            int degree = roads.degree(node);
            for (int k = 0; k < degree; k++) {
                int next = roads.neighbour(node, k);
                int cost = roads.cost(node, k);
                stats.recordEdge(cost);
                if (settled[next]) {
                    continue;
                }
                int candidate = distance[node] + cost;
                if (candidate >= distance[next]) {
                    continue;
                }
                distance[next] = candidate;
                if (cost == 0) {
                    frontier.pushFront(next);
                    stats.recordFrontPush();
                } else {
                    frontier.pushBack(next);
                    stats.recordBackPush();
                }
            }
        }
```

## Where it goes wrong

- Pushing a free road at the back, which makes the walk a plain breadth-first one and reports a distance that is too large.
- Marking a node as settled when it is pushed rather than when it is taken, so a later cheaper arrival is thrown away.
- Forgetting to skip an entry whose node is already settled, so its roads are read a second time and the counters lie.
- Reading the target's distance when it is pushed, which reports a distance that a later free road could still lower.
- Using a stack for the frontier, which is a depth-first walk and measures nothing.

![Diagram: a deque that sorts zero from one](diagrams/zero-one-bfs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Zero and one weights"]
 A --> B["Free roads go to the front"]
 B --> C["Paid roads go to the back"]
```

</details>
