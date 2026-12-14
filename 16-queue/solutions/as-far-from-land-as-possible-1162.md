[Queue](../README.md) | [Repository root](../../README.md)

# 1162. As Far from Land as Possible

## What the problem asks

A grid holds water and land, and every water cell has a distance to the nearest land measured in steps up, down, left and right. The question is the largest such distance, or `-1` when the grid is all land or all water and there is no pair to measure.

The official contract is at https://leetcode.com/problems/as-far-from-land-as-possible/ and its examples answer `2` and `4`.

## Three hints, in order

- Every land cell is a source, so the answer is the last layer a walk from all of them reaches.
- Queue every land cell before the first pass, mark it as seen, and count the passes.
- Answer the number of layers, which is one less than the number of passes, and answer `-1` first when there is no land or no water.

## The solution

```java
    public static int maxDistance(int[][] grid) {
        if (grid == null) {
            throw new IllegalArgumentException("grid must not be null");
        }
        Grid cells = new Grid(grid);
        boolean[] seen = new boolean[cells.size()];
        IntQueue frontier = new IntQueue();
        int land = 0;
        for (int cell = 0; cell < cells.size(); cell++) {
            int value = cells.at(cell);
            if (value == 1) {
                seen[cell] = true;
                frontier.offer(cell);
                land++;
            } else if (value != 0) {
                throw new IllegalArgumentException("a cell is water or land");
            }
        }
        if (land == 0 || land == cells.size()) {
            return -1;
        }
        int[] around = new int[4];
        int distance = -1;
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            distance++;
            for (int i = 0; i < width; i++) {
                int cell = frontier.poll();
                int found = cells.neighbours(cell, around);
                for (int k = 0; k < found; k++) {
                    int next = around[k];
                    if (seen[next]) {
                        continue;
                    }
                    seen[next] = true;
                    frontier.offer(next);
                }
            }
        }
        return distance;
    }
```

The walk queues every land cell, then spreads one layer at a time over the water, so a water cell's layer is its distance to the nearest land. The distance counter starts at `-1` and is raised before each pass, which is why the last pass over the water is the answer.

## What it costs

- One pass over the grid to queue the land.
- One take per cell, and each take looks at four neighbours, so the walk is linear in the grid.
- One seen flag per cell and a queue no wider than one layer.

## What the tests check

- Both official examples.
- A grid that is all land and a grid that is all water, which both answer `-1`.
- A single water cell and a single row with one land cell, where the answer is the whole row's length minus one.
- Forty random grids compared with a distance found by relaxing every water cell against its neighbours.
- A null grid, a ragged grid and a cell that is neither water nor land, which are refused.

![Diagram: queue every land cell, spread to the water](../diagrams/ms-solution-1162.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Queue every land cell"]
 A --> B["Spread out to the water"]
 B --> C["Answer the last layer"]
```

</details>
