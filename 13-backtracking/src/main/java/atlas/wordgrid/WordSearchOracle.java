package atlas.wordgrid;

import java.util.ArrayList;
import java.util.List;

/**
 * The reference for the word walk: every simple path of the board is built once with the used cells
 * held as one bit mask, and the paths that spell the word are counted. The mask keeps the reference
 * apart from the matrix the lesson uses.
 */
public final class WordSearchOracle {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private WordSearchOracle() { }

    public static int countMatches(char[][] board, String word) {
        if (board.length * board[0].length > 24) {
            throw new IllegalArgumentException("the mask reference is kept to twenty four cells");
        }
        int total = 0;
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                int bit = 1 << (row * board[0].length + column);
                if (board[row][column] != word.charAt(0)) {
                    continue;
                }
                total += extend(board, word, row, column, 1, bit);
            }
        }
        return total;
    }

    public static boolean exists(char[][] board, String word) {
        return countMatches(board, word) > 0;
    }

    private static int extend(char[][] board, String word, int row, int column, int index, int mask) {
        if (index == word.length()) {
            return 1;
        }
        int total = 0;
        for (int[] move : STEPS) {
            int nextRow = row + move[0];
            int nextColumn = column + move[1];
            if (nextRow < 0 || nextRow >= board.length || nextColumn < 0 || nextColumn >= board[0].length) {
                continue;
            }
            int bit = 1 << (nextRow * board[0].length + nextColumn);
            if ((mask & bit) != 0 || board[nextRow][nextColumn] != word.charAt(index)) {
                continue;
            }
            total += extend(board, word, nextRow, nextColumn, index + 1, mask | bit);
        }
        return total;
    }

    /** Every start cell and move string that spells the word, in the order the walk tries them. */
    public static List<String> paths(char[][] board, String word) {
        List<String> out = new ArrayList<>();
        boolean[][] visited = new boolean[board.length][board[0].length];
        char[] moves = {'D', 'R', 'U', 'L'};
        int[][] steps = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (board[row][column] != word.charAt(0)) {
                    continue;
                }
                visited[row][column] = true;
                collect(board, word, row, column, 1, visited, moves, steps, row + "" + column + ":", out);
                visited[row][column] = false;
            }
        }
        return out;
    }

    private static void collect(char[][] board, String word, int row, int column, int index, boolean[][] visited,
            char[] moves, int[][] steps, String path, List<String> out) {
        if (index == word.length()) {
            out.add(path);
            return;
        }
        for (int i = 0; i < moves.length; i++) {
            int nextRow = row + steps[i][0];
            int nextColumn = column + steps[i][1];
            if (nextRow < 0 || nextRow >= board.length || nextColumn < 0 || nextColumn >= board[0].length) {
                continue;
            }
            if (visited[nextRow][nextColumn] || board[nextRow][nextColumn] != word.charAt(index)) {
                continue;
            }
            visited[nextRow][nextColumn] = true;
            collect(board, word, nextRow, nextColumn, index + 1, visited, moves, steps, path + moves[i], out);
            visited[nextRow][nextColumn] = false;
        }
    }
}
