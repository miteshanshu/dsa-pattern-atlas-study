[Queue](../README.md) | [Repository root](../../README.md)

# 934. Shortest Bridge

## What the problem asks

A grid holds exactly two islands of land in a sea of water, and turning a water cell into land joins whatever it touches. The question is the fewest water cells that have to be turned so that the two islands become one.

The official contract is at https://leetcode.com/problems/shortest-bridge/ and its examples answer `1`, `2` and `1`.

## Three hints, in order

- Find one island first, because the water to cross is measured from all of it rather than from one cell of it.
- Flood that island with a queue to collect every cell of it, then use those cells as the sources of a second walk over the water.
- Stop the moment a neighbour is land that was not part of the first island, and answer the number of layers spread before that moment.

## The solution

```java
    public static int shortestBridge(int[][] grid) {
        if (grid == null) {
            throw new IllegalArgumentException("grid must not be null");
        }
        Grid cells = new Grid(grid);
        boolean[] seen = new boolean[cells.size()];
        int start = -1;
        for (int cell = 0; cell < cells.size(); cell++) {
            int value = cells.at(cell);
            if (value == 1) {
                if (start < 0) {
                    start = cell;
                }
            } else if (value != 0) {
                throw new IllegalArgumentException("a cell is water or land");
            }
        }
        if (start < 0) {
            throw new IllegalArgumentException("a grid has two islands");
        }
        int[] around = new int[4];
        IntQueue island = new IntQueue();
        seen[start] = true;
        island.offer(start);
        int shore = 1;
        while (!island.isEmpty()) {
            int cell = island.poll();
            int found = cells.neighbours(cell, around);
            for (int k = 0; k < found; k++) {
                int next = around[k];
                if (seen[next] || cells.at(next) != 1) {
                    continue;
                }
                seen[next] = true;
                island.offer(next);
                shore++;
            }
        }
        if (shore == cells.size()) {
            throw new IllegalArgumentException("a grid has two islands");
        }
        IntQueue frontier = new IntQueue();
        for (int cell = 0; cell < cells.size(); cell++) {
            if (seen[cell]) {
                frontier.offer(cell);
            }
        }
        int steps = 0;
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            for (int i = 0; i < width; i++) {
                int cell = frontier.poll();
                int found = cells.neighbours(cell, around);
                for (int k = 0; k < found; k++) {
                    int next = around[k];
                    if (seen[next]) {
                        continue;
                    }
                    if (cells.at(next) == 1) {
                        return steps;
                    }
                    seen[next] = true;
                    frontier.offer(next);
                }
            }
            steps++;
        }
        throw new IllegalArgumentException("a grid has two islands");
    }
```

The first queue floods the island and counts its cells, which is also how a grid with no second island is refused. The second queue starts from every cell of that island and spreads over the water, and the layer in which the other island is touched is the number of water cells crossed.

## What it costs

- One flood of the first island, which takes each of its cells once.
- One spread over the water, which takes each water cell once.
- One seen flag per cell, and two queues that never hold more than one layer each.

## What the tests check

- All three official examples.
- Two islands that touch the same water cell, and two islands on a diagonal, which both answer `1`.
- A single row holding two islands, where the answer is the number of water cells between them.
- A grid with no land, a grid that is all land, a ragged grid and a cell that is neither water nor land, which are refused.

![Diagram: flood one island, then count the water](../diagrams/ms-solution-934.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Flood one island"]
 A --> B["Queue its shore"]
 B --> C["Count the water crossed"]
```

</details>
