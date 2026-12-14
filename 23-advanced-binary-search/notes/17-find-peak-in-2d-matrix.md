# Find Peak in 2D Matrix

## What the row asks

A grid of numbers is given, and the question asks for a peak: a cell whose value is greater than the four cells beside it, up, down, left and right. Cells outside the grid count as smaller than any cell, so the largest cell of the grid is always a peak and an answer always exists.

The row asks for one peak, not for the largest cell, so a grid can hold several answers and any one of them is right. That freedom is what makes a halving possible: the search does not have to find a particular peak, only a column that must contain one.

## The column, not the cell

A brute force scans every cell and compares it with its neighbours, which costs the whole grid. The row instead halves the columns.

At a middle column, the search takes the largest value in that column and remembers its row. That single value stands for the whole column, because if any cell of the column beats its left neighbour then so does the column's maximum, and the same holds on the right.

## Why the row maximum decides the side

Look at the row of that maximum and at its two neighbours in the same row. If the left neighbour is bigger, then the left neighbour's column holds a value bigger than our cell, so the left half of the grid must hold a peak: walk from that bigger cell towards the biggest cell of the left half and you can only go up. The right side is the same picture in the mirror.

If neither neighbour is bigger, the cell itself is a peak: it beats its left, its right, and everything above and below it in its own column, because it is that column's maximum. So exactly one of three things happens, and each one either halves the columns or ends the search.

## The interval that keeps a peak

The invariant is that the current column interval holds at least one peak. Halving keeps the invariant, because the side chosen is chosen by a neighbour that is bigger, and the biggest cell of that side is a peak of that side or leads to one. When the interval narrows to a single column, its maximum is a peak.

This is the same argument as the one dimensional peak search: keep an interval that must contain a peak and compare at the middle. The comparison here is across a column rather than between two neighbours in an array, and that is the whole of the difference.

## The edges

The outside convention does the work at the borders. A middle column at the left edge has no left neighbour, so the left comparison is smaller than any cell and cannot send the search off the grid. A single cell answers itself in one test, a single row is the one dimensional search, and a single column has nothing to halve and answers its own maximum.

A grid that is empty, or whose rows are not all the same length, is refused before the search begins, because the column scan has no meaning without a rectangle.

## What it costs

One test scans a column, which costs the number of rows, and the halving takes a logarithmic number of tests over the number of columns. So the whole answer costs the number of rows times the logarithm of the number of columns, and the grid is never copied and never flattened.

## What the demo prints

The demo takes the two by two grid of one, two, three and four, which answers row one column one, a single row of five, one and two, which answers row zero column zero, and a grid of one cell holding seven, which answers row zero column zero. It then prints the answers of both practice problems, and the ledger walks the same grids column by column.

![Diagram: find a peak in a 2D matrix](../diagrams/17-find-peak-in-2d-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Middle column] --> B[Largest value in that column]
    B --> C{Left neighbour bigger?}
    C -->|yes| D[Keep the left half]
    C -->|no| E{Right neighbour bigger?}
    E -->|yes| F[Keep the right half]
    E -->|no| G[This cell is a peak]
```

</details>

## Where to read next

- [Halving the columns](../explanations/pk-columns.md)
- [The edges and the outside convention](../explanations/pk-edges.md)
- [Three ways to search a grid](../comparisons/pk-forms.md)
- [The ledger of columns](../worked-examples/pk-ledger.md)
- [The practice route](../problem-sets/pk-practice.md)
- [Keep a peak behind each adjacent comparison](../../patterns/binary-search-on-adjacent-comparisons.md)
- [Chapter 23](../README.md)
