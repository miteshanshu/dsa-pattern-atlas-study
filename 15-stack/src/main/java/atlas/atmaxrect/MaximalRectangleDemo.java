package atlas.atmaxrect;

import java.util.Arrays;

/** Prints the lesson matrix on both routes, the heights after each row, the three shapes and the official examples. */
public final class MaximalRectangleDemo {
    private MaximalRectangleDemo() {
    }

    public static void main(String[] args) {
        int[][] lesson = {{1, 0, 1, 1}, {1, 1, 1, 1}, {0, 1, 1, 1}};
        System.out.println("lesson " + Arrays.deepToString(lesson));
        MaxRectResult scan = MaximalRectangle.brute(lesson);
        System.out.println("brute  area " + scan.largest() + " reads " + scan.reads());
        MaxRectResult stack = MaximalRectangle.stack(lesson);
        System.out.println("stack  area " + stack.largest() + " rows " + stack.rows() + " pushes " + stack.pushes()
                + " pops " + stack.pops() + " waiting " + stack.waiting() + " reads " + stack.reads());
        int[] heights = new int[lesson[0].length];
        for (int r = 0; r < lesson.length; r++) {
            for (int c = 0; c < heights.length; c++) {
                heights[c] = lesson[r][c] == 0 ? 0 : heights[c] + 1;
            }
            System.out.println("row " + r + " heights " + Arrays.toString(heights)
                    + " area " + MaximalRectangle.histogram(heights).largest());
        }
        int[][] allOnes = {{1, 1, 1}, {1, 1, 1}};
        int[][] oneZero = {{1, 1, 1}, {1, 0, 1}};
        int[][] alternating = {{1, 0, 1}, {1, 0, 1}};
        System.out.println("all ones area " + MaximalRectangle.stack(allOnes).largest()
                + " pushes " + MaximalRectangle.stack(allOnes).pushes()
                + " pops " + MaximalRectangle.stack(allOnes).pops());
        System.out.println("one zero area " + MaximalRectangle.stack(oneZero).largest()
                + " pushes " + MaximalRectangle.stack(oneZero).pushes()
                + " pops " + MaximalRectangle.stack(oneZero).pops());
        System.out.println("alternating area " + MaximalRectangle.stack(alternating).largest()
                + " pushes " + MaximalRectangle.stack(alternating).pushes()
                + " pops " + MaximalRectangle.stack(alternating).pops());
        System.out.println("1139 first gives " + Q1139.largest1BorderedSquare(new int[][] {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}})
                + ", second gives " + Q1139.largest1BorderedSquare(new int[][] {{1, 1, 0, 0}}));
        System.out.println("1895 first gives " + Q1895.largestMagicSquare(new int[][] {{7, 1, 4, 5, 6}, {2, 5, 1, 6, 4}, {1, 5, 4, 3, 2}, {1, 2, 7, 3, 4}})
                + ", second gives " + Q1895.largestMagicSquare(new int[][] {{5, 1, 3, 1}, {9, 3, 3, 1}, {1, 3, 3, 8}}));
    }
}
