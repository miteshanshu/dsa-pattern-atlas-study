# Grid Path Exploration

[Recursion](../README.md) | [Repository root](../../README.md)

## A call for a cell

A grid is rows and columns of cells. In this lesson a cell is land (value 1) or water (value 0), and a move goes up, right, down or left. The PDF row is Grid Path Exploration and names one technique, Recursive DFS. DFS means depth first: leave a cell by one move and keep going as far as possible before trying another move.

The state of a call is one cell. A call returns at once in three cases: the cell is outside the grid, the cell is water, or the cell has been seen before. Otherwise it marks the cell as seen and makes one call for each of its four neighbours, in the order up, right, down, left. A tree has no cycles, so a tree call needs no marks. A grid has cycles, because a step right and a step left return to the same cell, and without the marks the calls would never stop.

The cell marks are what make the search finish. Many calls can reach the same land cell, but only the first one does the work, and the rest return at once.

The grid `0100`, `1110`, `0100`, `1100` has 7 land cells, all joined. A call from the cell in row 0, column 1 returns 7 and the search makes 29 calls: 1 for the start and 4 for each of the 7 land cells. A call from a water cell makes 1 call and returns 0.

![Diagram: Grid Path Exploration](../diagrams/15-grid-path-exploration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call gets one cell"] --> B
 B["Outside, water or seen: return"] --> C
 C["Mark the cell as seen"] --> D
 D["Call up, right, down, left"] --> E
 E["Add up what the calls return"]
```

</details>

## What the marks mean

A mark says that a call for this cell has started. It is never removed in the region count, so every land cell is worked on once. The path search in the class `GridPaths` removes a cell from the path when it led nowhere, but it keeps the mark, so a dead end is not explored a second time. A search that removes the mark as well finds every simple path, and that can take exponentially many calls. This lesson does not do that.

## What the calls cost

A region of `S` land cells makes `1 + 4S` calls, because every land cell makes four calls and the start makes one. The calls waiting at one time are a chain of different land cells plus one call that returns at once, so at most `S + 1`. On a grid of 100 by 100 land cells that is up to 10000 calls waiting. In one measurement on the build machine, the solution for problem 463 on a full grid held 80 by 80 on the default stack of the main thread and overflowed at 100 by 100. It was measured once and is not a promise of the repository. The tests for the deepest cases run on a thread with a 64 MB stack.

## What a call owns

A call owns its cell and the promise that it marks every unmarked land cell that can be reached from its cell through unmarked land, and returns how many it marked. It does not own the grid or the marks. They are shared, and a call only adds a mark.

## What the task asks

The PDF row names one technique, Recursive DFS. The same name appears in later rows of the PDF, and this lesson covers it for grid path exploration only. Three questions guide this lesson.

1. What is the state of a call, and when does it return at once?
2. Why are the marks needed, and when are they removed?
3. How many calls does a search make, and how deep can it go?

## The shape beyond one region

The same call can answer other questions. It can return a count, such as the size of a region. It can return an edge count, as in problem 463, where a call returns 1 for each side that touches water. It can collect cells, as in problem 1034, where the border cells are kept and coloured after the walk. It can return a stored best value, as in problem 329, where the grid has no cycles for increasing paths and a table of results replaces the marks.

## Mistakes worth naming

- Forgetting the marks, so the calls go back and forth for ever.
- Checking the bounds after reading the cell, which reads outside the grid.
- Marking the cell after the four calls instead of before them.
- Confusing a row with a column when the grid is not square.
- Changing the grid while other cells still need its old values, as in problem 1034.
- Assuming the default stack holds a grid of 10000 cells.

## Habits that keep it correct

- Say what the state is and when a call returns before you write it.
- Write the checks in the order: bounds, blocked, seen.
- Run a grid of 1 cell, a line, and a grid with two separate regions by hand.
- Count the calls and compare with `1 + 4S`.
- Check the answer against a loop with a stack or a queue.

## Questions to answer before moving on

- How many calls does a region of 5 land cells make?
- Why does a call that finds a seen cell return 0 and not 1 in the region count?
- What goes wrong if a call marks its cell after the four calls?
- Why can a search for one path keep the marks of dead ends?
- How deep can the calls go on a grid of 200 by 200?

## Where to go next

Read [why the search is correct](../explanations/grid-path-exploration-proof.md), the [contract of the classes](../explanations/grid-path-exploration-contract.md), and the [comparison of the recursion and a loop with a stack](../comparisons/grid-path-exploration-versus-loop.md). Then follow the [worked ledger](../worked-examples/grid-path-exploration-ledger.md) and solve the [practice set](../problem-sets/grid-path-exploration-practice.md): 463, 1034 and 329. The guide is [Recursive DFS](../../patterns/recursive-dfs.md). The previous lesson is [Tree Traversal](14-tree-traversal.md), where the same walk has no cycles.
