import java.util.Arrays;

/**
 * A knight's tour by backtracking with a move ordering, standalone: one square per call, the eight moves are
 * put in the order of the fewest onward moves from where they land, and the search stops at the first tour.
 * A reader swaps the ordering method for another heuristic and keeps the walk, the undo and the counters.
 */
public final class KnightTourTemplate {
    private static final int[][] MOVES = {{2, 1}, {1, 2}, {-1, 2}, {-2, 1}, {-2, -1}, {-1, -2}, {1, -2}, {2, -1}};

    private KnightTourTemplate() { }

    public static int[] tour(int size, int startRow, int startCol) {
        int[] order = new int[size * size];
        order[startRow * size + startCol] = 1;
        return step(size, order, 2, startRow, startCol) ? order : null;
    }

    private static boolean step(int size, int[] order, int visited, int row, int col) {
        if (visited == size * size + 1) {
            return true;
        }
        for (int[] move : ordered(size, order, row, col)) {
            int nextRow = row + move[0];
            int nextCol = col + move[1];
            if (nextRow < 0 || nextRow >= size || nextCol < 0 || nextCol >= size) {
                continue;
            }
            if (order[nextRow * size + nextCol] != 0) {
                continue;
            }
            order[nextRow * size + nextCol] = visited;
            if (step(size, order, visited + 1, nextRow, nextCol)) {
                return true;
            }
            order[nextRow * size + nextCol] = 0;
        }
        return false;
    }

    private static int[][] ordered(int size, int[] order, int row, int col) {
        int[][] moves = new int[MOVES.length][];
        int[] weight = new int[MOVES.length];
        for (int i = 0; i < MOVES.length; i++) {
            moves[i] = MOVES[i];
            int nextRow = row + MOVES[i][0];
            int nextCol = col + MOVES[i][1];
            if (nextRow < 0 || nextRow >= size || nextCol < 0 || nextCol >= size || order[nextRow * size + nextCol] != 0) {
                weight[i] = Integer.MAX_VALUE;
                continue;
            }
            weight[i] = onward(size, order, nextRow, nextCol);
        }
        for (int i = 1; i < moves.length; i++) {
            int[] move = moves[i];
            int w = weight[i];
            int j = i - 1;
            while (j >= 0 && weight[j] > w) {
                moves[j + 1] = moves[j];
                weight[j + 1] = weight[j];
                j--;
            }
            moves[j + 1] = move;
            weight[j + 1] = w;
        }
        return moves;
    }

    private static int onward(int size, int[] order, int row, int col) {
        int count = 0;
        for (int[] move : MOVES) {
            int r = row + move[0];
            int c = col + move[1];
            if (r >= 0 && r < size && c >= 0 && c < size && order[r * size + c] == 0) {
                count++;
            }
        }
        return count;
    }

    public static boolean isTour(int[] order, int size) {
        if (order == null || order.length != size * size) {
            return false;
        }
        int[] rowOf = new int[size * size + 1];
        int[] colOf = new int[size * size + 1];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int value = order[r * size + c];
                if (value < 1 || value > size * size) {
                    return false;
                }
                rowOf[value] = r;
                colOf[value] = c;
            }
        }
        for (int step = 2; step <= size * size; step++) {
            int dr = Math.abs(rowOf[step] - rowOf[step - 1]);
            int dc = Math.abs(colOf[step] - colOf[step - 1]);
            if (!((dr == 2 && dc == 1) || (dr == 1 && dc == 2))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(tour(5, 0, 0)));
        System.out.println(isTour(tour(5, 0, 0), 5));
    }
}
