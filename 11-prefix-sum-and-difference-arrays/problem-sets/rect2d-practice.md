# 2D Prefix Sum Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution and by the class of this row. The statements, examples and constraints come from the saved official records; every problem is free, and no online verdict is claimed. The saved records carry no Java method templates, so the method names are our own.

- [1292 Maximum Side Length of a Square with Sum Less than or Equal to Threshold](https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/) (Medium): the search form; every square is a rectangle query.
- [3070 Count Submatrices with Top-Left Element and Sum Less Than k](https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/) (Medium): the direct form; the answer is the table value itself.
- [2132 Stamping the Grid](https://leetcode.com/problems/stamping-the-grid/) (Hard): the two-pass form; one table for clear positions, one for coverage.

Honest edges. Problem 304, the immutable 2D range sum, is already implemented in the arrays chapter, and problem 1074 appears there and in the hashing chapter, so neither is repeated. Problem 1314, the matrix block sum, is already implemented in the Handbook, so it is not repeated here. The direct rectangle-query problems of the official catalogue are Medium, so no Easy problem was selected; the three picks cover the direct, search and two-pass forms.

![Diagram: the practice set](../diagrams/rect2d-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1292: try the largest side first"] --> B
 B["3070: count the table values at or under k"] --> C
 C["2132: clear positions, then coverage"] --> D
 D["Hints below, solutions at the end"]
```

</details>


## Hints

### 1292 Maximum Side Length of a Square with Sum Less than or Equal to Threshold (Medium)

<details>
<summary>Hint 1</summary>
A square is a rectangle with equal sides. Build the table once, and every candidate square is one four-corner query.
</details>

<details>
<summary>Hint 2</summary>
Try sides from `min(m, n)` downward and return the first side that fits anywhere; a side that fits ends the search.
</details>

<details>
<summary>Hint 3</summary>
The sum can reach past 10^9 on a 300 by 300 grid of large values. Keep the table in `long`.
</details>

### 3070 Count Submatrices with Top-Left Element and Sum Less Than k (Medium)

<details>
<summary>Hint 1</summary>
Every asked submatrix contains the top-left cell, so each one is the whole origin-anchored block to its bottom-right corner.
</details>

<details>
<summary>Hint 2</summary>
That block's sum is exactly `P[r][c]`. Build the table and count the entries at or under `k` in the same pass.
</details>

<details>
<summary>Hint 3</summary>
The budget `k` reaches 10^9 and the grid sums reach 10^9; compare in `long`.
</details>

### 2132 Stamping the Grid (Hard)

<details>
<summary>Hint 1</summary>
A stamp may start at `(r, c)` exactly when its `h x w` rectangle holds no occupied cell: a rectangle sum of zero.
</details>

<details>
<summary>Hint 2</summary>
An empty cell `(x, y)` is covered exactly when some clear start lies in rows `[x - h + 1, x]` and columns `[y - w + 1, y]`, clipped to the legal starts. That window is a rectangle over the grid of clear starts.
</details>

<details>
<summary>Hint 3</summary>
Build a second table over the clear-start grid and answer every cell's window in O(1). When the stamp is larger than the grid, no start exists; the answer is whether every cell is occupied.
</details>

## Order

Do 3070 first to see the table value answer a problem by itself, then 1292 to search over candidates at one query each, then 2132 to stack two passes of the same proof. The [ledger](../worked-examples/rect2d-ledger.md) traces the build and the query by hand, and the three solutions ([1292](../solutions/square-under-threshold-1292.md), [3070](../solutions/origin-submatrix-count-3070.md), [2132](../solutions/stamping-grid-2132.md)) embed the byte-for-byte sources each harness checks.
