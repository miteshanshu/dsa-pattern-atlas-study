# Shortest Path in Binary Matrix

## What the row asks

The last three rows asked what a region holds, what the outside reaches, and how long a spread takes from many starts. This row asks for one number about one journey: the fewest cells on a clear path from the top left corner of a grid to the bottom right, or minus one when no clear path exists.

The walk is the chapter's breadth-first walk, and the new part is what it counts. A cell's level is its distance from the start, so the level of the destination is the length of the shortest path, and the walk stops the first time the destination is taken rather than at the end of the board.

## The eight neighbours

A step may go to any of the eight cells around it, corners included, which is what makes the diagonal step cost the same as the straight one. That is a property of the statement rather than of the walk: change it to four neighbours and the same code answers a different number.

Nothing else about the neighbours is new. They are computed from a row and a column, so no adjacency structure is built, and the grid itself is the mark because a visited cell can be written as blocked.

## Counting cells, not steps

The answer counts the cells on the path, so a single open cell answers one and the start cell is counted before the walk begins. Counting steps instead would answer zero for that board and one less everywhere else, which is the kind of off-by-one a statement's smallest example is there to catch.

The other end has the same care. A start that is blocked answers minus one before the walk runs, and so does an end that is blocked, because a path cannot begin or finish on a wall.

![Diagram: the shortest clear path](../diagrams/10-shortest-path-in-binary-matrix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Top left corner open?"] --> B["Queue the start"]
    B --> C["Take one ring a step"]
    C --> D["Reach the corner?"]
    D --> E["Answer the cells counted"]
```

</details>

## The same walk as a table

The second method answers the distance of every cell from the start rather than the length of one path. That is the same walk with its levels kept instead of counted once, and it is what a caller needs when the question is about more than the destination.

The table also makes the negative answer visible: a cell left at minus one is a cell no path reaches, so the destination's entry answers the question and every other entry explains it.

## The row's code

`GridBfs.shortestPath` walks eight neighbours and counts the cells it has taken, answering minus one when the start or the end is blocked or when the queue empties first. `GridBfs.distances` answers the step table for the same walk. `Q1091` hands its grid to the first, `Q909` walks a board whose squares are the vertices and whose snakes and ladders are jumps, and `GridBfsDemo` prints the lesson and both official example pairs.

The refusals are the chapter's usual four, with the value range narrowed to zero and one because a grid of a shortest path has only open and blocked.

## Where the row sits

This is the tenth row of chapter 24. The rows before it answered what a spread covers; this one answers how far a spread has to go, and the two problems paired with it put a board of squares and a board of cells side by side so the implicit graph is visible in both.
