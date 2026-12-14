import java.util.ArrayList;
import java.util.List;

/**
 * Depth first search over a grid with a visited matrix and an undo, standalone: mark a cell when the
 * walk enters it, clear the mark when the walk leaves, and record a path when it reaches the goal.
 */
public final class VisitedMatrixTemplate {
    private static final char[] MOVES = {'D', 'R', 'U', 'L'};
    private static final int[][] STEPS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public static List<String> allPaths(int[][] maze) {
        List<String> out = new ArrayList<>();
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        visited[0][0] = true;
        walk(maze, 0, 0, new StringBuilder(), visited, out);
        return out;
    }

    private static void walk(int[][] maze, int row, int column, StringBuilder path, boolean[][] visited,
            List<String> out) {
        if (row == maze.length - 1 && column == maze[0].length - 1) {
            out.add(path.toString());
            return;
        }
        for (int index = 0; index < MOVES.length; index++) {
            int nextRow = row + STEPS[index][0];
            int nextColumn = column + STEPS[index][1];
            if (nextRow < 0 || nextRow >= maze.length || nextColumn < 0 || nextColumn >= maze[0].length) continue;
            if (maze[nextRow][nextColumn] != 0 || visited[nextRow][nextColumn]) continue;
            visited[nextRow][nextColumn] = true;
            path.append(MOVES[index]);
            walk(maze, nextRow, nextColumn, path, visited, out);
            path.setLength(path.length() - 1);
            visited[nextRow][nextColumn] = false;
        }
    }

    public static void main(String[] args) {
        int[][] maze = {{0, 0, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 0}};
        System.out.println("paths -> " + allPaths(maze).size());
    }
}
