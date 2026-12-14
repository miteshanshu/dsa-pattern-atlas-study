# Bipartite Graph

## What the row asks

The last two rows asked whether a graph closes on itself. This row asks whether its vertices can be split into two sides with every edge crossing between them, which is the same as asking whether the graph can be coloured with two colours.

The walk that answers it is the chapter's breadth-first walk with one extra decision per vertex: a vertex takes the opposite colour of the one that reached it. If an edge ever joins two vertices of the same colour, no split exists and the answer is no.

## The colouring rule

The start of a component takes colour one. Every neighbour of a coloured vertex takes the other colour, and the walk continues until the component is exhausted. Because a vertex is coloured when it is queued, it is coloured once.

That rule is forced rather than chosen: two vertices joined by an edge must be on opposite sides, so once one is placed the other has no freedom. The only question the walk can answer is whether the forcing ever contradicts itself.

## The odd cycle

A cycle of even length alternates and closes correctly, because the two ends of the last edge carry opposite colours. A cycle of odd length alternates and closes on the same colour, so the last edge joins two vertices of one colour and the graph is not bipartite.

That is the only obstruction. A graph with no odd cycle is bipartite, which is why the row's lesson is a four-cycle that works and a triangle that does not, and why the second is the smallest counterexample a reader can draw.

![Diagram: two-colouring a graph](../diagrams/13-bipartite-graph.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A vertex takes a colour"] --> B["Neighbours take the other"]
    B --> C["Same colour on one edge?"]
    C --> D["Yes: not bipartite"]
```

</details>

## The row's code

`Bipartite.isBipartite` colours an adjacency-list graph component by component, `colours` answers the array it builds or an empty array when the colouring fails, and `isBipartiteByEdges` runs the same walk over an edge list numbered from one. `Q785` hands its adjacency lists over, `Q886` its dislike pairs, and `BipartiteDemo` prints the lesson and both official example pairs.

The refusals are the chapter's usual ones, plus the check that no edge names a vertex outside the graph.

## Where the row sits

This is the thirteenth row of chapter 24, and it turns the previous two rows inside out: they asked whether a walk comes back to where it started, and this one asks whether a walk can keep alternating while it does. The next rows use the same colouring to order dependencies.
