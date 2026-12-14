[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# The transition

## What one step does

From a mask, try every item the mask does not hold. Each try pays the cost of that item for the row the mask has reached, and writes the result into the mask that includes it, keeping the cheaper value when two routes reach the same mask.

## Why one sweep is enough

Every transition adds one item, so every mask is written by masks that hold one item fewer, which the sweep has already passed. Nothing has to be repeated and no cell is read before it is ready, so one upward pass over the masks fills the whole table.

## What the counters say

Two rows give four cells and four transitions. Three rows give eight cells and twelve transitions, because the masks holding none, one and two items offer three, two and one free columns each. On two hundred random grids up to five rows, the table matches trying every arrangement outright.

## Where it goes wrong

- Skipping the check that the item is unused, which pays for one item twice.
- Writing the new value without comparing, which loses the cheaper route.
- Starting the sweep from the full mask, where every cell it reads is still empty.

![Diagram: a mask, its row, and its unused items](../diagrams/md-transition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A mask holding k items] --> B[Its row is k]
  B --> C[Try each unused item]
  C --> D[Write the cheaper cost]
```

</details>
