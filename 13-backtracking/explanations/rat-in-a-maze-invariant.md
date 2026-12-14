# Why every path appears once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

The walk writes every path from the top left cell to the bottom right cell that moves between open cells and never repeats a cell, and it writes each of them once. No path that steps on a wall or repeats a cell is written.

The argument has two halves. Everything written is a path, because a cell is entered only when it is open and unmarked, and the walk records only at the goal. Every legal path is written, because following a path through the walk chooses, at each step, the move that path makes, and that move is legal at that moment.

![Diagram: One path, one route](../diagrams/rat-in-a-maze-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A legal path"] --> B["Its first move is open"]
 B --> C["The walk takes that move"]
 C --> D["Each later move is still legal"]
 D --> E["The marks hold exactly the path so far"]
 E --> F["So the route is unique"]
```

</details>

## Why there is only one route

A path is a sequence of moves, and the walk takes the moves in the order the path gives them. There is no second route, because a route is exactly that sequence: the walk has no choice about which move to make when it follows a given path. That is what the visited matrix buys. Without it, a path could be walked in a different order of the same cells, and the answer would hold several routes for one path.

## Why the undo cannot lose a path

A mark is cleared when the walk leaves a cell, so the matrix always describes the path from the start to the current cell and nothing else. When the walk returns to a cell and tries its next move, the state is exactly what it was before the branch that just died, so the next branch starts from the same state.

If the mark were not cleared, the matrix would describe the union of every branch walked so far, and a later path that shares a cell with an earlier branch would be refused. That is the failure the undo prevents, and it is why the tests compare the walk against an oracle that carries the used cells as a bit mask instead of a matrix.

## What this does not cover

The argument says nothing about the order of the answers, which follows the order of the moves and is not promised. It also says nothing about how many paths a grid has, which is the count form's question and not a formula the lesson derives. And it says nothing about the shortest path being unique: the walk returns the first shortest path it reaches, and a grid may have several of the same length.
