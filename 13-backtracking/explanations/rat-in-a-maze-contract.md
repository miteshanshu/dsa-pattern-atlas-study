# What the lesson code promises

[Backtracking](../README.md) | [Repository root](../../README.md)

## The methods

The lesson class holds six entry points. Three of them walk the maze: the path form, the shortest form and the count form. One checks a move string against the maze, one draws the maze as text, and the record they return carries the paths, the number of calls, the deepest path and the number of moves tried.

The three walks share the same state: a visited matrix, a path being built and the recursion. They differ in what they keep at the goal, which is every path, the best path so far, or a number.

## The limits

The maze is any grid of zeros and ones with at least one row and one column, and every row must have the same length. A cell other than zero or one is refused, and so is a start cell that is a wall, because a maze whose start is closed has no path and answering it with an empty list would hide a mistake in the caller's input.

The walk never changes the maze it was given. The visited matrix is its own, and the path it builds is its own, so a caller can walk the same maze again with the same answer.

![Diagram: What a call promises](../diagrams/rat-in-a-maze-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A grid of zeros and ones"] --> B["Every row the same length"]
 B --> C["The start cell must be open"]
 C --> D["Paths, calls, depth and moves"]
 D --> E["The maze is unchanged"]
```

</details>

## What is not promised

The sequence of the paths inside the answer is not part of the promise. It follows the order of the moves, down, right, up and left, and a different order of the moves would give the same set in another sequence.

The shortest form returns the first shortest path it reaches and does not promise that it is the only one. The count form returns a number and keeps no path, so it is the form to use when the answer is only how many.

## The practice classes

The three practice classes carry their own small promises. The island class answers the perimeter of the one island in a grid, and it refuses a null grid and an empty one. The room class answers whether every room can be reached from room zero, and it refuses a null list and a key that names a room that does not exist. The increasing class answers how many strictly increasing paths a grid has, modulo one thousand million and seven, and it refuses a null grid.
