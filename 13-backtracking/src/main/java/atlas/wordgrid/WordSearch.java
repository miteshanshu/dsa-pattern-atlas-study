package atlas.wordgrid;

import java.util.ArrayList;
import java.util.List;

/**
 * Word Search: walk a grid of letters and decide whether one word can be spelled along a path that
 * moves up, down, left and right without stepping on a cell twice. The walk marks a cell when it
 * enters and clears the mark when it leaves, so the mark always holds the cells of the word being
 * built and a cell can serve one attempt and then the next.
 */
public final class WordSearch {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private WordSearch() { }

    /** The counters and the answer of one walk over the whole board. */
    public static final class Result {
        private final boolean found;
        private final int paths;
        private final int calls;
        private final int depth;
        private final int work;

        Result(boolean found, int paths, int calls, int depth, int work) {
            this.found = found;
            this.paths = paths;
            this.calls = calls;
            this.depth = depth;
            this.work = work;
        }

        public boolean found() { return found; }

        public int paths() { return paths; }

        public int calls() { return calls; }

        public int depth() { return depth; }

        public int work() { return work; }
    }

    private static final class Counters {
        private int paths;
        private int calls;
        private int depth;
        private int work;
    }

    public static boolean exists(char[][] board, String word) {
        return walk(board, word).found();
    }

    public static int countMatches(char[][] board, String word) {
        return walk(board, word).paths();
    }

    public static Result walk(char[][] board, String word) {
        check(board, word);
        Counters counters = new Counters();
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (board[row][column] != word.charAt(0)) {
                    continue;
                }
                visited[row][column] = true;
                counters.calls++;
                counters.depth = Math.max(counters.depth, 1);
                if (word.length() == 1) {
                    counters.paths++;
                } else {
                    step(board, word, row, column, 1, visited, counters);
                }
                visited[row][column] = false;
            }
        }
        return new Result(counters.paths > 0, counters.paths, counters.calls, counters.depth, counters.work);
    }

    private static void step(char[][] board, String word, int row, int column, int index, boolean[][] visited,
            Counters counters) {
        for (int[] move : STEPS) {
            int nextRow = row + move[0];
            int nextColumn = column + move[1];
            if (nextRow < 0 || nextRow >= board.length || nextColumn < 0 || nextColumn >= board[0].length) {
                continue;
            }
            if (visited[nextRow][nextColumn] || board[nextRow][nextColumn] != word.charAt(index)) {
                continue;
            }
            counters.work++;
            visited[nextRow][nextColumn] = true;
            counters.calls++;
            counters.depth = Math.max(counters.depth, index + 1);
            if (index + 1 == word.length()) {
                counters.paths++;
            } else {
                step(board, word, nextRow, nextColumn, index + 1, visited, counters);
            }
            visited[nextRow][nextColumn] = false;
        }
    }

    public static List<String> draw(char[][] board) {
        List<String> out = new ArrayList<>();
        for (char[] row : board) {
            out.add(new String(row));
        }
        return out;
    }

    private static void check(char[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            throw new IllegalArgumentException("board must not be empty");
        }
        for (char[] row : board) {
            if (row == null || row.length != board[0].length) {
                throw new IllegalArgumentException("every row must be the same length");
            }
        }
        if (word == null || word.isEmpty()) {
            throw new IllegalArgumentException("word must not be empty");
        }
    }
}
