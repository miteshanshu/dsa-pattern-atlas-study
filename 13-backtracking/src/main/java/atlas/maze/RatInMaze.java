package atlas.maze;

import java.util.ArrayList;
import java.util.List;

/**
 * Rat in a Maze: walk from the top left cell of a grid to the bottom right cell, through open cells
 * only, without stepping on a cell twice in the same path. The visited matrix marks the cells of the
 * current path, and the undo clears them again, so a cell may be used by one path and then by the next.
 */
public final class RatInMaze {
    /** The four moves, in the order the search tries them. */
    private static final char[] MOVES = {'D', 'R', 'U', 'L'};
    private static final int[][] STEPS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    /**
     * The answer of one search: the paths it found, the number of calls it made, the most cells it
     * had on the path at once, and the number of moves it tried.
     */
    public record Result(List<String> paths, int calls, int depth, long work) { }

    private RatInMaze() { }

    /** Every path from the top left cell to the bottom right cell, in the order the search finds them. */
    public static Result allPaths(int[][] maze) {
        check(maze);
        List<String> out = new ArrayList<>();
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        long[] counter = new long[3];
        visited[0][0] = true;
        walk(maze, 0, 0, new StringBuilder(), visited, out, counter);
        return new Result(out, (int) counter[0], (int) counter[1], counter[2]);
    }

    private static void walk(int[][] maze, int row, int column, StringBuilder path, boolean[][] visited,
            List<String> out, long[] counter) {
        counter[0]++;
        counter[1] = Math.max(counter[1], path.length() + 1);
        if (row == maze.length - 1 && column == maze[0].length - 1) {
            out.add(path.toString());
            return;
        }
        for (int index = 0; index < MOVES.length; index++) {
            int nextRow = row + STEPS[index][0];
            int nextColumn = column + STEPS[index][1];
            if (!open(maze, nextRow, nextColumn) || visited[nextRow][nextColumn]) {
                continue;
            }
            counter[2]++;
            visited[nextRow][nextColumn] = true;
            path.append(MOVES[index]);
            walk(maze, nextRow, nextColumn, path, visited, out, counter);
            path.setLength(path.length() - 1);
            visited[nextRow][nextColumn] = false;
        }
    }

    /** The shortest path, or null when no path exists. Ties go to the one the search reaches first. */
    public static String shortest(int[][] maze) {
        check(maze);
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        long[] counter = new long[3];
        String[] best = new String[1];
        visited[0][0] = true;
        walkForBest(maze, 0, 0, new StringBuilder(), visited, best, counter);
        return best[0];
    }

    private static void walkForBest(int[][] maze, int row, int column, StringBuilder path, boolean[][] visited,
            String[] best, long[] counter) {
        counter[0]++;
        if (row == maze.length - 1 && column == maze[0].length - 1) {
            if (best[0] == null || path.length() < best[0].length()) {
                best[0] = path.toString();
            }
            return;
        }
        for (int index = 0; index < MOVES.length; index++) {
            int nextRow = row + STEPS[index][0];
            int nextColumn = column + STEPS[index][1];
            if (!open(maze, nextRow, nextColumn) || visited[nextRow][nextColumn]) {
                continue;
            }
            counter[1]++;
            visited[nextRow][nextColumn] = true;
            path.append(MOVES[index]);
            walkForBest(maze, nextRow, nextColumn, path, visited, best, counter);
            path.setLength(path.length() - 1);
            visited[nextRow][nextColumn] = false;
        }
    }

    /** How many paths the maze has, counted without keeping them. */
    public static int countPaths(int[][] maze) {
        check(maze);
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        visited[0][0] = true;
        return countFrom(maze, 0, 0, visited);
    }

    private static int countFrom(int[][] maze, int row, int column, boolean[][] visited) {
        if (row == maze.length - 1 && column == maze[0].length - 1) {
            return 1;
        }
        int total = 0;
        for (int index = 0; index < MOVES.length; index++) {
            int nextRow = row + STEPS[index][0];
            int nextColumn = column + STEPS[index][1];
            if (!open(maze, nextRow, nextColumn) || visited[nextRow][nextColumn]) {
                continue;
            }
            visited[nextRow][nextColumn] = true;
            total += countFrom(maze, nextRow, nextColumn, visited);
            visited[nextRow][nextColumn] = false;
        }
        return total;
    }

    /** True when the move string walks the maze from the top left to the bottom right without repeats. */
    public static boolean isValidPath(int[][] maze, String path) {
        check(maze);
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        int row = 0;
        int column = 0;
        visited[0][0] = true;
        for (char move : path.toCharArray()) {
            int index = -1;
            for (int at = 0; at < MOVES.length; at++) {
                if (MOVES[at] == move) {
                    index = at;
                }
            }
            if (index < 0) {
                return false;
            }
            row += STEPS[index][0];
            column += STEPS[index][1];
            if (!open(maze, row, column) || visited[row][column]) {
                return false;
            }
            visited[row][column] = true;
        }
        return row == maze.length - 1 && column == maze[0].length - 1;
    }

    /** The maze drawn one line per row, with a dot for an open cell and a hash for a wall. */
    public static List<String> draw(int[][] maze) {
        List<String> lines = new ArrayList<>();
        for (int[] row : maze) {
            StringBuilder line = new StringBuilder();
            for (int cell : row) {
                line.append(cell == 0 ? '.' : '#');
            }
            lines.add(line.toString());
        }
        return lines;
    }

    private static boolean open(int[][] maze, int row, int column) {
        return row >= 0 && row < maze.length && column >= 0 && column < maze[0].length && maze[row][column] == 0;
    }

    private static void check(int[][] maze) {
        if (maze == null || maze.length == 0 || maze[0] == null || maze[0].length == 0) {
            throw new IllegalArgumentException("a maze is a non empty grid of rows");
        }
        int width = maze[0].length;
        for (int[] row : maze) {
            if (row == null || row.length != width) {
                throw new IllegalArgumentException("every row of the maze has the same length");
            }
            for (int cell : row) {
                if (cell != 0 && cell != 1) {
                    throw new IllegalArgumentException("a cell is zero for open or one for a wall");
                }
            }
        }
        if (maze[0][0] != 0) {
            throw new IllegalArgumentException("the start cell must be open");
        }
    }
}
