[Backtracking](../README.md) | [Repository root](../../README.md)

# Ledger for the ring with two colours

## The graph

Four vertices in a ring, and two colours:

```text
0 - 1
|   |
3 - 2
```

![Diagram: Ledger of the ring](../diagrams/graph-colour-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four vertices in a ring, two colours"] --> B["Colour the first vertex"]
 B --> C["The neighbour cannot take it"]
 C --> D["Colour two, then two again"]
 D --> E["Record the first colouring"]
 E --> F["Nine calls, six refusals"]
```

</details>

## The walk call by call

- Call one, vertex zero. Colour one is free, so it is placed. Colour two is free as well, and the call returns to it after the branch below.
- Call two, vertex one, with vertex zero on colour one. Colour one is refused, because vertex zero wears it. Colour two is placed.
- Call three, vertex two, with vertex one on colour two. Colour one is placed. Colour two is refused, because vertex one wears it.
- Call four, vertex three, with vertex two on colour one. Colour one is refused. Colour two is placed, because vertex zero wears colour one and not two.
- Call five, every vertex coloured, records one, two, one, two.
- Call six, vertex one again, with vertex zero now on colour two. Colour one is placed. Colour two is refused.
- Call seven, vertex two, with vertex one on colour one. Colour one is refused. Colour two is placed.
- Call eight, vertex three, with vertex two on colour two. Colour one is placed. Colour two is refused.
- Call nine, every vertex coloured, records two, one, two, one.

## The counters

Nine calls, eight placements, six refusals and a depth of four vertices. The eight placements are the edges of the tree of partial colourings, and the six refusals are the candidates the neighbours removed: one at call two, one at call three, one at call four, and the same three again on the second branch.

The ring with three colours gives forty calls, thirty nine placements, twenty seven refusals and eighteen colourings, and the triangle with two colours gives five calls, four placements, six refusals and no colouring at all. The triangle is the case worth reading twice: the refusals there are not waste, because every one of them is a candidate that would have broken the rule, and the search ends with nothing to record.

## What the ledger shows

The counters separate the two kinds of work. A placement is a choice the rule allowed, and a refusal is a choice it removed. On a sparse graph the placements dominate, on a dense graph the refusals do, and the answers are neither: they are the leaves that survive to the last vertex.
