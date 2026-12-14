# The ledger of columns

Every walk below is the one the code takes, column by column, with the range written as the columns still under consideration.

## The two by two

The grid is one, two in the first row and three, four in the second, and the range starts as both columns.

| Test | Column | Maximum | Next |
| --- | --- | --- | --- |
| 1 | 0 | 3 at row 1 | right |
| 2 | 1 | 4 at row 1 | answer |

The answer is row one column one, in two tests. The first test read a maximum of three with no left neighbour and a right neighbour of four, so it kept the right half. The second read a maximum of four with a left neighbour of three and no right neighbour, so the cell was the peak.

## The single row

The grid is five, one and two, one row of three columns.

| Test | Column | Maximum | Next |
| --- | --- | --- | --- |
| 1 | 1 | 1 at row 0 | left |
| 2 | 0 | 5 at row 0 | answer |

The answer is row zero column zero. The first test read a maximum of one with a left neighbour of five and a right neighbour of two, so it kept the left half; the second read a maximum of five with no left neighbour and a right neighbour of one. The single row keeps the array comparison, and the outside value stands in at the left edge.

## The single cell

The grid holds seven. There is one column, so the first test is also the last: the maximum of the column is seven, both neighbours are outside, and the answer is row zero column zero in one test.

## The first official example of 1901

The grid is one, four in the first row and three, two in the second.

| Test | Column | Maximum | Next |
| --- | --- | --- | --- |
| 1 | 0 | 3 at row 1 | answer |

The test read a maximum of three with no left neighbour and a right neighbour of two, so the cell was a peak. The answer is row one column zero, where the value three beats the one above it and the two to its right. The problem's own sample answer is row zero column one, which is also a peak, because the judge accepts any peak and the row says so.

## The second official example of 1901

The grid is ten, twenty, fifteen, then twenty one, thirty, fourteen, then seven, sixteen, thirty two.

| Test | Column | Maximum | Next |
| --- | --- | --- | --- |
| 1 | 1 | 30 at row 1 | answer |

The test read a maximum of thirty with a left neighbour of twenty one and a right neighbour of fourteen, so the cell was a peak. The answer is row one column one, the thirty, which beats its left, its right, and everything above and below it in the middle column.

## The first official example of 74

The matrix is one, three, five, seven, then ten, eleven, sixteen, twenty, then twenty three, thirty, thirty four, sixty, and the target is three. There are twelve cells, so the flat index runs from zero to eleven.

| Test | Index | Value | Next |
| --- | --- | --- | --- |
| 1 | 5 | 11 | lower |
| 2 | 2 | 5 | lower |
| 3 | 0 | 1 | upper |
| 4 | 1 | 3 | found |

The target is found in four tests. Each index becomes a row and a column by dividing by the number of columns and taking the remainder, so index five is row one column one, index two is row zero column two, and index one is row zero column one.

## The second official example of 74

The same matrix with the target thirteen.

| Test | Index | Value | Next |
| --- | --- | --- | --- |
| 1 | 5 | 11 | upper |
| 2 | 8 | 34 | lower |
| 3 | 6 | 16 | lower |

Index five is eleven, which is smaller, so the upper half is kept; index eight is thirty four, which is bigger, so the lower half is kept; index six is sixteen, which is bigger again, and the range empties. The answer is that thirteen is not there.

![Diagram: the ledger of columns](../diagrams/pk-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two by two grid] --> B[Column zero maximum is three]
    B --> C[Right neighbour four is bigger]
    C --> D[Column one maximum is four]
    D --> E[Left neighbour three is smaller]
    E --> F[Peak at row one column one]
```

</details>

## Where to read next

- [The row itself](../notes/17-find-peak-in-2d-matrix.md)
- [Halving the columns](../explanations/pk-columns.md)
- [The practice route](../problem-sets/pk-practice.md)
- [Chapter 23](../README.md)
