package atlas.graphs;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 909 Snakes and Ladders: the fewest throws to reach the last square of the board.
 *
 * <p>The board is read from the bottom left, one row up at a time, and every second row is read
 * right to left. A square is a vertex of an implicit graph whose edges are the six throws, so the
 * walk is the same breadth-first walk with the neighbours computed from the square number.
 */
public final class Q909 {
    private Q909() {
    }

    /** The fewest throws from square one to the last square, or -1 when it cannot be reached. */
    public static int snakesAndLadders(int[][] board) {
        if (board == null || board.length == 0 || board[0] == null || board[0].length == 0) {
            throw new IllegalArgumentException("the board is required");
        }
        int size = board.length;
        for (int[] row : board) {
            if (row == null || row.length != size) {
                throw new IllegalArgumentException("the board is not square");
            }
        }
        int last = size * size;
        boolean[] seen = new boolean[last + 1];
        Deque<Integer> queue = new ArrayDeque<>();
        seen[1] = true;
        queue.addLast(1);
        int throwsSoFar = 0;
        while (!queue.isEmpty()) {
            int ring = queue.size();
            for (int at = 0; at < ring; at++) {
                int square = queue.pollFirst();
                if (square == last) {
                    return throwsSoFar;
                }
                for (int die = 1; die <= 6 && square + die <= last; die++) {
                    int next = landOn(board, square + die);
                    if (seen[next]) {
                        continue;
                    }
                    seen[next] = true;
                    queue.addLast(next);
                }
            }
            throwsSoFar++;
        }
        return -1;
    }

    /** The square a throw lands on, following a snake or a ladder when the board has one there. */
    private static int landOn(int[][] board, int square) {
        int size = board.length;
        int rowFromBottom = (square - 1) / size;
        int within = (square - 1) % size;
        int column = rowFromBottom % 2 == 0 ? within : size - 1 - within;
        int row = size - 1 - rowFromBottom;
        int jump = board[row][column];
        return jump == -1 ? square : jump;
    }
}
