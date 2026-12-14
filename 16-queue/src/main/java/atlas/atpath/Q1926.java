package atlas.atpath;

/** 1926. Nearest Exit from Entrance in Maze. */
public final class Q1926 {

    private Q1926() {
    }

    /** The fewest steps from the entrance to an empty border cell that is not the entrance, or -1. */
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
}
