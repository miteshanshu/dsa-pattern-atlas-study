[Backtracking](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The methods

The lesson class holds four entry points. One returns the whole walk with its colourings and its four counters, one returns how many colourings there are, one returns the first colouring or null when there is none, and one answers whether a given assignment is proper for a given list of edges.

The walk starts at the first vertex with no colour placed. It tries the colours in order from one, refuses a colour that a neighbour already wears, places the colour and calls for the next vertex, and clears the vertex on the way out. When every vertex holds a colour the assignment is copied into the answer.

The counters are the number of calls, the number of colours placed, the number of colours refused, and the depth, which is the number of vertices on the longest path and is always the number of vertices.

![Diagram: What a call promises](../diagrams/graph-colour-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Vertices one to ten, colours one to four"] --> B["Walk returns colourings and counters"]
 B --> C["Count returns how many"]
 C --> D["First returns one or null"]
 D --> E["Bad input throws"]
 E --> F["Counters: calls, placements, refusals, depth"]
```

</details>

## The limits

The number of vertices must be between one and ten and the number of colours between one and four, because ten vertices with four colours allow more than a million assignments and a caller who asks for that is asking for a list nobody reads. A graph with no edges is allowed and gives every assignment as a colouring.

The edges must not be null, every edge must name two ends, both ends must be vertices of the graph, and an edge may not join a vertex to itself. A self edge would make the graph uncolourable by definition, so it is refused rather than answered with zero.

## What is not promised

The order of the colourings follows the order of the colours and the order of the vertices, which is part of what the tests check rather than a detail of the implementation. The walk does not promise to answer how many colourings exist without listing them, and it does not promise anything about the graph being connected, because a disconnected graph is coloured vertex by vertex in the same way.

## The practice classes

The three practice classes carry their own promises. The destination class answers the one city that no path leaves, and refuses a list that does not end in exactly one such city. The pairs class answers how many pairs of vertices cannot reach each other, in a long, and accepts up to a hundred thousand vertices. The malware class answers the infected node whose removal leaves the fewest nodes infected, and answers the smallest index when two removals tie.
