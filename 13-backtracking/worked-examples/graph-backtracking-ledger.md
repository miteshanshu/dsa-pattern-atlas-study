[Backtracking](../README.md) | [Repository root](../../README.md)

# Ledger of the ring with two colours

## The graph

Four vertices in a ring, and two colours:

```text
0 - 1
|   |
3 - 2
```

![Diagram: Ledger of the ring](../diagrams/graph-backtracking-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Ring of four, two colours"] --> B["Vertex zero takes one"]
 B --> C["Vertex one refuses one"]
 C --> D["Vertex two takes one"]
 D --> E["Vertex three refuses one, takes two"]
 E --> F["Five calls, two refusals"]
```

</details>

## The walk call by call

- Call one, vertex zero. Colour one is free, so it is placed. Vertex zero now holds one.
- Call two, vertex one. Colour one is refused, because vertex zero holds it, and that is the first refusal. Colour two is placed.
- Call three, vertex two. Colour one is free, because its neighbours are vertex one on two and vertex three with no colour. Colour one is placed.
- Call four, vertex three. Colour one is refused, because vertex two holds it and vertex zero holds it too, and that is the second refusal. Colour two is placed, because neither of its neighbours holds two.
- Call five, every vertex coloured, so the walk records one, two, one, two and stops, because the row asks whether a colouring exists.

## The counters of this run

Five calls, four placements, two refusals, no undo, at a depth of four vertices. The four placements are the four vertices of the answer, the two refusals are the two colours the ring's neighbours removed, and the zero undos are the sign that the first legal branch reached an answer.

## The triangle with two colours

The triangle makes five calls as well, but the counters underneath are different: four placements, six refusals, four undos, and a depth of only two vertices. Vertex zero takes one. Vertex one refuses one and takes two. Vertex two then refuses both colours, because vertex zero holds one and vertex one holds two, and the call returns with nothing placed. The walk undoes vertex one and tries two, vertex one refuses two and takes one, and vertex two again refuses both. With the colours of vertex zero exhausted the search ends, and the answer is no.

The six refusals there are not waste. Each one is a candidate that would have broken the rule, and the four undos are the search walking back out of branches that had nowhere to go.

## The complete graph on four vertices with three colours

Every pair of vertices is an edge, so every vertex must differ from the three others. Three colours are not enough. The walk spends sixteen calls, makes fifteen placements and thirty three refusals, undoes fifteen of them, and reaches three vertices deep: the fourth vertex always finds all three colours taken by its neighbours.

This is the dense case, and it is where the refusals outnumber the placements by more than two to one. On the sparse ring the placements carried the search; here the rule does the work.

## What the ledger shows

The counters separate three kinds of work. A placement is a choice the rule allowed. A refusal is a choice it removed. An undo is a placement the search later took back, which is the price of a branch that died. Two graphs can need the same number of calls and still differ completely underneath, which is what the ring and the triangle show: five calls each, and one ends in a colouring while the other ends with four undos and no answer.
