# What the lesson code promises

[Backtracking](../README.md) | [Repository root](../../README.md)

## The methods

The lesson class holds six entry points. Two of them solve: the flag form and the scanning form. One finds the first empty cell, one counts the empty cells, one checks a full grid on its own, and one draws a grid as nine lines of text with a dot for an empty cell.

Each search returns a result record holding the grid it found, the number of calls it made, the most digits it placed at once, and a work count. The grid is null when the search finds nothing, so a caller can tell a solved puzzle from an unsolvable one without reading the grid. The work count is the point of the pair: the flag form adds three per candidate and the scanning form adds one per cell it reads.

## The limits

The lesson takes a nine by nine grid and nothing else, because sudoku is nine by nine and the boxes are three by three. A grid that is not nine rows of nine cells is refused with an illegal argument error, and so is a cell outside zero to nine.

A puzzle that already repeats a digit in a row, a column or a box is refused rather than answered. That is a deliberate choice: such a puzzle has no solution, and answering it with a null grid would hide a mistake in the caller's input. The search also never returns the array it was given: it copies the puzzle first, so a caller keeps the puzzle it passed in.

![Diagram: What a call promises](../diagrams/sudoku-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A nine by nine grid"] --> B["A repeated digit is refused"]
 B --> C["The puzzle is copied"]
 C --> D["The answer is a grid or null"]
 D --> E["Calls, depth and work are reported"]
```

</details>

## What is not promised

The lesson does not promise that the puzzle has exactly one solution, and it does not report how many it has. It returns the first grid the search reaches, which depends on the order the cells are filled and on the order the digits are tried.

The work count is a measure of the form's own steps and not a measure of time. Three lookups in the flag form and one comparison in the scanning form are counted as steps of their own kind, so the two numbers compare the shape of the cost and not two machines.

## The practice classes

The three practice classes carry their own small promises. The matrix class answers whether every row and every column of a square matrix holds one to n, and it refuses a matrix that is not square. The digit class returns every number of a given length whose neighbouring digits differ by a given amount, sorted ascending, and it refuses a length below one or a difference outside zero to nine. The letter class answers whether the words add up to the result, and it refuses an empty list of words or an empty result.
