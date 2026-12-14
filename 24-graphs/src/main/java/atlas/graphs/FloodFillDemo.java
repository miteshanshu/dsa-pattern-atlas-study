package atlas.graphs;

import java.util.ArrayList;
import java.util.List;

/** Prints the row's lesson and both practice problems. */
public final class FloodFillDemo {
    private FloodFillDemo() {
    }

    private static char[][] lesson() {
        return new char[][] {
            {'X', 'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X', 'X'},
            {'X', 'X', 'O', 'X', 'X'},
            {'X', 'X', 'X', 'O', 'O'},
            {'X', 'X', 'X', 'X', 'X'}};
    }

    private static List<String> rows(char[][] grid) {
        List<String> out = new ArrayList<>();
        for (char[] row : grid) {
            out.add(new String(row));
        }
        return out;
    }

    public static void main(String[] args) {
        char[][] grid = lesson();
        System.out.println("rows: " + grid.length);
        System.out.println("columns: " + grid[0].length);
        System.out.println("filled: " + FloodFill.fill(grid, 1, 1, 'X'));
        System.out.println("after fill: " + rows(grid));
        char[][] reachable = lesson();
        System.out.println("border reachable: " + FloodFill.markReachableFromBorder(reachable, 'O', '#'));
        System.out.println("after border walk: " + rows(reachable));
        char[][] board = new char[][] {
            {'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X'},
            {'X', 'X', 'O', 'X'},
            {'X', 'O', 'X', 'X'}};
        Q130.solve(board);
        System.out.println("q130 first: " + rows(board));
        System.out.println("q1020 first: " + Q1020.numEnclaves(new int[][] {
            {0, 0, 0, 0},
            {1, 0, 1, 0},
            {0, 1, 1, 0},
            {0, 0, 0, 0}}));
        System.out.println("q1020 second: " + Q1020.numEnclaves(new int[][] {
            {0, 1, 1, 0},
            {0, 0, 1, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 0}}));
    }
}
