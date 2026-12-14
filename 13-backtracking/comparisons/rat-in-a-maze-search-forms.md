# Four ways to answer one maze

[Backtracking](../README.md) | [Repository root](../../README.md)

## The forms

The row is one walk asked four different ways. The path form keeps every path. The shortest form keeps the best path so far. The count form keeps a number. The bit mask form keeps the used cells as one integer instead of a matrix, which is the form the checker uses.

All four enter a cell the same way: it must be open and not used. All four leave it the same way: the mark is cleared before the next move is tried.

![Diagram: One walk, four answers](../diagrams/rat-in-a-maze-search-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One walk over the grid"] --> B["Keep every path"]
 B --> C["Keep the best path"]
 C --> D["Keep a count"]
 D --> E["Keep a bit mask"]
 E --> F["Same marks, same undo"]
```

</details>

## Where they differ

- The path form stores the paths it found, so its memory grows with the answers and not only with the grid.
- The shortest form stores one path and compares at the goal, so its memory is the depth of the search.
- The count form stores one number, which is why it is the cheapest of the three.
- The bit mask form stores one integer, so its state is a value that can be copied and compared without touching the grid.

The last difference is the reason the checker uses it. A mask can be held in a stack frame and compared to a stored set, which makes the oracle short enough to trust; a matrix has to be copied or undone.

## What the forms cost

The work is the same tree for all four, because the tree is decided by the moves and not by what is kept. The difference is the price of keeping an answer and the price of copying the state. For a grid with no walls the number of paths grows very fast, and the path form is the one that runs out of memory first.

## Which one to reach for

Ask for the paths when the caller needs the routes. Ask for the shortest when the caller needs one route and not the set. Ask for the count when the routes are only evidence that they exist. Use the mask when the grid is small enough for an integer and the state has to be copied, which is the case for a checker and for a search that must remember several sets at once.

## What is not compared here

This page does not compare the walk with a queue based search. A queue finds the shortest path without carrying the visited matrix into the recursion, and the lesson keeps to the recursive walk because the row is about the undo. The breadth first page of the chapter carries the queue.
