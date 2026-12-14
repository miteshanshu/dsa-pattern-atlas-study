[Trees](../README.md) | [Repository root](../../README.md)

# The order inside and between columns

## Two orders at once

A column has to be read top to bottom, and the columns have to be read left to right. A level walk gives both for free: it visits row by row, and inside a row from left to right, so appending each value to its own column's list keeps the rows in order, and reading the columns by number keeps them in place.

## Why a sorted map

The columns that appear are not known in advance, and the leftmost may be negative. A map keyed by the column number, read in key order, gives the columns in the order the page needs without a second sort.

## What the counters say

On the lesson tree the walk reports three levels and six visits, and the answer has five columns, which is one more than the number of columns the root's own path can reach.

## Where it goes wrong

- Reading the columns in insertion order, which follows the walk rather than the page.
- Sorting a column by value, which moves a deeper node above a shallower one.
- Appending during a depth-first walk, which mixes rows inside a column.
- Forgetting that the leftmost column may be negative, so a map keyed by position misses it.

![Diagram: the order](../diagrams/vrt-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Group by column] --> B[Read the columns in order]
  B --> C[A level walk keeps rows in order]
  C --> D[So each column reads top to bottom]
```

</details>
