# 2D Difference Array Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Two problems

Two official problems, each exercised by a tested standalone solution and by the class of this row. The statements, examples and constraints come from the saved official records; every problem is free, and no online verdict is claimed. The saved records carry no Java method templates, so the method names are our own.

- [2536 Increment Submatrices by One](https://leetcode.com/problems/increment-submatrices-by-one/) (Medium): the batch form; four marks per query, one prefix walk, and the grid is the answer.
- [598 Range Addition II](https://leetcode.com/problems/range-addition-ii/) (Easy): the collapsed form; the coverage argument survives but the grid cannot be built at the official limits, so the product of two minima is the code.

Honest edges. Problem 2132, whose stamping check is a rectangle-coverage question, is already taught in the previous row of this chapter with its own two tables, so it is not repeated. Problem 308, the mutable 2D range sum, is a paid problem in the official catalogue, and only free problems are selected; the saved record confirms it. The free rectangle-update problems of the official catalogue are these two, Easy and Medium, so no Hard problem was selected and the set has two members rather than three; this page says so rather than padding with a problem that does not use the technique.

![Diagram: the practice set](../diagrams/diff2d-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2536: batch the queries, rebuild the grid"] --> B
 B["598: min a times min b, no grid"] --> C
 C["Hints below, solutions at the end"]
```

</details>


## Hints

### 2536 Increment Submatrices by One (Medium)

<details>
<summary>Hint 1</summary>
Each query adds one to an inclusive rectangle. Batch every query into four marks of a difference grid one row and one column larger than the matrix.
</details>

<details>
<summary>Hint 2</summary>
Mark (r1, c1) and (r2 + 1, c2 + 1) with +1, and (r1, c2 + 1) and (r2 + 1, c1) with -1. Then rebuild each cell as the sum of every mark above and to its left.
</details>

<details>
<summary>Hint 3</summary>
Ten thousand queries can land on one cell. The rebuilt values fit an int here, but keeping the marks in long is the habit that survives the row.
</details>

### 598 Range Addition II (Easy)

<details>
<summary>Hint 1</summary>
Every operation paints from the origin: [0, a) x [0, b). Which cells are painted by every operation?
</details>

<details>
<summary>Hint 2</summary>
The cells with r < min a and c < min b are covered by all ops, and no cell can be covered more than ops.length times. The maximum is ops.length, and its count is min a * min b.
</details>

<details>
<summary>Hint 3</summary>
Do not build the grid: m and n reach 4 * 10^4, over 10^9 cells. Track two running minima, multiply in long, and handle the empty ops list, where every cell holds the maximum zero.
</details>

## Order

Do 2536 first to see the batch and the rebuild answer a problem by themselves, then 598 to see the coverage argument collapse to two minima when the grid is unbuildable. The [ledger](../worked-examples/diff2d-ledger.md) traces the marks and the walk by hand, and the two solutions ([2536](../solutions/increment-submatrices-2536.md), [598](../solutions/max-count-after-addition-598.md)) embed the byte-for-byte sources each harness checks.
