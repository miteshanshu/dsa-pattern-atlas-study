[Queue](../README.md) | [Repository root](../../README.md)

# 1926. Nearest Exit from Entrance in Maze

## What the problem asks

A maze holds empty cells and walls, and one of its empty cells is the entrance. Every step moves to a neighbouring cell up, down, left or right, and a cell on the border of the maze is an exit unless it is the entrance. The question is the fewest steps from the entrance to an exit, or `-1` when no exit can be reached.

The official contract is at https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/ and its examples answer `1`, `2` and `-1`.

## Three hints, in order

- The fewest steps to a border cell is a distance in an unweighted grid, so a queue walked one ring at a time finds it.
- Keep the step counter at zero and raise it once per pass, and test a cell for the border as it is taken rather than as it is queued.
- Skip the border test on the entrance, which is at zero steps and is not an exit, and answer `-1` when the queue empties.

## The solution

```java
    public static int nearestExit(char[][] maze, int[] entrance) {
        if (maze == null || maze.length == 0) {
            throw new IllegalArgumentException("a maze has at least one row");
        }
        int rows = maze.length;
        int cols = maze[0] == null ? 0 : maze[0].length;
        if (cols == 0) {
            throw new IllegalArgumentException("a row has at least one cell");
        }
        for (char[] row : maze) {
            if (row == null || row.length != cols) {
                throw new IllegalArgumentException("every row has the same length");
            }
        }
        if (entrance == null || entrance.length != 2) {
            throw new IllegalArgumentException("an entrance is a row and a column");
        }
        int startRow = entrance[0];
        int startCol = entrance[1];
        if (startRow < 0 || startRow >= rows || startCol < 0 || startCol >= cols) {
            throw new IllegalArgumentException("entrance out of range");
        }
        if (maze[startRow][startCol] != '.') {
            throw new IllegalArgumentException("the entrance is an empty cell");
        }
        boolean[][] seen = new boolean[rows][cols];
        PathQueue frontier = new PathQueue();
        int start = startRow * cols + startCol;
        seen[startRow][startCol] = true;
        frontier.offer(start);
        int steps = 0;
        int[] around = new int[4];
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            for (int i = 0; i < width; i++) {
                int cell = frontier.poll();
                int row = cell / cols;
                int col = cell % cols;
                if (steps > 0 && (row == 0 || row == rows - 1 || col == 0 || col == cols - 1)) {
                    return steps;
                }
                int found = 0;
                if (row > 0) {
                    around[found++] = cell - cols;
                }
                if (row + 1 < rows) {
                    around[found++] = cell + cols;
                }
                if (col > 0) {
                    around[found++] = cell - 1;
                }
                if (col + 1 < cols) {
                    around[found++] = cell + 1;
                }
                for (int k = 0; k < found; k++) {
                    int next = around[k];
                    int nextRow = next / cols;
                    int nextCol = next % cols;
                    if (seen[nextRow][nextCol] || maze[nextRow][nextCol] != '.') {
                        continue;
                    }
                    seen[nextRow][nextCol] = true;
                    frontier.offer(next);
                }
            }
            steps++;
        }
        return -1;
    }
```

The walk queues the entrance and spreads one ring per step, so the first border cell it takes is the nearest exit. Testing the border as a cell is taken is what makes the answer the step count of that ring, and `steps > 0` is what keeps the entrance itself from being taken for an exit.

## What it costs

- One visit per empty cell, and four neighbour checks per visit.
- One seen flag per cell and a queue no wider than one ring of the maze.
- Nothing is sorted and no distance is kept per cell beyond the ring the walk is in.

## What the tests check

- All three official examples.
- An entrance beside a border cell and an entrance with a border cell above it, which both answer 1.
- A one-cell maze, where the entrance is the only cell and the answer is -1.
- A maze cut in two by a wall, where the exit is on the far side and the answer is -1.
- A null maze, an empty maze, a ragged maze, an entrance out of range, an entrance of the wrong length and an entrance that is a wall, all refused.

![Diagram: the entrance, the empty cells, the border](../diagrams/sp-solution-1926.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the entrance"]
 A --> B["Walk the empty cells"]
 B --> C["Stop on the border"]
```

</details>
