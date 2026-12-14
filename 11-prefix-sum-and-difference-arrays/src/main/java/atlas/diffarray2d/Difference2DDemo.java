package atlas.diffarray2d;

import java.util.Arrays;

/** Prints the row's worked examples next to the direct oracles. */
public final class Difference2DDemo {
    private Difference2DDemo() { }

    static String grid(long[][] g) {
        StringBuilder sb = new StringBuilder("[");
        for (int r = 0; r < g.length; r++) {
            if (r > 0) sb.append(", ");
            sb.append(Arrays.toString(g[r]));
        }
        return sb.append(']').toString();
    }

    public static void main(String[] args) {
        int[][] updates = {{0, 0, 1, 1, 2}, {1, 2, 3, 3, 1}, {2, 1, 2, 2, 3}};
        System.out.println("4x4 updates=[[0,0,1,1,+2], [1,2,3,3,+1], [2,1,2,2,+3]]");
        System.out.println("grid=" + grid(Difference2D.applyUpdates(4, 4, updates))
                + " oracle=" + grid(Difference2DOracle.applyUpdates(4, 4, updates)));

        int[][] q1 = {{1, 1, 2, 2}, {0, 0, 1, 1}};
        System.out.println("2536 n=3 queries=[[1,1,2,2],[0,0,1,1]] mat=" + Arrays.deepToString(Difference2D.rangeAddQueries(3, q1))
                + " oracle=" + Arrays.deepToString(Difference2DOracle.rangeAddQueries(3, q1)));
        int[][] q2 = {{0, 0, 1, 1}};
        System.out.println("2536 n=2 queries=[[0,0,1,1]] mat=" + Arrays.deepToString(Difference2D.rangeAddQueries(2, q2))
                + " oracle=" + Arrays.deepToString(Difference2DOracle.rangeAddQueries(2, q2)));

        int[][] ops1 = {{2, 2}, {3, 3}};
        System.out.println("598 m=3 n=3 ops=[[2,2],[3,3]] count=" + Difference2D.maxCount(3, 3, ops1)
                + " oracle=" + Difference2DOracle.maxCount(3, 3, ops1));
        int[][] ops2 = {{2, 2}, {3, 3}, {3, 3}, {3, 3}, {2, 2}, {3, 3}, {3, 3}, {3, 3}, {2, 2}, {3, 3}, {3, 3}, {3, 3}};
        System.out.println("598 m=3 n=3 ops=12 ops count=" + Difference2D.maxCount(3, 3, ops2)
                + " oracle=" + Difference2DOracle.maxCount(3, 3, ops2));
        System.out.println("598 m=3 n=3 ops=[] count=" + Difference2D.maxCount(3, 3, new int[0][])
                + " oracle=" + Difference2DOracle.maxCount(3, 3, new int[0][]));
    }
}
