# Filling, counting and the border

[The row itself](../notes/08-flood-fill.md) · [Chapter 24](../README.md)

![Diagram: filling, counting and the border](../diagrams/flood-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["One walk"] --> B["Count: start at every cell"]
    B --> C["Recolour: start at one cell"]
    C --> D["Measure: recolour and count"]
    D --> E["Enclose: start at the border"]
```

</details>

## One walk, four questions

Counting the patches of a grid, recolouring one region, measuring it and answering what is enclosed are the same spread asked four different things. The queue and the four sides do not change; what changes is where the walk starts and what it does with each cell it takes.

This page is the map between them, because the three rows that share this walk are easy to confuse once the statements are read quickly.

## Counting starts from the scan

The counting route reads the cells in order and starts a walk at every cell that is still land. The answer is the number of walks, and the walk's only job is to mark. Nothing is written except the mark, and the grid is destroyed as a side effect.

## Recolouring starts from one cell

The fill route takes one start cell from the caller and recolours the region that holds it. The answer is the size of that region, and the walk's job is to write a new colour rather than a mark. The rest of the grid is untouched, which is why the fill can be asked again about a different cell.

## Measuring is a recolour that counts

A fill that answers how many cells it wrote is a measure of the region, and the previous row's second practice problem is exactly that. There is no separate technique here: the count of cells and the recolour are one loop.

## Enclosure starts from the edge

The border route starts from every open cell on the edge and asks what the outside reaches. Its answer is the complement of what the statement wants, so a pass afterwards turns one into the other. This is the only one of the four whose start is a set rather than a cell, and it is the only one that needs a third colour.

## What to read off a statement

A statement that names a cell and a new colour is a fill. A statement that asks how many regions there are is the previous row's count. A statement that says enclosed, surrounded, captured or cannot reach the edge is the border route, and the walk is the same one either way.
