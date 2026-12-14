[Queue](../README.md) | [Repository root](../../README.md)

# Rotting Oranges

## The row and what it asks

The row before this one started its walk from a single root and read the tree one row at a time. This row starts from every rotten orange at once. A grid of cells holds empty cells, fresh oranges and rotten ones, and each minute every rotten orange turns the fresh oranges next to it. The question is how many minutes pass before no fresh orange is left, or whether some fresh orange never turns at all.

Nothing about the queue changes. What changes is where the walk begins: every rotten cell is queued before the first minute starts, so the queue holds a whole layer of starting points rather than one. Each pass of the queue is then exactly one minute, and every fresh cell is reached at the first minute it could possibly turn.

## The guide this row creates

The technique had no guide, so this row creates [Multi-Source BFS](../../patterns/multi-source-bfs.md): the page, its diagram and a template implementation taken from the row's own walk.

## The three rules

- Queue every rotten cell before the walk starts, and count the fresh cells as you scan.
- Take the queue's width, spread one layer out from everything in it, and count that pass as one minute.
- Stop when the queue is empty: if any fresh cell is left, it was cut off, so the answer is `-1` rather than a number of minutes.

The first minute a fresh cell is reached is the earliest minute it can turn, because every cell one minute away was queued during the pass that just ended.

## The lesson

The grid has three rows and five columns:

```
2 1 1 1 0
1 1 0 1 0
1 1 1 2 0
```

There are nine fresh cells, two rotten ones and four empty ones.

- Both rotten cells are queued before anything happens, so the first pass has a width of two.
- The first minute reaches the four fresh cells beside them: the two next to the rotten cell at the top left, and the two beside the rotten cell in the third row.
- The second minute reaches the five fresh cells those four can see: the rest of the top row, the second cell of the middle row, and the bottom left corner.
- The queue is then empty and no fresh cell is left, so the answer is two minutes.

The counters read two sources, eleven enqueues, eleven dequeues, three layers, a widest layer of five and nine fresh cells counted, and the relaxation oracle agrees on the answer.

## Three more grids, and what they show

- A grid with a fresh cell walled off by empty cells answers `-1` even though its other fresh cell turns in the first minute, because one orange left fresh is enough to fail the grid.
- A grid with no fresh cells answers `0`, from four sources and one layer, because there is nothing to wait for.
- A grid with no rotten cells answers `-1` from no sources at all, because the walk never starts.

The first shows that the answer is about every fresh cell rather than about the last one reached, and the third shows that an empty queue at the start is answered rather than refused.

## What the answer has to keep true

- Every fresh cell that can be reached is reached in the fewest minutes, which the relaxation oracle confirms on a hundred and fifty random grids.
- The enqueues and the dequeues are the same number, because every cell enters the queue once and leaves it once.
- A cell is queued only once, even when two rotten cells are beside it, because it is marked as it is queued.
- A fresh cell that cannot be reached leaves the answer at `-1` rather than at the minutes the rest took.

## Where this goes next

The next row keeps the same walk and changes what it reports: instead of a minute it hands back the fewest steps from one cell to another, which is the same queue read as a distance.

![Diagram: a grid, two rotten cells and their minutes](../diagrams/15-rotting-oranges.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A grid with two rotten"]
 A --> B["Both start the queue"]
 B --> C["Minutes count layers"]
```

</details>
