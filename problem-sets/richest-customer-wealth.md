# Richest Customer Wealth: aggregate inside each row

[Richest Customer Wealth](https://leetcode.com/problems/richest-customer-wealth/), LeetCode 1672, Easy. Official statement and metadata verified on 22 November 2026.

## Recognition

Each row has its own total, and the result is the maximum of those totals. The row accumulator belongs inside the outer loop; the best-so-far value belongs outside.

## Increasing hints

1. Find the sum of one customer's row.
2. Reset that sum before processing the next customer.
3. Retain only the largest completed row total.

## Original solution

For rows `[1,5]`, `[7,3]` and `[3,5]`, the row sums are 6, 10 and 8. The best-so-far value becomes 6, then 10, then stays 10. A single whole-matrix total would answer a different question.

Before each new row, best stores the maximum total of all completed rows. The inner loop computes exactly the current row's total. Comparing it with best extends the invariant to include that row. After the last row, best is the requested maximum.

## Implementation and contract

Use `AtlasPractice.richestWealth` in [the compiled source](../01-programming-fundamentals/src/main/java/atlas/basics/AtlasPractice.java). It requires a nonempty rectangular matrix and uses checked int row addition. The original positive small amounts fit int. The utility also handles negative values outside the original constraints by initialising best to Integer.MIN_VALUE instead of zero. Null or ragged rows are rejected.

There is no useful asymptotic shortcut for one query over arbitrary supplied cells because a cell can change its row's total and the answer. Precomputed row totals would change the input situation.

## Complexity and checks

For R rows and C columns, time is O(RC), with O(1) auxiliary state. The input matrix is not copied or mutated. Tests include unequal row totals, all-negative extended input, ragged rows and overflow. Forgetting to reset row total would make later customers inherit earlier money. Initialising best to zero would be wrong for the extended negative-input contract.

[Matrix traversal](../patterns/matrix-traversal.md) | [Independent-case state](../patterns/independent-cases.md) | [Root](../README.md)
