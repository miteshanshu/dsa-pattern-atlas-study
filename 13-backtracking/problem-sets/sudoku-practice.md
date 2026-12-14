# Practice: three problems on grids, digits and letters

[Backtracking](../README.md) | [Repository root](../../README.md)

## How these were chosen

Each problem below is free on LeetCode and was not used anywhere else in either repository. The first asks whether a square matrix is a Latin square, the second asks for every number of a length whose neighbouring digits differ by a fixed amount, and the third asks whether letters can be given digits so that the words add up. The first is the row's constraint read as a check rather than a search, the second is the row's walk over the digits of a line, and the third is the row's shape with a constraint that can be tested before a column is finished.

![Diagram: From a grid to an equation](../diagrams/sudoku-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three problems"] --> B["2133 rows and columns"]
 B --> C["967 neighbouring digits"]
 C --> D["1307 letters to digits"]
 D --> E["A check, a walk and a sum"]
```

</details>

## Easy: Check if Every Row and Column Contains All Numbers, 2133

The input is an n by n matrix of numbers from one to n, and the answer is whether every row and every column holds each number once.

One flag array per row and one per column answer it in two passes, which is the row's flag form without the search: no digit is placed, and the question is whether the lines already hold everything. The [solution](../solutions/check-if-every-row-and-column-contains-all-numbers-2133.md) page has the code.

## Medium: Numbers With Same Consecutive Differences, 967

The input is a length and a difference, and the answer is every number of that length whose neighbouring digits differ by exactly the difference, with no leading zero.

The walk extends one digit at a time, so it is the row's placement and undo read as building a number instead of filling a grid. Two candidates come from each last digit, the one above it and the one below it, and the result is sorted because the walk reaches the numbers in the order of their first digit. The [solution](../solutions/numbers-with-same-consecutive-differences-967.md) page shows the walk and the brute force the tests use.

## Hard: Verbal Arithmetic Puzzle, 1307

The input is a list of words and a result, and the answer is whether every letter can take a digit so that the words add up to the result, with different letters on different digits and no leading zero.

The search assigns letters column by column from the right and checks each column as soon as its letters are all assigned. That check is the constraint that keeps the search small, and it is stronger than the sudoku row's test because a finished column already decides a digit and a carry. The [solution](../solutions/verbal-arithmetic-puzzle-1307.md) page states the column check and the permutation search the tests use.

## What to notice

The first problem is the row's constraint with no search behind it, the second is the row's walk with one candidate at a time, and the third is the row's shape with a constraint that can be checked a column at a time instead of only at the end. The lesson's three flags and the third problem's column sum are the same idea: keep enough state that a wrong branch is refused before it is walked.
