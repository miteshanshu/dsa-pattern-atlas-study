[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the largest rectangle row

## What the row already holds

The row's own question is the largest area under a histogram, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks both bound a cell of a grid by the runs around it, which is the row's question asked per cell rather than per bar.

## Pick one: 1277 Count Square Submatrices with All Ones, Medium

A matrix of zeros and ones, and the answer is how many square submatrices are all ones. The official examples are a three by four matrix answering fifteen, with ten squares of side one, four of side two and one of side three, and a three by three matrix answering seven. The official statement is at https://leetcode.com/problems/count-square-submatrices-with-all-ones/ and the method name countSquares follows the official template.

The lesson is the row's heights read per cell: the run of ones above a cell is a bar, and the largest square that ends at the cell is one more than the smallest of its three neighbours, so one pass counts every square without checking any of them cell by cell. The page says plainly that no stack is used, because the ordering that the row's stack provides is already carried by the grid's own neighbours.

## Pick two: 764 Largest Plus Sign, Medium

A grid of ones with some mines, and the answer is the order of the largest axis-aligned plus sign of ones, where the order is one plus the arm length. The official examples are a five by five grid with one mine at row four column two answering two, and a one by one grid with its only cell mined answering zero. The official statement is at https://leetcode.com/problems/largest-plus-sign/ and the method name orderOfLargestPlusSign follows the official template.

The lesson is four passes, one per direction, giving the run of ones from every cell in that direction. The order at a cell is the smallest of the four runs, which is the row's bound question with four bounds instead of two, and the largest order over the grid is the answer.

## How the two fit the row

Both ask how far a cell's run reaches, which is the width the row's stack measures for a bar.

- 1277 bounds a cell by the three neighbours that end a square, so the count is a sum of the same widths the row measures.
- 764 bounds a cell by the nearest mine in each of four directions, which is the row's nearest shorter bar in two directions and its mirror in the other two.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 1277 on the first official example and write the square side that ends at each cell.
2. Say why the smallest of the three neighbours is the right bound and not the average or the largest.
3. Walk 764 on the first official example and write the four arm lengths at the centre.
4. Say what the answer is when every cell is mined, and why the pass still returns zero.

![Diagram: 1277 counts squares](../diagrams/lr-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1277 counts squares"]
 A --> B["764 bounds four arms"]
 B --> C["Both bound a cell"]
```

</details>

