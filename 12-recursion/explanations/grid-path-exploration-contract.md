# The contract of the grid class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the contract](../diagrams/grid-path-exploration-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["GridPaths counts, lists, finds"] --> B
 B["Input: a grid of 0 and 1"] --> C
 C["Output: a count or a path"] --> D
 D["Counts are checked by running"] --> E
 E["Grids are not changed"]
```

</details>

## What GridPaths promises

- The method `regionSize` takes a grid and a cell and returns the number of land cells joined to that cell by moves up, right, down and left. It returns 0 for water and for a cell outside the grid.
- `callsByRunning` runs the same search and counts the calls, with a call that returns at once counted too. For a land start it equals `1 + 4S`.
- `findPath` takes a grid, a start and a target and returns the cells of one path as the texts `r,c`, in order, or an empty list. The start and the target must be inside the grid.
- None of them changes the grid. The marks are kept in a separate array.
- They use recursion, so a region that is deeper than the stack allows throws `StackOverflowError`. The class does not guard against it.
- A grid must have at least one row and one column, and all rows must have the same length. The class does not check this.

## What the problem classes promise

- The method `islandPerimeter` of `IslandPerimeter` takes a grid with exactly one island and returns its perimeter, for 1 to 100 rows and columns by the official limits. It does not change the grid.
- The method `colorBorder` of `ColoringBorder` takes a grid, a cell and a colour, colours the border of the component of that cell and returns the grid. It changes the grid it is given. The official limits are 1 to 50 rows and columns, and values and colour from 1 to 1000.
- The method `longestIncreasingPath` of `LongestIncreasingPath` takes a matrix and returns the length of the longest path with increasing values, for 1 to 200 rows and columns and values up to 2^31 - 1 by the official limits. It does not change the matrix.

## What the classes do not promise

- They do not handle a grid deeper than the stack. The tests run the deepest cases on a thread with a 64 MB stack, and the default stack is shown on the practice page.
- They do not read grids from text. `GridBuild` reads rows of digits for the tests.
- The problem classes do not check inputs outside the official limits, and `IslandPerimeter` relies on the official guarantee of exactly one island.
- The method names of the problem classes follow the official problem names, but the saved official data has no Java method templates, so no online verdict is claimed.
- The standalone natives use no class of the module.
