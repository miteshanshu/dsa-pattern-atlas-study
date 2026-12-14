package atlas.prefix2d;

import java.util.Arrays;

/** Prints the row's worked examples next to the direct oracles. */
public final class RectanglePrefixDemo {
    private RectanglePrefixDemo() { }

    public static void main(String[] args) {
        int[][] g = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        RectanglePrefix rp = new RectanglePrefix(g);
        System.out.println("grid=[[1, 2, 3], [4, 5, 6], [7, 8, 9]]");
        System.out.println("sum(1,1,3,3)=" + rp.sum(1, 1, 3, 3) + " oracle=" + RectanglePrefixOracle.sum(g, 1, 1, 3, 3));
        System.out.println("sum(0,0,2,2)=" + rp.sum(0, 0, 2, 2) + " oracle=" + RectanglePrefixOracle.sum(g, 0, 0, 2, 2));
        System.out.println("sum(2,2,3,3)=" + rp.sum(2, 2, 3, 3) + " oracle=" + RectanglePrefixOracle.sum(g, 2, 2, 3, 3));
        System.out.println("sum(1,1,1,1)=" + rp.sum(1, 1, 1, 1) + " oracle=" + RectanglePrefixOracle.sum(g, 1, 1, 1, 1));

        int[][] mat1 = {{1, 1, 3, 2, 4, 3, 2}, {1, 1, 3, 2, 4, 3, 2}, {1, 1, 3, 2, 4, 3, 2}};
        System.out.println("1292 mat=3x7 threshold=4 side=" + RectanglePrefix.maxSquareSide(mat1, 4)
                + " oracle=" + RectanglePrefixOracle.maxSquareSide(mat1, 4));
        int[][] mat2 = {{2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}};
        System.out.println("1292 mat=5x5 threshold=1 side=" + RectanglePrefix.maxSquareSide(mat2, 1)
                + " oracle=" + RectanglePrefixOracle.maxSquareSide(mat2, 1));

        int[][] grid1 = {{7, 6, 3}, {6, 6, 1}};
        System.out.println("3070 grid=[[7, 6, 3], [6, 6, 1]] k=18 count=" + RectanglePrefix.countOriginAtMost(grid1, 18)
                + " oracle=" + RectanglePrefixOracle.countOriginAtMost(grid1, 18));
        int[][] grid2 = {{7, 2, 9}, {1, 5, 0}, {2, 6, 6}};
        System.out.println("3070 grid=[[7, 2, 9], [1, 5, 0], [2, 6, 6]] k=20 count=" + RectanglePrefix.countOriginAtMost(grid2, 20)
                + " oracle=" + RectanglePrefixOracle.countOriginAtMost(grid2, 20));

        int[][] stamp1 = {{1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}};
        System.out.println("2132 grid=5x4 h=4 w=3 can=" + RectanglePrefix.canStamp(stamp1, 4, 3)
                + " oracle=" + RectanglePrefixOracle.canStamp(stamp1, 4, 3));
        int[][] stamp2 = {{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}};
        System.out.println("2132 grid=4x4 h=2 w=2 can=" + RectanglePrefix.canStamp(stamp2, 2, 2)
                + " oracle=" + RectanglePrefixOracle.canStamp(stamp2, 2, 2));
    }
}
