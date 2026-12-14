package atlas.atmulti;

/** 934. Shortest Bridge. */
public final class Q934 {

    private Q934() {
    }

    /** The fewest water cells to turn into land so the two islands join, found by flooding one and spreading over the water. */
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
}
