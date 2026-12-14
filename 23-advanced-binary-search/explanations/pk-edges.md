# The edges and the outside convention

## The outside convention

The row treats every cell outside the grid as smaller than any cell inside it. That one decision removes the border branches a peak search would otherwise need, and it is also what guarantees an answer: the largest cell of the grid is bigger than its neighbours inside the grid and bigger than the outside, so it is a peak.

In the code the outside value is the smallest integer rather than minus one, so a grid of negative numbers behaves the same way as a grid of positive ones.

## What the convention does at each border

At the left edge, a middle column of zero has no left neighbour, so the left comparison can never be bigger and the search cannot be pushed off the grid. The right edge is the mirror. A grid of a single column has no columns to halve, so the first test is also the last and its maximum is the answer.

A grid of a single row never leaves the one dimensional case: the column maximum is a single value and the left and right comparisons are the array comparisons of the peak search.

## Where the row stops being a search

A single cell answers itself with no comparison at all, and the loop that halves the columns runs once. That case is worth a test of its own, because it is the one grid where the answer is fixed rather than one of several.

## What is refused

An empty grid, a grid with no columns, a null row, and a grid whose rows are not all the same length are all refused before the search starts. A ragged grid would make the column scan meaningless, since a column would not have a value in every row, so the row checks the shape once and then works on a rectangle.

## Duplicates

A peak here is a cell strictly greater than its neighbours. A grid with two equal neighbours can therefore have no strict peak at all, for example a single row of one and one. The row's contract says the input has distinct values along the comparison it makes, which is the same contract the one dimensional peak search states, and the tests keep to that contract.

![Diagram: the edges of the search](../diagrams/pk-edges.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Outside cells count as smaller] --> B[The largest cell is always a peak]
    B --> C[Single cell answers itself]
    B --> D[Single row is the one dimensional case]
    B --> E[Single column halves to one column]
    F[Empty or ragged grid] --> G[Refused before the search]
```

</details>

## Where to read next

- [The row itself](../notes/17-find-peak-in-2d-matrix.md)
- [Halving the columns](pk-columns.md)
- [Three ways to search a grid](../comparisons/pk-forms.md)
- [Chapter 23](../README.md)
