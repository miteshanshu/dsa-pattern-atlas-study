# Rat in a Maze

[Backtracking](../README.md) | [Repository root](../../README.md)

## The row and what it asks

The row of the PDF is Rat in a Maze and its technique is DFS + Visited Matrix + Undo. The maze is a grid where a zero is an open cell and a one is a wall, and the walk starts at the top left cell and ends at the bottom right cell. A path may not step on the same cell twice, so the walk carries a visited matrix that marks the cells of the current path and clears them again on the way out.

The lesson maze has three rows and four columns with one wall in the middle:

```text
....
..#.
....
```

It has seven paths from the top left to the bottom right. The walk makes thirty eight calls, reaches ten cells at its deepest, tries thirty seven moves, and the shortest path is D D R R R.

![Diagram: Rat in a Maze](../diagrams/11-rat-in-a-maze.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Open cell"] --> B["Mark it visited"]
 B --> C["Try down, right, up, left"]
 C --> D["Enter an open unvisited cell"]
 D --> E["A dead end returns"]
 E --> F["Clear the mark and undo the move"]
```

</details>

## Why the visited matrix is needed

Without a mark the walk could step back onto a cell it has just left, and then back again, forever. The mark is what turns the grid into a tree of paths: a cell may appear once in a path, and the walk only enters a cell that is open and unmarked.

The mark is also why the undo matters. The visited matrix is one array shared by the whole search, so a cell that stays marked after a branch returns would be refused by every later branch, and paths that need that cell would be lost. Clearing the mark restores the state exactly, which is what makes the walk a walk of a tree rather than a walk of a graph with a growing set of dead cells.

## The four moves and their order

The walk tries down, right, up and left, in that order, which is why the first path it finds for the lesson maze is D D R R R: down twice, then right three times. The order does not change which paths exist; it changes the sequence of the answer and the order in which branches are walked.

Going up and left is what makes the visited matrix necessary in both directions. A walk that only moved down and right could never return to a cell, so a mark would be enough without the undo. With all four moves, a branch can come back near its own path, and only the undo keeps the grid honest.

## Three questions from one walk

The lesson answers three questions with the same walk. The path form keeps every path it reaches. The shortest form keeps only the best path so far, comparing lengths at the goal. The count form keeps no path at all and adds one at the goal, which is the same tree walked with the answer as a number.

That is why the three share the shape of their cost and not the size of their memory. All three mark and unmark the same cells in the same order, and the path form is the one that pays for keeping the answers.

## Cost

The walk visits every simple path from the start to the goal, so its work is the number of those paths times their length, and the memory is the visited matrix, the path being built and the recursion, whose depth is at most the number of cells. The lesson maze has twelve cells and seven paths, so the walk is small enough to follow by hand; a grid with no walls has far more paths, which is why the lesson keeps the maze small.

## What to read next

The [invariant](../explanations/rat-in-a-maze-invariant.md) page argues why every path appears once and no illegal path appears at all, the [contract](../explanations/rat-in-a-maze-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/rat-in-a-maze-search-forms.md) page puts the three questions and the bit mask oracle side by side. The [ledger](../worked-examples/rat-in-a-maze-ledger.md) follows the lesson maze through the walk cell by cell.
