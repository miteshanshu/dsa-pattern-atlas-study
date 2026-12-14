[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the previous smaller row

## What the row already holds

The row's own question is the previous smaller position for every position, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks both build a height for every column and then need the same bounds, one with the stack and one without it.

## Pick one: 1504 Count Submatrices With All Ones, Medium

A matrix of zeros and ones, and the answer is how many submatrices are all ones. The official examples are a three by three matrix answering thirteen and a three by four matrix answering twenty four, and the method name numSubmat follows the official template. The official statement is at https://leetcode.com/problems/count-submatrices-with-all-ones/.

The lesson is a height per column that grows by one for every row that is still one and drops to zero otherwise. The number of all ones submatrices whose bottom edge is the current row is the sum of the smallest height over every subarray of heights, and two passes of the row's stack give each column the span in which it is that smallest height. Each column is then charged its height times the columns to its left and to its right, once.

## Pick two: 1727 Largest Submatrix With Rearrangements, Medium

A binary matrix whose columns may be reordered in any way, and the answer is the largest area of a submatrix of ones after the best reordering. The official examples are a three by three matrix answering four, a one by five matrix answering three, and a two by three matrix answering two, and the method name largestSubmatrix follows the official template. The official statement is at https://leetcode.com/problems/largest-submatrix-with-rearrangements/.

The lesson uses the same heights and then sorts them from the largest down, because the order of the columns is free: the first k heights give a band of height heights[k] and width k plus one. There is no stack here, and the page says so plainly, because the freedom to reorder is exactly what removes the need for a span.

## How the two fit the row

Both build a height per column row by row, which is the shape the row's stack is asked about, and both end in a product of a height and a width.

- 1504 needs the previous smaller value and the next smaller value of every column, which is the row's rule on both sides, and the strictness differs on the two passes so that equal heights are charged once.
- 1727 replaces the two passes with a sort, because a reorderable column order makes the nearest smaller value irrelevant.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 1504 on the first official example by hand, writing the heights after each row and the span of each column.
2. Walk 1727 on the same matrix and say why the sorted heights give a larger area than the stack would.
3. Change 1504's second pass to greater than or equal and say which submatrices are then counted twice.
4. Say what a matrix would have to look like for the two problems to agree.

![Diagram: 1504 charges each column](../diagrams/ps-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1504 charges each column"]
 A --> B["1727 sorts the heights"]
 B --> C["Both count a band"]
```

</details>

