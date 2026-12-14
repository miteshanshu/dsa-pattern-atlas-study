# Flood Fill

## What the row asks

The previous row counted the patches of a grid. This row changes one: given a cell and a new colour, recolour the whole region that cell belongs to, and leave everything else alone. That is the operation a paint bucket performs, and it is the same walk as the last row with the answer written back into the grid.

The row then turns the operation around. Started from every open cell on the border, the same spread answers which cells can reach the outside, and therefore which cells are enclosed. That reversal is what the two practice problems need, and it is the part of this row that is new.

## The fill in three steps

The fill takes a start cell, reads the colour it has, and spreads to the four sides taking every cell of that colour with it. Each cell is recoloured as it is taken, so it is never taken twice and the spread stops by itself at a cell of another colour or at the edge of the grid.

The colour read at the start is the whole specification: the fill never asks what the cell will become, only what it was. That is why a fill to the colour the region already has must be refused rather than run, because the guard that stops the spread compares against the old colour and would never stop.

## The border walk

Start the same spread from every open cell on the first row, the last row, the first column and the last column at once, and what it reaches is everything that can get outside. What it does not reach is enclosed.

Nothing about the walk changes: it is the same queue and the same four sides. What changes is where it starts, and that is the whole difference between counting patches, recolouring one, and answering what is trapped.

![Diagram: the fill, and the walk in from the border](../diagrams/08-flood-fill.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read the start cell colour] --> B{Same as the new colour?}
    B -->|yes| C[Nothing to do]
    B -->|no| D[Take the cell and recolour it]
    D --> E[Take the four sides of that colour]
    E --> F[Stop at another colour or the edge]
    F --> G[Border walk answers what is enclosed]
```

</details>

## The two practice problems

The first asks which regions survive, and the answer is the ones the border can reach, so the route is a border walk and then a single pass that captures what was left. The second asks how many land cells are trapped, which is the same border walk followed by a count of what is still standing.

Both refuse to be answered by counting patches, because neither asks for a count of regions. That is the reason the row's pages give them one page each rather than folding them into the previous row's pair.

## Practice and related patterns

Run the [row's practice pair](../problem-sets/flood-practice.md). The [grid flood fill guide](../../patterns/grid-flood-fill.md) is the same technique stated once for any grid question, and [what a fill costs](../explanations/flood-costs.md) sets out where the queue and the recursion put their memory.
