# 785 Is Graph Bipartite?

[The row itself](../notes/13-bipartite-graph.md) · [The practice pair](../problem-sets/bip-practice.md) · [Chapter 24](../README.md)

![Diagram: the bipartite route](../diagrams/bip-solution-785.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Start every component"] --> B["Colour one"]
    B --> C["Neighbours colour two"]
    C --> D["Clash: answer false"]
```

</details>

## The problem

A graph given as adjacency lists, where the entry at each index lists the vertices joined to it. The question is whether the vertices can be split into two sides with every edge crossing, which is the same as whether a two-colouring exists.

## The route

The compiled Q785 hands the lists to the walk, which starts a fresh colouring from every vertex that has none, so a graph in several parts is covered:

```java
            if (colour[start] != 0) {
                continue;
            }
```

Each component is painted from its own start, and the comparison against the vertex being read is what finds the contradiction inside it.

## Why the first clash is the answer

An edge whose ends carry one colour says they are on the same side, which the statement forbids. A single such edge is enough, so the walk returns false rather than finishing the component.

If the walk finishes every component without a clash, the colouring it built is a valid split, so the answer is true and no second pass is needed.

## The official examples

The first board is a triangle with a tail and answers false, because the triangle closes on one colour. The second is a four-cycle and answers true, because an even cycle alternates and closes cleanly.

Both are covered by the practice tests, with a graph whose vertices have no neighbours, a single vertex with a self-loop, and the refused input where an edge names a vertex outside the graph.

## Costs

Each vertex is queued once and each edge is read twice, once from each end, so the time is the vertices and the edges and the space is one colour per vertex plus the queue. The queue holds one ring, and the colour array doubles as the visited mark.

Nothing else is allocated, which is why this form is the shortest of the chapter's graph walks: no adjacency is built, because the input already is one.
