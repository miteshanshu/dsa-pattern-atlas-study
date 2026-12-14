# The walk ledger

## The graph the demo walks

Six vertices and five edges: nought to one, nought to two, one to three, two to three, and three to four. Vertex five is joined to nothing, which is there so the walk has something it cannot reach.

```
vertices: 6
order from 0: [0, 1, 2, 3, 4]
distances: [0, 1, 1, 2, 3, -1]
levels: [[0], [1, 2], [3], [4]]
farthest: 3
```

## Reading the numbers

The source leaves first and its two neighbours follow, one after the other, in the order the lists hold them. Vertex three is reached from either of them and enters once, at distance two, because the mark is set when it enters rather than when it leaves.

Vertex four sits one level further out, and vertex five never leaves the queue at all: its distance is minus one, which is how the walk says it cannot be reached.

The level list has four entries for the four distances the walk reached, and the farthest distance is the index of the last of them.

## The practice output

```
q2039 first: 8
q2039 second: 3
q2685 first: 3
q2685 second: 1
```

| Problem | Example | Answer |
| --- | --- | --- |
| 2039 | three servers | 8 |
| 2039 | triangle of servers | 3 |
| 2685 | two full parts | 3 |
| 2685 | one full part | 1 |

The second 2685 example is the one worth reading twice. Its component of three vertices has two edges rather than three, so it is not complete, and the answer falls from three to one. Reading that off the picture is the check that the pair count is the right test.

![Diagram: the demo graph and its levels](../diagrams/bfs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Level 0: vertex 0] --> B[Level 1: 1 and 2]
    B --> C[Level 2: vertex 3]
    C --> D[Level 3: vertex 4]
    E[Vertex 5 never reached]
```

</details>

## Where to read next

- [The row itself](../notes/04-breadth-first-search.md).
- [What the walk costs](../explanations/bfs-costs.md).
- [The practice route](../problem-sets/bfs-practice.md).
- [Chapter 24](../README.md).
