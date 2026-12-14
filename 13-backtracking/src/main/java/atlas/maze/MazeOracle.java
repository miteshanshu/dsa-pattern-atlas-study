package atlas.maze;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * A reference walker that keeps no visited matrix at all: it carries the set of cells already used as
 * a bit mask, so a state is a cell and a mask. It is the slow opinion the tests compare against.
 */
public final class MazeOracle {
    private static final char[] MOVES = {'D', 'R', 'U', 'L'};
    private static final int[][] STEPS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    private MazeOracle() { }

    /** Every path from the top left cell to the bottom right cell, as sorted text. */
    public static List<String> paths(int[][] maze) {
        int rows = maze.length;
        int columns = maze[0].length;
        List<String> out = new ArrayList<>();
        Deque<Object[]> stack = new ArrayDeque<>();
        stack.push(new Object[] {0, 0, 1, ""});
        while (!stack.isEmpty()) {
            Object[] state = stack.pop();
            int row = (Integer) state[0];
            int column = (Integer) state[1];
            int mask = (Integer) state[2];
            String path = (String) state[3];
            if (row == rows - 1 && column == columns - 1) {
                out.add(path);
                continue;
            }
            for (int index = 0; index < MOVES.length; index++) {
                int nextRow = row + STEPS[index][0];
                int nextColumn = column + STEPS[index][1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                    continue;
                }
                if (maze[nextRow][nextColumn] != 0) {
                    continue;
                }
                int bit = 1 << (nextRow * columns + nextColumn);
                if ((mask & bit) != 0) {
                    continue;
                }
                stack.push(new Object[] {nextRow, nextColumn, mask | bit, path + MOVES[index]});
            }
        }
        return out;
    }

    /** The paths as sorted text, so two searches can be compared whatever order they used. */
    public static List<String> sortedText(List<String> paths) {
        List<String> copy = new ArrayList<>(paths);
        copy.sort(null);
        return copy;
    }
}
