# The row's practice pair

[The row itself](../notes/13-bipartite-graph.md) · [Chapter 24](../README.md)

![Diagram: the practice pair](../diagrams/bip-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A graph of vertices"] --> B["Two sides possible?"]
    A --> C["Two groups possible?"]
    B --> D["785: adjacency lists"]
    C --> E["886: dislike pairs"]
```

</details>

## 785 Is Graph Bipartite?

A graph given as adjacency lists, and the question of whether its vertices can be split into two sides with every edge crossing. The answer is a boolean, and the graph may be in several parts.

The route is the row's own walk over the lists: colour a start one, colour its neighbours two, and answer false at the first edge whose ends match. Its official examples answer false for a triangle with a tail and true for a four-cycle.

## 886 Possible Bipartition

A count of people and a list of pairs who dislike each other, and the question of whether they can be split into two groups with no pair inside a group. The answer is a boolean, and the people are numbered from one.

The route is the same walk over an edge list: the pairs become neighbours in both directions, and the colouring decides. Its official examples answer true for four people with three dislikes and false for three people who all dislike each other.

## Why the pair is these two

Both problems are one question in two shapes. One gives adjacency lists and the other gives pairs, so the difference is where the neighbours come from and how the vertices are numbered.

That is the distinction the row teaches, and pairing the problems makes it visible: a reader who can answer the first can answer the second by building the neighbours and shifting the loop bounds, and nothing about the colouring changes.

## What to check before submitting

The colour must be forced rather than searched. A solution that tries both colours on a vertex is answering the same question by another route and costs more, and the walk's whole argument is that there is nothing to choose.

The pairs must be read in both directions. A dislike is symmetric, and a build that adds the neighbour to one side only answers the wrong question on the second official example.

Every component must be started, because a graph in several parts has a colouring for each part and a walk that starts once misses the rest. The first problem's boards are connected and the second's need not be, which is why the loop covers every vertex.
