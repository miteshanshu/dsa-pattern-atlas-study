# Halving the columns

## The test

The search keeps a range of columns. At the middle column it scans that column for its largest value and keeps the row of that value. Then it compares that row's left neighbour with the value, and then the right neighbour.

If the left neighbour is bigger, the range becomes the columns to the left. If the right neighbour is bigger, the range becomes the columns to the right. If neither is bigger, the cell is the answer.

## Why the left side must hold a peak

Suppose the left neighbour is bigger than the middle column's maximum. Then the left half of the grid holds a value bigger than everything in the middle column. Start at that bigger cell and keep stepping to a bigger neighbour. You cannot step into the middle column, because nothing there is bigger, so every step stays in the left half, and the grid is finite, so the walk ends at a cell with no bigger neighbour. That cell is a peak of the left half.

The same argument runs to the right when the right neighbour is bigger. So the side chosen by the comparison always contains a peak, and the half that is dropped never held the only one.

## Why the maximum of the column is the right cell to compare

The comparison has to speak for the whole column. If any cell in the middle column has a bigger left neighbour, then the column's maximum has one too, because the maximum is at least as big as that cell. So testing the maximum is not a weakening: it catches every column that can be sent left.

## The walk on the two by two

Take the grid of one, two in the first row and three, four in the second. The column range is both columns, so the middle is column zero. Its maximum is three, in row one. There is no left neighbour, and the right neighbour is four, which is bigger, so the range becomes column one.

The middle is now column one. Its maximum is four, in row one. The left neighbour is three, which is smaller, and there is no right neighbour, so the cell is a peak and the answer is row one column one.

Two tests answered a two by two grid, and a wider grid takes one test per halving.

## The walk on the single row

Take the row of five, one and two. The middle column is one, whose maximum is one, in row zero. Its left neighbour is five, which is bigger, so the range becomes column zero alone. Column zero's maximum is five, its right neighbour is one, and the answer is row zero column zero.

A single row is the one dimensional case, with the column scan costing one comparison.

![Diagram: halving the columns](../diagrams/pk-columns.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Column interval holds a peak] --> B[Halve the columns]
    B --> C[Scan the middle column for its maximum]
    C --> D[Compare that row's left and right values]
    D --> E[Keep the half that must hold a peak]
    E --> F{One column left?}
    F -->|no| B
    F -->|yes| G[Answer that column's maximum]
```

</details>

## Where to read next

- [The row itself](../notes/17-find-peak-in-2d-matrix.md)
- [The edges and the outside convention](pk-edges.md)
- [The ledger of columns](../worked-examples/pk-ledger.md)
- [Chapter 23](../README.md)
