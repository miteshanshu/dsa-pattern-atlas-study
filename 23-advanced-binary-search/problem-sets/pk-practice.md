# The practice route

Two problems carry this row. The first keeps the row's own search and moves it to the object the search was made for. The second keeps the grid and changes the question so that a different halving answers it.

## 1901. Find a Peak Element II

The statement gives a grid and asks for any peak, defined exactly as this row defines it: a cell strictly greater than its four neighbours, with the grid's outside counting as smaller. The judge accepts any peak, so a sample answer is one peak among the ones that exist rather than the only right answer.

This is the row's own lesson under the judge's signature. The search halving the columns, the maximum of the middle column, and the left and right comparison are the same three pieces, and the row's tests check that the returned cell is a peak rather than that it matches the sample position.

## 74. Search a 2D Matrix

The statement gives a matrix whose rows rise and whose first value of each row is greater than the last value of the row above, and asks whether a target is present.

Nothing about this matrix is a peak, and no column comparison helps. The ordering does something stronger: read the rows one after another and the whole matrix is a single sorted array. So the search halves one index over all the cells and turns a middle index into a row and a column by dividing by the number of columns and taking the remainder. A test reads one value, where the peak search reads a column.

The two problems are the same grid read two ways. One has a direction and no order, so the halving moves over columns. The other has an order and no direction, so the halving moves over cells. Neither answer needs the grid copied.

## What the two problems are not

Neither problem repeats a pick already in the atlas. The one dimensional peak problem is already covered by the searching chapter's peak solution, so this row uses the two dimensional version, and the sorted matrix problem appears here for the first time.

Both are free problems, and both statements, examples and constraints were read from their official records before either page was written. No online verdict is claimed for either.

![Diagram: the practice route](../diagrams/pk-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The row's search] --> B[1901 any peak of a grid]
    A --> C[74 target in a sorted grid]
    B --> D[The same halving, any answer]
    C --> E[One index over the whole grid]
    D --> F[Two readings of a grid]
    E --> F
```

</details>

## Where to read next

- [1901. Find a Peak Element II](../solutions/find-a-peak-element-ii-1901.md)
- [74. Search a 2D Matrix](../solutions/search-a-2d-matrix-74.md)
- [The row itself](../notes/17-find-peak-in-2d-matrix.md)
- [Chapter 23](../README.md)
