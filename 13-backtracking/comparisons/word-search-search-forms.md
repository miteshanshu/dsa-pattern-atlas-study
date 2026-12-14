# Four ways to answer one board

[Backtracking](../README.md) | [Repository root](../../README.md)

## The forms

The row is one walk asked four ways. The existence form answers yes or no. The count form answers how many spellings there are. The path form keeps the spellings themselves. The mask form carries the used cells as one integer instead of a matrix, which is the form the checker uses.

All four enter a cell the same way, only when it holds the next letter and is unused, and all four clear the mark on the way out.

![Diagram: One walk, four answers](../diagrams/word-search-search-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One walk over the board"] --> B["Answer yes or no"]
 B --> C["Count the spellings"]
 C --> D["Keep the spellings"]
 D --> E["Carry a bit mask"]
 E --> F["Same marks, same undo"]
```

</details>

## Where they differ

- The existence form can stop early, which the lesson does not do, so its counter is the whole tree and not the first hit.
- The count form stores one number and keeps no path, so it is the cheapest of the three.
- The path form stores the spellings, so its memory grows with the answers and not only with the board.
- The mask form stores one integer, so its state can be held in a stack frame and compared to a stored set, which makes the reference short enough to trust.

## What the forms cost

The work is the same tree for all four, because the tree is decided by the board and the word and not by what is kept. The difference is the price of keeping an answer and the price of copying the state. A board where every cell holds the same letter has the most spellings, and it is the path form that runs out of memory first.

## Which one to reach for

Ask for the yes or no when the caller only needs to know whether the word is there. Ask for the count when the caller wants to know how many spellings exist. Ask for the paths when the routes are the answer. Use the mask when the board is small enough for an integer and the state has to be copied, which is the case for a checker.

## What is not compared here

This page does not compare the walk with a breadth first search over the same board. A queue can answer whether the word is there without the recursion, and the lesson keeps to the recursive walk because the row is about the undo. The chapter's breadth first page carries the queue.
