# The same walk over an edge list

[The row itself](../notes/13-bipartite-graph.md) · [Chapter 24](../README.md)

![Diagram: the same walk over an edge list](../diagrams/bip-edges.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A count and a list of pairs"] --> B["Build the neighbours"]
    B --> C["Colour from every vertex"]
    C --> D["Same answer"]
```

</details>

## Two shapes of the same graph

One statement gives adjacency lists, where each vertex carries the vertices it touches. Another gives a count and a list of pairs, where each pair says the two must not share a side. Both describe a graph, and the question is the same.

The difference is only in what has to be built. The adjacency-list form is already a graph; the edge-list form needs its neighbours built, and its vertices are numbered from one rather than from zero.

## Why the row has both

The two practice problems are the two shapes, and a reader who has only seen one tends to think the numbering is part of the technique. It is not: the numbering changes the loop bounds and nothing else.

The row's code keeps the two forms apart rather than converting one to the other, because the conversion would hide the only interesting difference, which is where the neighbours come from.

## Building the neighbours

Each pair adds the other end to both vertices, because the relation is symmetric: if one course cannot share a group with another, neither can the other. A directed reading would answer the wrong question, and the statement's second example is the board that catches it.

The build is one pass over the pairs, and the walk then costs the vertices and their edges, so the total is the same order as the adjacency-list form.

## What changes in the walk

The loop starts at one rather than zero, and every vertex is tried as a start so that a graph in several parts is covered. Nothing else changes: the colour is forced the same way, the contradiction is the same edge, and the answer is the same yes or no.

That is the point of the page. A technique that changes its numbering is still the same technique, and the row's tests check both shapes against the same boards.
