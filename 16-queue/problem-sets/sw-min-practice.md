[Queue](../README.md) | [Repository root](../../README.md)

# Practice: One Window at a Time

## What the two problems ask

- 1984, Minimum Difference Between Highest and Lowest of K Scores, gives scores and asks for the smallest gap between the highest and the lowest of any `k` of them.
- 2379, Minimum Recolors to Get K Consecutive Black Blocks, gives a row of black and white blocks and asks for the fewest white blocks to recolor so that `k` black blocks sit together.

Both are fixed-window problems whose answer is a smallest value over every window.

## Why they belong to this row

- In 1984 the chosen scores are a window once the array is sorted, and the gap is the difference of the window's two ends.
- In 2379 each window of `k` blocks asks how many white blocks it holds, and the answer is the smallest of those counts.
- Both read one window at a time and carry a running fact forward instead of rebuilding it.

## How to approach 1984

- Sort the scores, because any chosen set can be replaced by `k` neighbouring scores with no larger gap.
- Slide a window of `k` across the sorted array.
- The gap of a window is its last value minus its first, so the answer is the smallest such gap.
- A `k` of one makes the gap zero, which is worth returning early.

## How to approach 2379

- Count the white blocks in the first window of `k`.
- Slide the window one block at a time, removing the block that leaves and adding the block that enters.
- The smallest white count over all windows is the answer, because recoloring exactly those blocks makes the window black.
- A window that is already black answers zero.

## What the tests check

- Both official examples of both problems.
- A `k` equal to the whole array, and an array with repeated scores, for 1984.
- A row of one block, a row that is already black and a row where every block is white, for 2379.

## What to say about the cost

- 1984 sorts once, so its cost is the sort plus one pass.
- 2379 is one pass with a running count, so linear in the row's length.
- Neither rebuilds a window from scratch, which is the habit both rows are teaching.


![Diagram: one window at a time](../diagrams/sw-min-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1984 sorts then slides"]
 A --> B["2379 counts white blocks"]
 B --> C["Both read one window at a time"]
```

</details>
