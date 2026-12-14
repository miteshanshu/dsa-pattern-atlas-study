# The practice route

## Two problems, one walk

Both problems read a graph with a queue. The first uses the distances the walk produces, and the second uses the walk to collect the members of each component.

| Problem | Asked | The walk's job |
| --- | --- | --- |
| 2039 | idle second | distance from one server |
| 2685 | complete parts | collect one component |

## 2039 The Time When the Network Becomes Idle

A network of servers, channels between them, and a patience per data server. Every server sends to the master at nought, resends on its own timer until a reply comes back, and the answer is the first second in which no message is still travelling.

The walk supplies the distance from the master to every server. Everything after that is the problem's own arithmetic: the round trip is twice the distance, and the last send is the largest multiple of the patience below the round trip.

The official examples answer eight for a line of three servers and three for a triangle of three servers. The triangle is faster because both data servers sit one edge from the master.

## 2685 Count the Number of Complete Components

A vertex count and an undirected edge list. A component is complete when every pair of its vertices is joined by an edge, and the answer is how many components are complete.

The walk reads one component at a time and collects its members. The test for completeness is arithmetic rather than a second walk: a component of k vertices holds k times k minus one over two pairs, so counting its edge ends and halving is enough.

The official examples answer three and one. The second one is the interesting case: three vertices with two edges among them are joined into one component but not a complete one, because the pair at the two ends has no edge.

## How to read the solutions

Each solution page quotes the part of the compiled source that carries the walk or the arithmetic, states the cost, and checks the official examples. Neither problem claims an online verdict.

![Diagram: two uses of one walk](../diagrams/bfs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Edge list] --> B[Build the lists]
    B --> C[Walk with a queue]
    C --> D[2039: distances]
    C --> E[2685: components]
    D --> F[Last send plus trip]
    E --> G[Edge ends against pairs]
```

</details>

## Where to read next

- [2039, the network that goes idle](../solutions/the-time-when-the-network-becomes-idle-2039.md).
- [2685, the complete components](../solutions/count-the-number-of-complete-components-2685.md).
- [The row itself](../notes/04-breadth-first-search.md).
- [Chapter 24](../README.md).
