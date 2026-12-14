# The odd cycle

[The row itself](../notes/13-bipartite-graph.md) · [Chapter 24](../README.md)

![Diagram: the odd cycle](../diagrams/bip-odd-cycle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["An even cycle"] --> B["Alternates and closes"]
    B --> C["An odd cycle"]
    C --> D["Closes on one colour"]
```

</details>

## Alternating around a cycle

Start at any vertex of a cycle and walk round it, colouring each vertex the opposite of the one before. A cycle of even length returns to the start after an even number of steps, so the last vertex before the start carries the opposite colour and the closing edge crosses.

A cycle of odd length returns after an odd number of steps, so the last vertex carries the same colour as the start and the closing edge joins two vertices of one colour. That edge is the contradiction, and it is the only kind of contradiction a two-colouring can meet.

## Why nothing else can go wrong

A graph with no odd cycle is bipartite, and the walk proves it constructively: it colours every vertex and never meets a contradiction, so the colouring it produced is a valid split. The proof is the walk itself rather than an argument about the result.

That equivalence is what makes the question worth asking of a walk. It is not an approximation of bipartiteness, and there is no graph on which the walk answers yes and a split does not exist.

## Triangles and larger odd cycles

A triangle is the smallest odd cycle and the quickest way to make a graph fail. A five-cycle fails too, and so does any odd cycle with chords, because the chords create smaller odd cycles inside it.

A reader checking a solution by hand should look for the shortest odd cycle, which is usually a triangle. A graph that looks complicated is often a triangle with extra edges hanging off it.

## What this buys in the code

Nothing in the code mentions cycles at all. The walk checks each edge as it takes it and returns on the first contradiction, and the odd cycle is only the explanation of why that check is complete.

That is worth saying plainly, because a solution that searched for cycles would answer the same question and cost more. The colouring is the whole of the technique, and the cycle is the reason it works.
