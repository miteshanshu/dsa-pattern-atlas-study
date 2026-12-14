# Sudoku Solver

[Backtracking](../README.md) | [Repository root](../../README.md)

## The row and what it asks

The row of the PDF is Sudoku Solver and its techniques are Constraint Satisfaction and Backtracking. The grid is nine by nine, some cells hold a digit from one to nine and the rest are empty, and the answer is a full grid in which every row, every column and every three by three box holds each digit once.

The lesson solves one puzzle both ways. The puzzle has fifty one empty cells. The flag form keeps one flag per digit for each row, each column and each box, so a candidate costs three lookups. The scanning form tests a candidate by walking its row, its column and its box, so it costs a comparison for every cell it reads. Both forms make four thousand two hundred and nine calls and reach a depth of fifty one, which is the number of empty cells, and the flag form spends a hundred and twelve thousand nine hundred and fifty six lookups against three hundred and thirty four thousand six hundred and fifty three comparisons.

![Diagram: Sudoku Solver](../diagrams/10-sudoku-solver.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Nine by nine grid"] --> B["Find the first empty cell"]
 B --> C["Test a digit against row, column and box"]
 C --> D["Place it and go deeper"]
 D --> E["Undo when the branch dies"]
 E --> F["A full grid ends the search"]
```

</details>

## Why one empty cell at a time

The search fills the first empty cell in row order. That choice is what makes the search small enough to read: the state is the grid itself, the next cell is decided by the grid and not by a list of choices, and a wrong digit is undone before the search moves on.

A candidate is legal when its row, its column and its box do not hold it yet. Those three tests are the whole constraint. Nothing else about a sudoku needs to be checked, because a full grid that passes all three for every cell is a solution, and the search never places a digit that fails them.

## The two forms

The flag form builds three arrays of flags before the search starts, from the digits the puzzle already holds. Each array has nine rows or lines and ten slots, so the digit one sits at index one and index zero stays unused. A candidate then costs three lookups and the flags are set on the way in and cleared on the way out, exactly as the previous lesson's column and diagonal flags were.

The scanning form keeps no extra state. For a candidate it walks the nine cells of the row, the nine of the column and the nine of the box, which is twenty seven comparisons at most, and it stops at the first cell that holds the digit.

## Why the flag form is worth it

The two forms make the same four thousand two hundred and nine calls, because they try the same digits in the same order and undo in the same order. The work counter shows the difference in what a call spends: a hundred and twelve thousand nine hundred and fifty six lookups against three hundred and thirty four thousand six hundred and fifty three comparisons on this puzzle, which is about three times the work for the form that reads the grid every time.

The gap is not a law. The flag form pays a fixed three lookups per candidate while the scanning form stops early when it finds a clash, so a puzzle with many early clashes narrows the gap. What does not change is the shape: the flag form's cost per candidate is constant and the scanning form's grows with the grid.

## Cost

The search visits every prefix of placements that survives the constraints. On this puzzle that is four thousand two hundred and nine calls for fifty one empty cells, which is far below nine to the fifty one. The memory is the grid, the recursion of depth fifty one, and in the flag form three arrays of nine rows of ten flags.

The worst case is not what the lesson promises. A puzzle with no solution is walked until every branch dies, and the tests use one so the reader can see that the answer is a null grid rather than a wrong one.

## What to read next

The [invariant](../explanations/sudoku-invariant.md) page argues why the search never writes a wrong grid and never misses the right one, the [contract](../explanations/sudoku-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/sudoku-search-forms.md) page puts the two forms and the candidate-list oracle side by side. The [ledger](../worked-examples/sudoku-ledger.md) follows the first empty cell of the puzzle through both forms.
