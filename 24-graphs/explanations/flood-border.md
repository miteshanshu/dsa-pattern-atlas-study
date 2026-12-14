# The walk in from the border

[The row itself](../notes/08-flood-fill.md) · [Chapter 24](../README.md)

![Diagram: the walk in from the border](../diagrams/flood-border.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Every open cell on the border"] --> B["Take them all at once"]
    B --> C["Spread over open cells"]
    C --> D["Mark what the outside reaches"]
    D --> E["What is left is enclosed"]
```

</details>

## Start everywhere at once

A single source answers what one region holds. The border question is different: it asks whether any cell of a region can get outside, so the walk starts from every border cell that is open, all of them in the queue before the first is read.

That is not a new algorithm. It is the same queue seeded many times, and the reason it is one walk rather than many is that the marks of one seed are exactly what the next seed does not need to repeat.

## What the mark buys

Marking what the outside reaches leaves the enclosed cells in their original colour, so a single pass over the grid afterwards can tell the two apart: a cell still in the open colour was never reached and is therefore enclosed, and a cell in the mark colour was reached and must be put back.

The mark colour is a third value, not one of the two the problem gives. Choosing it is the only design decision in the route, and it must be a value the input cannot hold, or the pass afterwards cannot tell a marked cell from an original one.

## Why the answer is exact

A cell is reached by the border walk exactly when some path of open cells joins it to the edge, which is exactly the statement's definition of not being enclosed. The walk reads every cell of every such region once, so it neither misses a cell nor marks a cell that has no path out.

That equivalence is the whole proof, and it is worth stating plainly on a page: the walk is not an approximation of "surrounded", it is the definition read backwards.

## The two costs of the reversal

Seeding from the border costs one pass over the edge cells, which is the perimeter rather than the area, so it is cheap. The price is the third colour: a board that must be returned exactly as it arrived needs the mark put back, which is the extra pass the capture problem asks for.

The alternative is to test each region as it is found, asking whether any of its cells lies on the edge. That works and needs no third colour, but it costs a flag per region and the same walk, so the border seeding is the shorter route in practice.
