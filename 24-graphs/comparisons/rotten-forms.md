# One source, every source, and a table

[The row itself](../notes/09-rotting-oranges.md) · [Chapter 24](../README.md)

![Diagram: one source, every source, and a table](../diagrams/rotten-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["One start: a distance"] --> B["Every source: the nearest"]
    B --> C["Levels: the count"]
    C --> D["Table: every distance"]
```

</details>

## Four questions, one walk

A walk from one cell answers how far that cell's region reaches. A walk from every source answers the nearest of them. A walk that counts its levels answers how long the spread takes. A walk that writes a number per cell answers the distance everywhere.

All four are the same queue with the same four sides. What changes is where the queue starts and what is kept while it runs, and those two choices are what the four pages of this chapter are about.

## One source

The single-source form is the chapter's earlier row: one start, one mark, and an answer that is a set of cells or a count of them. Its cost is the region, and its answer is about that region only.

It cannot answer a question about the nearest of several things, because it does not know the others exist. Running it once per source and taking the smallest answer works and costs the sources times the board.

## Every source

The seeded form queues all of them first. Its answer is exact rather than approximate: the first ring to reach a cell is the closest source's ring, so the ring number is the distance, with no comparing and no second walk.

The cost is one pass over the board to seed, and the answer is about the whole board rather than one region. That is the form the rotting board and the zero matrix both use.

## The count or the table

Keeping the level as the answer gives a single number: the minutes, or the number of rings the spread needed. That is the cheaper form and it is the one the row's first method uses, because the board itself can carry the mark.

Keeping a table gives a number per cell, and it is needed when the answer is a matrix. The table replaces the mark rather than joining it, so the space is one number per cell either way, and the walk reads a neighbour's entry to answer the next.

## What to read off a statement

A statement that names one cell and asks what it reaches is the single-source form. A statement that names several, or names none and asks about the nearest of a kind, is the seeded form. A statement whose answer is a matrix is the table form, and a statement whose answer is a count of steps is the level form.

The row's two practice problems sit on the two sides of that last choice, which is why they are paired here rather than one of them being left for later.
