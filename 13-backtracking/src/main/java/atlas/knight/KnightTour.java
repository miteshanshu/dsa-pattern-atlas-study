package atlas.knight;

/**
 * A knight's tour by backtracking with a move ordering, one square per call. The order decides which of the
 * eight moves is tried first: the plain order is the list of moves, and the heuristic order puts the move
 * whose landing square has the fewest onward moves first. Every counter is a fact about one run.
 */
public final class KnightTour {
    private static final int[][] MOVES = {{2, 1}, {1, 2}, {-1, 2}, {-2, 1}, {-2, -1}, {-1, -2}, {1, -2}, {2, -1}};

    private KnightTour() { }

    public static final class Result {
        private final int[] order;
        private final int calls;
        private final int placements;
        private final int deadEnds;
        private final int depth;

        Result(int[] order, int calls, int placements, int deadEnds, int depth) {
            this.order = order;
            this.calls = calls;
            this.placements = placements;
            this.deadEnds = deadEnds;
            this.depth = depth;
        }

        public boolean exists() { return order != null; }

        public int[] order() { return order == null ? null : order.clone(); }

        public int calls() { return calls; }

        public int placements() { return placements; }

        public int deadEnds() { return deadEnds; }

        public int depth() { return depth; }
    }

    public static Result search(int size, int startRow, int startCol, boolean heuristic) {
        if (size < 1 || size > 8) {
            throw new IllegalArgumentException("size must be between 1 and 8");
        }
        if (startRow < 0 || startRow >= size || startCol < 0 || startCol >= size) {
            throw new IllegalArgumentException("start outside the board");
        }
        int[] order = new int[size * size];
        order[startRow * size + startCol] = 1;
        int[] counters = new int[4];
        boolean done = step(size, order, 2, startRow, startCol, heuristic, counters);
        int[] answer = null;
        if (done) {
            answer = order;
        }
        return new Result(answer, counters[0], counters[1], counters[2], counters[3]);
    }

    private static boolean step(int size, int[] order, int visited, int row, int col, boolean heuristic, int[] counters) {
        counters[0]++;
        if (visited - 1 > counters[3]) {
            counters[3] = visited - 1;
        }
        if (visited == size * size + 1) {
            return true;
        }
        int[][] candidates = heuristic ? byOnwardMoves(size, order, row, col) : MOVES;
        for (int[] move : candidates) {
            int nextRow = row + move[0];
            int nextCol = col + move[1];
            if (nextRow < 0 || nextRow >= size || nextCol < 0 || nextCol >= size) {
                continue;
            }
            if (order[nextRow * size + nextCol] != 0) {
                continue;
            }
            order[nextRow * size + nextCol] = visited;
            counters[1]++;
            if (step(size, order, visited + 1, nextRow, nextCol, heuristic, counters)) {
                return true;
            }
            order[nextRow * size + nextCol] = 0;
            counters[2]++;
        }
        return false;
    }

    private static int[][] byOnwardMoves(int size, int[] order, int row, int col) {
        int[][] copy = new int[MOVES.length][];
        int[] weight = new int[MOVES.length];
        for (int i = 0; i < MOVES.length; i++) {
            copy[i] = MOVES[i];
            int nextRow = row + MOVES[i][0];
            int nextCol = col + MOVES[i][1];
            if (nextRow < 0 || nextRow >= size || nextCol < 0 || nextCol >= size || order[nextRow * size + nextCol] != 0) {
                weight[i] = Integer.MAX_VALUE;
                continue;
            }
            int onward = 0;
            for (int[] move : MOVES) {
                int r = nextRow + move[0];
                int c = nextCol + move[1];
                if (r >= 0 && r < size && c >= 0 && c < size && order[r * size + c] == 0) {
                    onward++;
                }
            }
            weight[i] = onward;
        }
        for (int i = 1; i < copy.length; i++) {
            int[] move = copy[i];
            int w = weight[i];
            int j = i - 1;
            while (j >= 0 && weight[j] > w) {
                copy[j + 1] = copy[j];
                weight[j + 1] = weight[j];
                j--;
            }
            copy[j + 1] = move;
            weight[j + 1] = w;
        }
        return copy;
    }

    public static boolean exists(int size, int startRow, int startCol) {
        return search(size, startRow, startCol, true).exists();
    }

    public static int[] tour(int size, int startRow, int startCol) {
        return search(size, startRow, startCol, true).order();
    }

    public static boolean isTour(int[] order, int size, int startRow, int startCol) {
        if (order == null || order.length != size * size || order[startRow * size + startCol] != 1) {
            return false;
        }
        int[] rowOf = new int[size * size + 1];
        int[] colOf = new int[size * size + 1];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int value = order[r * size + c];
                if (value < 1 || value > size * size || rowOf[value] != 0 || colOf[value] != 0) {
                    return false;
                }
                rowOf[value] = r + 1;
                colOf[value] = c + 1;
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
}
