# Two colours, one decision

[The row itself](../notes/13-bipartite-graph.md) · [Chapter 24](../README.md)

![Diagram: two colours, one decision](../diagrams/bip-colours.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Start takes colour one"] --> B["Neighbours take two"]
    B --> C["Coloured once, when queued"]
    C --> D["Contradiction means no split"]
```

</details>

## Why the colour is forced

An edge says its two ends are on opposite sides, so once one end is placed the other has no choice. That is why the walk never has to search: it places a vertex and everything it touches follows, and the only thing left to discover is whether some edge disagrees with what was forced.

This is the difference between a colouring question and a search. A graph that needs three colours is not answered by trying colours; it is answered by the contradiction the two colours produce.

## Coloured once, when queued

A vertex takes its colour as it enters the queue, not as it leaves. Two neighbours of a coloured vertex can both reach the same uncoloured vertex in the same ring, and colouring on the way out would let the second of them try to colour it again.

The colour doubles as the visited mark, so there is no separate array. A vertex with colour zero has not been reached, and that is the whole test the walk needs before it paints.

## Reading the contradiction

An edge whose ends carry the same colour is the answer, and it can be found at any point in the walk. The walk returns as soon as it finds one, because a single contradiction is enough to answer the whole graph.

The contradiction is worth naming in the explanation, because a reader who only sees the code tends to think the walk is looking for an odd cycle. It is not: it is checking that every edge crosses, and an odd cycle is simply the shape that makes that impossible.

## What the array is for

The colour array is the answer to a second question: which side does each vertex belong to. A statement that asks for the split rather than for a yes or no needs it, and the row's code answers it directly, with an empty array when no split exists.

That is the same shape as the previous rows' distance tables: one number per vertex, written as the walk reaches it, and read by the caller afterwards.
