# 1129 Shortest Path with Alternating Colors

## The problem

Nodes numbered from zero, red edges and blue edges, all directed. For every node, the fewest edges on a path from node zero whose colours alternate, or minus one where no such path exists. The official examples both answer a third node that cannot be reached.

## The route

Keep the row's walk and widen the state. A state is a node and the colour of the edge that arrived at it, so each node has two entries, and a node reached by a red edge may only leave by a blue one.

```java
            List<List<Integer>> use = last == 0
                    ? blue : red;
```

## Why two entries are needed

One entry per node would mark a node finished on its first arrival and lose the arrival with the other colour, which may be the only one that can continue. Node zero starts with both colours at distance zero, because the first edge may be either.

## The official examples

- Two red edges in a line reach the second node and cannot continue in red, so the third answers minus one.
- A red edge in and a blue edge out point the wrong way, so the same third node answers minus one again.

## Costs

Every state enters the queue once, so the work is the nodes plus the edges, doubled by the two colours. The distance table is two entries per node rather than one.
![Diagram: red, blue, red](../diagrams/spath-solution-1129.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["0"] -->|red| B["1"]
    B -->|blue| C["2"]
    C -->|red| D["3"]
```

</details>
