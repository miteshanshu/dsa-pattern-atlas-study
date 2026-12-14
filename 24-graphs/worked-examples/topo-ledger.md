# The ledger for a chain and a loop

## The graph

Three vertices, three edges: zero points at one, one points at two, and zero also points at two. It is the smallest graph with an order that is not a single path.

## The counts

| Vertex | Count | Free? |
| --- | --- | --- |
| 0 | 0 | yes |
| 1 | 1 | no |
| 2 | 2 | no |

## The peel

Vertex zero goes first. It lowers one to zero and two to one, so one goes next, which lowers two to zero, and two goes last. The line is zero, one, two.

## The loop

Add the edge from two back to zero and nothing is free: every count is at least one, so the queue is empty before anything is written. Both methods answer an empty array.

## The output

```
chain kahn: [0, 1, 2]
chain postorder: [0, 1, 2]
chain is order: true
loop kahn: []
loop postorder: []
q310 first: [1]
q310 second: [3, 4]
q851 first: [5, 5, 2, 5, 4, 5, 6, 7]
q851 second: [0, 1, 0]
```

## What the ledger shows

The chain and the loop differ by one edge, and that edge turns a line into nothing. The postorder method on the chain happens to give the same line, which is worth saying plainly: the two methods are not required to differ, only to be right.

## The two practice problems

The first asks for a tree's middle, found by peeling leaves; the second asks for each person's quietest richer neighbour, found by peeling the richer graph and reading it forward.

![Diagram: the chain peeled to an order](../diagrams/topo-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Vertex 0: count 0"] --> B["Take 0, lower 1 and 2"]
    B --> C["Take 1, lower 2"]
    C --> D["Take 2: order 0,1,2"]
```

</details>
