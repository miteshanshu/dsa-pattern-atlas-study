# Practice set for Rat in a Maze

[Backtracking](../README.md) | [Repository root](../../README.md)

## The three problems

- LeetCode 733, Flood Fill, easy. One pixel is given with a new colour and the whole connected region of equal pixels is repainted. The repaint is itself the mark, because a painted pixel no longer matches the colour the walk is looking for.
- LeetCode 841, Keys and Rooms, medium. Room zero is open and the other rooms open when a key is found. It is the reachability question that the maze's visited matrix answers, without the undo, because there is only one path to each room.
- LeetCode 2328, Number of Increasing Paths in a Grid, hard. A path may start at any cell and must strictly increase, so the search is the maze walk with a value rule in place of a wall rule, and the answer is a count.

All three are free problems and none of them appears in either repository before this row.

## Why these three

The row's technique is a walk with a mark and an undo. The first problem uses the mark and not the undo, because a pixel is painted once and never unpainted. The second uses the mark as a queue of open rooms. The third uses the count form of the walk with memoisation on top, which is the natural next step after the row and is why it is marked hard.

![Diagram: Practice route](../diagrams/rat-in-a-maze-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["733 repaint the region"] --> B["841 open the rooms"]
 B --> C["2328 count the climbs"]
 C --> D["Each one adds a rule"]
```

</details>

## What each solution keeps

The flood fill solution remembers the start colour, repaints the start pixel and then repaints every neighbour whose colour still equals it, so the repaint is the mark and no visited matrix is needed. The room solution keeps a stack of rooms to open and a seen array, and answers whether the seen count reaches the number of rooms. The increasing solution keeps a table of answers per cell and fills it with a walk that only moves to a larger neighbour, so each cell is solved once.

## Honest limits

The flood fill problem is the weakest fit of the three: it is a grid walk with a mark, and it has no paths at all, so a reader who wants the undo will not find it there. The lesson class keeps an explicit visited matrix beside the repaint, and the two marks agree on every case the tests try. The room problem is a plain reachability walk and its solution does not backtrack either. The increasing problem is the one that carries the row's idea, and its memoised form is the version to compare with the lesson's count form, which does not memoise.

The follow-up the lesson does not solve is the shortest path with a queue, which belongs to the breadth first page of the chapter.
