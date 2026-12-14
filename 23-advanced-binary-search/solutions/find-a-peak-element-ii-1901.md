# 1901. Find a Peak Element II

## The statement

A grid of integers is given, and a peak is a cell strictly greater than the four cells beside it. Cells outside the grid count as smaller than any cell, so a peak always exists. The answer is the row and column of any peak.

The official examples are the grid of one, four, three and two, which answers row zero column one, and the grid of ten, twenty, fifteen, twenty one, thirty, fourteen, seven, sixteen and thirty two, which answers row one column one.

## Hints

Forget the cells and think about columns. If you knew the largest value of a column and it were bigger than its left and right neighbours, you would be done. If it were smaller than its left neighbour, then something in the left half of the grid is bigger than everything in this column, so a peak must be there.

That is a halving: one column test decides which half to keep.

## The solution

Keep a range of columns. Take the middle column, scan it for the largest value and keep that row. Compare the value with its left neighbour and then its right neighbour. A bigger left neighbour moves the range left, a bigger right neighbour moves it right, and no bigger neighbour means the cell is the answer.

```java
public static int[] findPeakGrid(int[][] mat) {
    return Peak2D.findPeak(mat);
}
```

The search itself lives with the row's lesson, because this problem is that lesson: the same column scan, the same two comparisons, the same outside convention.

## Why any peak is accepted

A grid can hold several peaks, and the search returns whichever one the halving lands on. The official samples name one of them, so a solution that returns a different peak is still right, and the tests assert that the returned cell beats all of its neighbours instead of comparing positions.

## What it costs

One test scans a column and reads two more cells, so it costs the number of rows, and the halving takes a logarithmic number of tests over the number of columns. The grid is never copied.

![Diagram: the peak search](../diagrams/pk-solution-1901.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Middle column] --> B[Scan for its maximum]
    B --> C{Bigger neighbour?}
    C -->|left| D[Search the left columns]
    C -->|right| E[Search the right columns]
    C -->|neither| F[Return this cell]
```

</details>

## Where to read next

- [The practice route](../problem-sets/pk-practice.md)
- [74. Search a 2D Matrix](search-a-2d-matrix-74.md)
- [Find peak in 2D matrix](../notes/17-find-peak-in-2d-matrix.md)
- [Chapter 23](../README.md)
