[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Nine Fresh, Two Rotten

## The script

The grid has three rows and five columns, with nine fresh cells, two rotten cells and four empty ones. Both rotten cells are queued before the first pass, the queue is written down at the top of every pass, and the relaxation oracle runs beside it.

```
2 1 1 1 0
1 1 0 1 0
1 1 1 2 0
```

## Pass by pass

- The queue holds the two rotten cells, so the width is two. This pass is the start of minute zero and reaches the four fresh cells beside them.
- The queue holds those four, so the width is four. Taking them reaches five more fresh cells, and this is the first minute.
- The queue holds those five, so the width is five. Taking them reaches nothing fresh, and this is the second minute.
- The queue is empty at the top of the next pass and no fresh cell is left, so the answer is two minutes.

## What the counters say

- Two sources, which is the number of rotten cells.
- Eleven enqueues and eleven dequeues: two sources and nine fresh cells, each queued once and taken once.
- Three layers, one per pass, with widths of two, four and five.
- A widest layer of five, which is the middle ring.
- Nine fresh cells counted at the start, which the walk counts down to zero.
- The oracle agrees with the two minutes, and it reaches them by sweeping the grid until nothing changes.

## The grid with a cell walled off

```
2 1 0
0 0 1
```

- One source is queued, and the pass of width one turns the fresh cell beside it, so the queue holds that cell and then empties.
- The fresh cell in the bottom right corner has empty cells on every side that matters, so it is never queued and never turns.
- The counters read one source, two enqueues, two dequeues, two layers and two fresh cells counted, and the answer is `-1` rather than a minute.

## The grids with nothing to do

- A grid of four rotten cells answers `0` from four sources, four enqueues, one layer and a widest layer of four, because the first pass reaches nothing and there was nothing to reach.
- A grid of four fresh cells answers `-1` from no sources, no enqueues and no layers, because the queue starts empty.

## The two problems, traced

The first problem asks for the farthest water cell from any land, in steps.

- On the grid with four corner islands the four corners are queued, and the centre is reached in two steps, which is the answer.
- On the grid with one land cell in the corner the far corner is four steps away, which is the answer.

The second problem asks how many water cells to turn into land so that two islands join.

- On a two by two grid with the islands on a diagonal, one pass over the water reaches the other island, so one cell is turned.
- On a five by five ring with an island in the middle, the ring's shore is one cell away from the middle island all round, so one cell is turned there too.

![Diagram: nine fresh cells and two minutes](../diagrams/ms-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Nine fresh, two rotten"]
 A --> B["Two minutes to spread"]
 B --> C["Eleven in, eleven out"]
```

</details>
