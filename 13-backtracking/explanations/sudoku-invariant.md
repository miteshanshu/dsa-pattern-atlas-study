# Why the search writes only a real grid, and always one

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

The search either returns a full grid that is a solution or returns nothing, and when the puzzle has a solution it finds one. It never returns a grid that repeats a digit in a row, a column or a box.

The argument has two halves. Everything returned is a solution, because a digit is placed only after the row, the column and the box refuse it nothing, and the search only stops successfully when no empty cell is left. Every solution of the puzzle is reachable, because following a solution through the search chooses, at each empty cell, the digit that solution puts there, and that digit is legal at that moment.

![Diagram: One grid, one path](../diagrams/sudoku-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The puzzle"] --> B["Every digit placed is legal"]
 B --> C["So any full grid returned is a solution"]
 C --> D["A solution's digits are legal where it puts them"]
 D --> E["So its path is never refused"]
 E --> F["The search finds it"]
```

</details>

## Why the order of the cells does not matter

The search fills the first empty cell in row order, and that order is fixed for the whole search. It matters for speed and for the sequence of the grids the search walks, and it does not matter for correctness: any order that fills every cell once would find the same set of solutions, because the constraint on a digit depends on the other digits in its line and not on when they were placed.

That is also why the two forms agree. They fill the cells in the same order and test the same three constraints, so they walk the same tree of placements and reach the same grid.

## Why a dead branch is final

A branch dies when every digit from one to nine is refused at the first empty cell, or when a deeper branch has already died and there is no digit left to try. Nothing placed later can make a refused digit legal, because a refusal depends on digits already on the grid and those do not change while the search is below them.

Undoing a placement restores the state exactly: the cell goes back to zero, and in the flag form the three flags that were set for it are cleared. That is what makes the search a walk of a tree rather than a walk of the grid.

## What this does not cover

The argument says nothing about how many solutions a puzzle has. The lesson returns the first grid it finds, and it does not promise that the puzzle has only one. It also says nothing about the order of the answer or about speed: a puzzle with no solution is walked until every branch dies, and the cost of that is the search's, not the argument's.
