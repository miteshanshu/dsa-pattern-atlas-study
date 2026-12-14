# The mark is the cell

[The row itself](../notes/07-number-of-islands.md) · [Chapter 24](../README.md)

![Diagram: the mark is the cell](../diagrams/grid-mark.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["A land cell"] --> B["Taken into a patch"]
    B --> C["Turned to water"]
    C --> D["Never a start again"]
    C --> E["Never a neighbour worth taking"]
    D --> F["One array saved"]
    E --> F
```

</details>

## Why a grid needs no visited array

On a list of neighbours, a vertex has an identity beyond its place in the structure, so a separate mark array is the obvious way to say that it has been read. On a grid the cell is its own identity, and the cell already holds a value that can say both things at once: land means not yet read, water means read or absent.

So the grid rows keep no second array. A cell that is water is skipped by the scan and refused by the spread, and a cell that is land is taken and immediately turned, which is the same statement as marking it.

## The copy question

Turning a cell is a change to the caller's table, and the row makes the choice explicit rather than leaving it to the caller's luck. The counting function copies the grid, counts on the copy and answers, so the caller's table is untouched and the count can be asked again.

The in-place function does the opposite on purpose: it counts and sinks, which is what the practice problems expect, because their statements allow the grid to be modified and the judge only reads the answer. Both are in the row's code, and the tests hold both to the same count and check that the copy version leaves the caller's land standing.

## What the mark costs

Marking by the cell costs nothing extra in space and one write per cell in time. The alternative, a boolean array of the same shape, costs a row of memory and a second lookup on every neighbour test, and buys only the ability to count the same grid twice without a copy.

That is a fair trade in a problem that asks one question about one grid, and a poor one in a problem that asks several questions about the same grid, which is where the copy version earns its place.
