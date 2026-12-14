[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Two Grids, Many Starts

## What the two problems ask

- 1162, As Far from Land as Possible, gives a grid of water and land and asks for a water cell whose distance to the nearest land is as large as possible, returning that distance, or `-1` when the grid is all land or all water.
- 934, Shortest Bridge, gives a grid with exactly two islands and asks how few water cells must be turned into land so that the two islands join into one.

Both are answered by starting a walk from many cells at once and reading the layers it produces.

## Why they belong to this row

- In 1162 every land cell is a source, so the queue starts holding all of them, and the last layer reached is the answer.
- In 934 one island is flooded first to find its whole shore, and then that shore is the set of sources, so the same many-source walk counts the water between the islands.
- Neither problem walks from a single start, which is what makes them practice for this row rather than for the tree and graph rows before it.

## How to approach 1162

- Count the land cells and queue every one of them, marking them as seen.
- If there is no land or no water, answer `-1` at once, because there is no distance to report.
- Spread one layer at a time over the water, marking each water cell as it is queued, and count the layers.
- Answer the number of layers reached, which is the farthest water cell's distance to the nearest land.

## How to approach 934

- Find the first land cell and flood its whole island with one queue, marking every cell of it.
- Queue every cell of that island again as the starting shore.
- Spread over the water one layer at a time, and stop the moment a neighbour is land that was not marked, because that land belongs to the other island.
- Answer the number of layers spread before that moment, which is the number of water cells crossed.

## What the tests check

- Both official examples of 1162, which answer `2` and `4`.
- A grid that is all land and a grid that is all water, which both answer `-1`, and a single cell.
- All three official examples of 934, which answer `1`, `2` and `1`.
- Two islands that touch the same water cell, and two islands on a diagonal, which answer `1`.
- Grids with no land, one island, a ragged row or a cell that is neither water nor land, which are refused.

## What to say about the cost

- Both walk each cell at most once, so both are linear in the grid.
- 1162 queues the land once and each water cell once, and holds no distance table at all.
- 934 reads the grid twice: once to flood the first island and once to spread over the water.
- Neither sorts anything, and neither keeps more than one layer of cells at a time.

![Diagram: one many-source walk, two questions](../diagrams/ms-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1162 asks the farthest water"]
 A --> B["934 bridges two islands"]
 B --> C["Both start from many cells"]
```

</details>
