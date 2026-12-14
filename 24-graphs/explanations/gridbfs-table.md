# What a table adds

[The row itself](../notes/10-shortest-path-in-binary-matrix.md) · [Chapter 24](../README.md)

![Diagram: what a table adds](../diagrams/gridbfs-table.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["One walk"] --> B["Steps kept per cell"]
    B --> C["Unreached stays -1"]
    C --> D["Answer any cell"]
```

</details>

## One walk, every distance

A path length answers one cell. A distance table answers all of them, and it is the same walk: the level of a cell is written when the cell is first reached, and the walk reads a neighbour's entry to answer the next.

That is worth a page because the two forms look like different code and are not. What changes is where the level goes, and the table form is the one to reach for when the question is about more than the destination.

## The table is the mark

A cell with a number is a cell that has been reached, so the table replaces the visited set rather than joining it. The walk's space is one number per cell either way, and the test for "already reached" is a comparison against minus one.

That is the same argument the previous row made for its distance matrix, and it is why the two rows share a shape even though one is seeded and the other is not.

## Minus one means something

In the table, minus one is not a sentinel for "not computed"; it is the answer for a cell no path reaches. The walk leaves it there and the caller reads it, so the table explains the negative case cell by cell instead of reporting one number.

The path length form can only say that the destination is unreachable. The table says which cells are, which is what a caller needs when the question is about reachability rather than one journey.

## When to answer the table

Answer the table when the caller asks about more than one cell, or when the destination is not known in advance, or when a later step needs the distances anyway. Answer the count when the question is one number and the walk can stop at the destination, because stopping early is work the table form cannot skip.

The row's two practice problems sit on both sides: one asks for one number and one asks about a whole board of squares, which is why the pair is these two.
