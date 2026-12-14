package atlas.atmulti;

/** Every rotten cell starts in the queue at once, and each layer of the walk is one minute. */
public final class Rotting {

    public static final int EMPTY = 0;
    public static final int FRESH = 1;
    public static final int ROTTEN = 2;

    private Rotting() {
    }

    /** The minutes until no fresh cell is left, or -1 when a fresh cell cannot be reached. */
    public static int minutes(Grid grid, RottingStats stats) {
        if (grid == null) {
            throw new IllegalArgumentException("grid must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        boolean[] seen = new boolean[grid.size()];
        IntQueue frontier = new IntQueue();
        int fresh = 0;
        for (int cell = 0; cell < grid.size(); cell++) {
            int value = grid.at(cell);
            if (value == FRESH) {
                fresh++;
            } else if (value == ROTTEN) {
                seen[cell] = true;
                frontier.offer(cell);
                stats.recordSource();
                stats.recordEnqueue();
            } else if (value != EMPTY) {
                throw new IllegalArgumentException("a cell is empty, fresh or rotten");
            }
        }
        stats.recordFresh(fresh);
        int[] around = new int[4];
        int minutes = 0;
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            for (int i = 0; i < width; i++) {
                int cell = frontier.poll();
                stats.recordDequeue();
                int found = grid.neighbours(cell, around);
                for (int k = 0; k < found; k++) {
                    int next = around[k];
                    if (seen[next] || grid.at(next) != FRESH) {
                        continue;
                    }
                    seen[next] = true;
                    fresh--;
                    frontier.offer(next);
                    stats.recordEnqueue();
                }
            }
            stats.recordLayer(width);
            if (!frontier.isEmpty()) {
                minutes++;
            }
        }
        return fresh == 0 ? minutes : -1;
    }
}
