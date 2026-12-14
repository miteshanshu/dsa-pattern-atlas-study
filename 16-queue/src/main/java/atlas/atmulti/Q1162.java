package atlas.atmulti;

/** 1162. As Far from Land as Possible. */
public final class Q1162 {

    private Q1162() {
    }

    /** The largest distance from a water cell to the nearest land, or -1 when the grid is all land or all water. */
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
}
