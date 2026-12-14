# 74. Search a 2D Matrix

## The statement

A matrix is given whose rows rise to the right and whose first value of each row is greater than the last value of the row above. A target is given, and the answer says whether it is present.

The official examples use the matrix of one, three, five, seven, ten, eleven, sixteen, twenty, twenty three, thirty, thirty four and sixty, with a target of three, which answers true, and the same matrix with a target of thirteen, which answers false.

## Hints

Read the rows one after another. The end of a row is smaller than the start of the next, so the whole matrix is one sorted array written in rows. A sorted array is a search you already know.

The only new step is turning an index of that array into a row and a column.

## The solution

Search the index range from zero to the number of cells minus one. A middle index is a row and a column: the row is the index divided by the number of columns, and the column is the remainder. Compare that value with the target and halve as usual.

```java
int low = 0;
int high = matrix.length * cols - 1;
while (low <= high) {
    int mid = low + (high - low) / 2;
    int value = matrix[mid / cols][mid % cols];
    if (value == target) {
        return true;
    }
    if (value < target) {
        low = mid + 1;
    } else {
        high = mid - 1;
    }
}
return false;
```

## Why the row and column arithmetic is exact

Every row holds exactly the number of columns, so the first index of row r is r times the number of columns. Dividing an index by the number of columns gives the row it sits in, and the remainder gives its place in that row. Because the matrix is a rectangle, the arithmetic never needs a special case for the last row.

## What it costs

The search halves the number of cells, so it takes a logarithmic number of tests, and each test reads one value and does one division and one remainder. Nothing is copied and no row is scanned.

This is the contrast the row keeps: the peak grid has a direction and no order, so its halving moves over columns, while this matrix has an order and no direction, so its halving moves over cells.

![Diagram: one index over the whole grid](../diagrams/pk-solution-74.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Middle of the flat index] --> B[Row is index divided by columns]
    B --> C[Column is index remainder columns]
    C --> D{Value equals target?}
    D -->|yes| E[Found]
    D -->|smaller| F[Search the upper half]
    D -->|bigger| G[Search the lower half]
```

</details>

## Where to read next

- [The practice route](../problem-sets/pk-practice.md)
- [1901. Find a Peak Element II](find-a-peak-element-ii-1901.md)
- [Three ways to search a grid](../comparisons/pk-forms.md)
- [Chapter 23](../README.md)
