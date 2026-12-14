[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the maximal rectangle row

## What the row already holds

The row's own question is the largest rectangle of ones in a matrix, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks both look for a square inside a grid, which is the row's rectangle with the four sides tied together.

## Pick one: 1139 Largest 1-Bordered Square, Medium

A grid of zeros and ones, and the answer is the number of cells in the largest square subgrid whose border is all ones, with the inside free to hold anything. The official examples are a three by three grid with a hole in the middle answering nine, because only the border has to be ones, and a single row of one, one, zero, zero answering one. The official statement is at https://leetcode.com/problems/largest-1-bordered-square/ and the method name largest1BorderedSquare follows the official template.

The lesson is the row's run read in two directions: the run of ones to the right of a cell and the run of ones below it, from two passes. A side is possible at a corner when all four of those runs reach it, so the largest side is found by trying the biggest first.

## Pick two: 1895 Largest Magic Square, Medium

A grid of integers, and the answer is the side of the largest square whose every row, every column and both diagonals sum to the same number. The official examples are a four by five grid answering three, with the three by three square from row one column one summing to twelve on every line, and a three by four grid answering two. The official statement is at https://leetcode.com/problems/largest-magic-square/ and the method name largestMagicSquare follows the official template.

The lesson is the row's per-row work made cheap by prefix sums: a row sum or a column sum is one subtraction, so a square is checked in time proportional to its side, and the largest side is tried first.

## How the two fit the row

- 1139 needs a border rather than a filled rectangle, so it keeps runs instead of heights and the four runs replace the four sides of the row's rectangle.
- 1895 needs sums rather than ones, so it keeps prefix sums instead of heights and the equal sums replace the shortest bar.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 1139 on the first official example and write the four runs at each corner of the three by three square.
2. Say why the inside of the square does not matter, and what changes if it does.
3. Walk 1895 on the first official example and write the row sums of the three by three square.
4. Say why the largest side is tried first, and what the answer is when no square of side two is magic.

![Diagram: 1139 borders a square](../diagrams/mr-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1139 borders a square"]
 A --> B["1895 sums a square"]
 B --> C["Both scan a grid"]
```

</details>

