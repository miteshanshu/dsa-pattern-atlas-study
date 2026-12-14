# Ledger: the searches of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

## The lesson grid

The grid is `0100`, `1110`, `0100`, `1100`, with rows from the top.

- It has 7 land cells: (0,1), (1,0), (1,1), (1,2), (2,1), (3,0) and (3,1). They are all joined.
- A search from (0,1) returns 7 and makes 29 calls, which is `1 + 4 * 7`.
- A search from the water cell (0,0) returns 0 and makes 1 call.
- The path search from (3,0) to (0,1) returns `3,0`, `3,1`, `2,1`, `1,1`, `0,1`. From (3,0) the call up is water, the call right reaches (3,1), then up reaches (2,1), then up (1,1), then up (0,1), the target.
- The ring `111`, `101`, `111` from (0,0) to (2,2) gives `0,0`, `0,1`, `0,2`, `1,2`, `2,2`. The first move that works is right, so the path goes along the top and down the right side. The way down the left side is as short, so here the first path is also a shortest one.
- The grid `101`, `101` from (0,0) to (0,2) gives an empty list, because the two columns of land are not joined.
- A full grid of 3 by 3 has 9 cells and the search makes 37 calls, which is `1 + 4 * 9`.
- A full grid of 100 by 100 makes 40001 calls, and the tests run it on a thread with a large stack.

## Problem 463 Island Perimeter

The lesson grid is the first official example. It has 7 land cells and 6 pairs of cells that touch: (0,1) with (1,1), (1,0) with (1,1), (1,1) with (1,2), (1,1) with (2,1), (2,1) with (3,1) and (3,0) with (3,1). Each land cell has 4 sides and each touching pair hides 2 of them, so the perimeter is `4 * 7 - 2 * 6 = 16`.

The recursion reaches 16 in another way. It adds 1 for each call that reaches water or the outside. Of its 29 calls, 16 return 1, 7 mark a land cell, and 6 reach a land cell that is already marked and return 0. The 6 are the 12 touching moves, 6 pairs in 2 directions, minus the 6 that were first visits. The single cell `1` gives 4 and the row `1 0` gives 4, the other two official examples.

## Problem 1034 Coloring A Border

- The grid `1 1`, `1 2` with the cell (0,0) and colour 3 has a component of three cells with value 1. The cell (1,0) touches the cell (1,1) with value 2, and the cells (0,0) and (0,1) are on the top edge. All three are on the border, so the answer is `3 3`, `3 2`.
- The grid `1 2 2`, `2 3 2` with the cell (0,1) and colour 3 has a component of three cells with value 2: (0,1), (0,2) and (1,2). All three are on the border, so the answer is `1 3 3`, `2 3 3`.
- The grid of nine cells of value 1 with the middle cell and colour 2 is one component. Its 8 outer cells are on the border, and the middle cell has four neighbours in the component, so it is not on the border. The answer is `2 2 2`, `2 1 2`, `2 2 2`.
- Why the colouring waits: if the walk coloured a cell as soon as it knew the cell was on the border, a neighbour that looks at that cell later would see a different colour and think it touches another component. In the nine cell example the middle cell would then be coloured as well. So the solution collects the border cells and colours them after the walk.

## Problem 329 Longest Increasing Path in a Matrix

- The grid `9 9 4`, `6 6 8`, `2 1 1` gives the table of results `1 1 2`, `2 2 1`, `3 4 2`. The largest entry is 4, at the bottom middle cell, with the path 1, 2, 6, 9. The search makes 18 calls with the table and would make 23 without it.
- The grid `3 4 5`, `3 2 6`, `2 2 1` gives the table `4 3 2`, `1 4 1`, `2 1 2`. The answer is 4, for 3, 4, 5, 6 from the top left cell, or 2, 4, 5, 6 from the middle. Moving diagonally is not allowed. The search makes 18 calls with the table and 23 without.
- The grid `1 2 3`, `4 5 6`, `7 8 9` has answer 5, for example 1, 2, 3, 6, 9. It makes 21 calls with the table and 53 without.
- The grid with the value `i + j` in the cell `(i, j)`, 9 by 9, has answer 17. It makes 225 calls with the table and 184655 without. For 5 by 5 the counts are 65 and 887. This is why the table matters: without it the same cell is worked out again by every path that reaches it.
- The grid `5 5`, `5 5` gives 1, because a path needs a strictly larger value at each step.

![Diagram: the ledger](../diagrams/grid-path-exploration-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Lesson grid: 7 cells, 29 calls"] --> B
 B["463: 16 sides, 6 pairs"] --> C
 C["1034: border cells, colour last"] --> D
 D["329: table of results, 18 calls"]
```

</details>

