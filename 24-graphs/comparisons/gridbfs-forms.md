# Reach, distance, and one journey

[The row itself](../notes/10-shortest-path-in-binary-matrix.md) · [Chapter 24](../README.md)

![Diagram: reach, distance, and one journey](../diagrams/gridbfs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["What can be reached?"] --> B["Mark the region"]
    B --> C["How far is each cell?"]
    C --> D["How long is one path?"]
```

</details>

## Three questions on one walk

The chapter's grid rows ask three different things of the same queue. What can be reached is a mark and a count of cells. How far is each cell is a number per cell. How long is one path is a single number, read at the destination.

All three are the same walk with the same neighbour rule. What changes is what is kept: nothing beyond the mark, a table of levels, or one count read early.

## Reach

The flood fill rows ask what a region holds and mark cells as they are taken. Their answer is a set, or the size of one, and the walk has to finish before the answer is known because the region is the answer.

A marked cell there means "belongs to this region", which is why the mark is written in place and why a second question about the same board needs a copy.

## Distance

The distance form writes a level per cell and answers a table. Its answer is known for a cell the moment the cell is reached, and the walk can be stopped as soon as the caller has what it needs.

The seeded row of the chapter uses the same form with more than one start, and the difference between that row and this one is only how many cells go into the queue first.

## One journey

The single-number form stops at the destination and answers the count of cells taken. It is the cheapest of the three when the question is one journey, and it is the one the row's first method implements.

The row's two practice problems are the journey form and the table form on two kinds of board, which is why the comparison page sits before them: a reader who can tell the three apart can read either problem's statement and know which one it is asking for.
