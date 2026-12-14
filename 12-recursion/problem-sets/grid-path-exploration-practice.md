# Grid Path Exploration Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names follow the official problem names, and no online verdict is claimed. This row has one problem of each difficulty.

- [463 Island Perimeter](https://leetcode.com/problems/island-perimeter/) (Easy): find the perimeter of the one island in a grid.
- [1034 Coloring A Border](https://leetcode.com/problems/coloring-a-border/) (Medium): colour the border of the connected component of a cell.
- [329 Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) (Hard): find the length of the longest path of increasing values.

Honest edges. Problem 463 fits the lesson exactly, since it is the plain search with a value returned by each call. The oracle is a different formula, 4 times the land cells minus 2 times the touching pairs. Problem 1034 fits well, but the colouring has to wait until the walk is done, and the solution changes the grid it is given. Its oracle is a breadth-first search on a copy. Problem 329 fits only in part. It is a search through a grid, but it does not need seen marks, because the values only grow, and it needs a table of results to be fast, so it is memoised recursion and not the plain search of the lesson. Its oracle is a different method, a loop over the cells in order of value. Depth matters: 463 allows a grid of 100 by 100, so a call can be 10000 deep, and 329 allows 200 by 200, so a call can be 40000 deep. On the default stack of the main thread in this build, 463 held a full grid of 80 by 80 and overflowed at 100 by 100, and 329 held a snake of 200 by 200. Those were measured once. The tests run the deepest cases on a thread with a 64 MB stack and say so. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/grid-path-exploration-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["463: return 1 at water, Easy"] --> B
 B["1034: walk first, colour last"] --> C
 C["329: table of results, Hard"] --> D
 D["Deep grids need a big stack"] --> E
 E["Hints below, solutions at the end"]
```

</details>

## Hints

### 463 Island Perimeter (Easy)

<details>
<summary>Hint 1</summary>
Each land cell has four sides. Which sides count towards the perimeter?
</details>

<details>
<summary>Hint 2</summary>
What should a call return when it reaches water or the outside of the grid? What should it return for a land cell it has already seen?
</details>

<details>
<summary>Hint 3</summary>
A call returns 1 for water or the outside, because that is one side of the island. It returns 0 for a land cell that is already marked. Otherwise it marks the cell and adds the results of the four neighbours. The first land cell found is the start, since there is only one island.
</details>

### 1034 Coloring A Border (Medium)

<details>
<summary>Hint 1</summary>
When is a cell of the component on the border? Think of its four neighbours and of the edge of the grid.
</details>

<details>
<summary>Hint 2</summary>
What happens to a neighbour that looks at a cell you have already coloured?
</details>

<details>
<summary>Hint 3</summary>
Walk the component and mark each cell as seen. A cell is on the border when a neighbour is outside the grid or has another value. Keep those cells in a list, and give them the new colour only after the walk is done.
</details>

### 329 Longest Increasing Path in a Matrix (Hard)

<details>
<summary>Hint 1</summary>
Can a path come back to a cell it has left? What does that say about seen marks?
</details>

<details>
<summary>Hint 2</summary>
Define the result of a call for one cell. How is it made from the results of the neighbours with a larger value?
</details>

<details>
<summary>Hint 3</summary>
The result for a cell is 1 plus the best result among the neighbours with a larger value, or 1 if there is none. Store it, so that every cell is worked out once. The answer is the largest result over all cells.
</details>

## Order

Do 463 first, since it is the search itself with a value returned by each call. Then 1034, where the work is kept until the walk ends. Then 329, where a table of results replaces the marks. The [ledger](../worked-examples/grid-path-exploration-ledger.md) works small cases by hand, and the three solutions ([463](../solutions/island-perimeter-463.md), [1034](../solutions/coloring-a-border-1034.md), [329](../solutions/longest-increasing-path-329.md)) embed the byte-for-byte sources the harness checks.
