# Three ways to search a grid

The chapter now holds three searches that all take a grid and all halve something. What separates them is what the halving moves over and what one test has to read.

| Search | Moves over | One test reads | Answers |
| --- | --- | --- | --- |
| Columns | columns | row max, neighbours | a peak cell |
| Flat index | one index | one value | found or not |
| Values | values | staircase count | a value |

## Columns

The row on this page halves the columns and lets the maximum of the middle column decide the side. The test reads a whole column plus two cells, so it costs the number of rows, and the halving costs a logarithmic number of tests. The answer is a position, and the grid never has to be ordered.

## One index

Search a 2D Matrix halves a single index over the whole grid, because the grid is sorted in a way that makes it one sorted array: each row rises, and each row starts after the row above ends. A middle index is turned into a row and a column by dividing and taking the remainder. The test reads one value, so it costs one comparison, and the answer is whether the target is there.

That search needs the ordering to exist. On the peak grid there is no such order, so the flat index has nothing to compare against and the column search is what remains.

## Values

Kth Smallest in Sorted Matrix, the row before this one, halves the range of values rather than an index, and its test is the staircase count of everything at or below a candidate. Its test costs the number of rows, like this row's, but it moves over the values, and it answers a value rather than a position.

## Which one a grid invites

The question decides. Ask whether a target is present and the grid is sorted, and one index is enough. Ask for the k-th smallest value in a grid sorted along both axes, and the answer is a value, so the search moves over values. Ask for a peak, and nothing is sorted, so the only thing to halve is a direction, and the column maximum is what turns a column into a direction.

![Diagram: three ways to search a grid](../diagrams/pk-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A grid and a question] --> B{What is searched?}
    B -->|columns| C[Row maximum decides the side]
    B -->|flat index| D[One sorted array in disguise]
    B -->|values| E[A staircase count decides the side]
    C --> F[A peak cell]
    D --> G[Found or not found]
    E --> H[A value from the grid]
```

</details>

## Where to read next

- [The row itself](../notes/17-find-peak-in-2d-matrix.md)
- [The ledger of columns](../worked-examples/pk-ledger.md)
- [Kth smallest in a sorted matrix](../notes/16-kth-smallest-in-sorted-matrix.md)
- [Chapter 23](../README.md)
