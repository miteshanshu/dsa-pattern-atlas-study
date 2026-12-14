# The directed ledger

[The row itself](../notes/12-cycle-detection-in-directed-graph.md) · [Chapter 24](../README.md)

![Diagram: the directed ledger](../diagrams/dircycle-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Three vertices, two edges"] --> B["Colour the walk"]
    B --> C["Peel the sources"]
    C --> D["Close the loop"]
    D --> E["207 and 210 answers"]
```

</details>

## The graph

Three vertices numbered from zero, joined by two directed edges, so the graph is a chain and has no cycle.

```text
0 -> 1 -> 2
```

## The colour walk

The walk starts at vertex zero, paints it grey and looks at its neighbour. The neighbour is white, so the walk descends and paints it grey, and its own neighbour is white as well, so the walk descends again. The last vertex has no neighbour, so it is painted black and each frame above it is painted black on the way out.

No edge ever meets a grey vertex, so the answer is no. The ledger's third line prints it, and the fourth prints the peel's answer for the same graph.

## The peel

The peel counts what points at each vertex: zero has none, one has one and two has one. Zero is ready, so it is taken and one loses its only waiting edge and becomes ready, then two follows.

The order is zero, one, two, and the array is full, so the graph has no cycle. The ledger's fifth line prints that order.

## Closing the loop

Add the edge from the last vertex back to the first and both forms change their answer. The colour walk meets a grey vertex and answers yes, and the peel takes no vertex at all, because every vertex now waits on another.

```text
0 -> 1 -> 2 -> 0
```

## The two practice problems

The first problem gives a count of courses and a list of prerequisite pairs, where a pair names a course and the course that must come before it. The answer is whether every course can be taken, which is the cycle question with the edges turned the right way round.

The second problem asks for the order itself, and answers an empty array when there is none. Its second official example has two independent prerequisites for the last course, so more than one order is valid and the statement accepts any of them.

## The output

The demo prints the lesson and both practice problems, and its output is quoted here.

```text
vertices: 3
edges: 2
cycle: false
cycle by peel: false
order: [0, 1, 2]
closed cycle: true
closed order: []
q207 first: true
q207 second: false
q210 first: [0, 1]
q210 second: [0, 1, 2, 3]
q210 third: [0]
```

## What the ledger shows

The two forms agree on every line, and they fail in the same place: the closed loop makes the colour walk say yes and leaves the peel with an empty order. The order the peel prints for the chain is one of the two valid orders for that graph, and the second practice problem's own order is one of several.

The third problem's single course is the smallest case, and it answers its own order rather than an empty array, which is the case a walk that returns early can get wrong.
