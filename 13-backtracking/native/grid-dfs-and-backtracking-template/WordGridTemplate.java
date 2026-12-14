import java.util.ArrayList;
import java.util.List;

/**
 * Grid depth first search with backtracking, standalone: from every cell that holds the first letter,
 * mark the cell, try the four neighbours that hold the next letter, and clear the mark on the way out.
 * The class counts the paths that spell the word and can list them.
 */
public final class WordGridTemplate {
    private static final char[] MOVES = {'D', 'R', 'U', 'L'};
    private static final int[][] STEPS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public static int countPaths(char[][] board, String word) {
        List<String> out = new ArrayList<>();
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (board[row][column] != word.charAt(0)) continue;
                visited[row][column] = true;
                walk(board, word, row, column, 1, visited, "", out);
                visited[row][column] = false;
            }
        }
        return out.size();
    }

    private static void walk(char[][] board, String word, int row, int column, int index, boolean[][] visited,
            String path, List<String> out) {
        if (index == word.length()) {
            out.add(path);
            return;
        }
        for (int i = 0; i < MOVES.length; i++) {
            int nextRow = row + STEPS[i][0];
            int nextColumn = column + STEPS[i][1];
            if (nextRow < 0 || nextRow >= board.length || nextColumn < 0 || nextColumn >= board[0].length) continue;
            if (visited[nextRow][nextColumn] || board[nextRow][nextColumn] != word.charAt(index)) continue;
            visited[nextRow][nextColumn] = true;
            walk(board, word, nextRow, nextColumn, index + 1, visited, path + MOVES[i], out);
            visited[nextRow][nextColumn] = false;
        }
    }

    public static void main(String[] args) {
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        System.out.println("ABCCED -> " + countPaths(board, "ABCCED"));
    }
}
