package atlas.athistogram;

import java.util.Arrays;

/** Prints the lesson bars on both routes, the three shapes and the official examples of both problems. */
public final class LargestRectangleDemo {
    private LargestRectangleDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {2, 4, 4, 3, 5, 1, 6};
        System.out.println("lesson " + Arrays.toString(lesson));
        RectResult scan = LargestRectangle.brute(lesson);
        System.out.println("brute  area " + scan.largest() + " reads " + scan.reads());
        RectResult stack = LargestRectangle.stack(lesson);
        System.out.println("stack  area " + stack.largest() + " pushes " + stack.pushes()
                + " pops " + stack.pops() + " waiting " + stack.waiting() + " reads " + stack.reads());
        int[] rising = {1, 2, 3, 4};
        System.out.println("rising " + Arrays.toString(rising) + " area " + LargestRectangle.stack(rising).largest()
                + " pops " + LargestRectangle.stack(rising).pops());
        int[] falling = {4, 3, 2, 1};
        System.out.println("falling " + Arrays.toString(falling) + " area " + LargestRectangle.stack(falling).largest()
                + " pops " + LargestRectangle.stack(falling).pops());
        int[] equal = {3, 3, 3};
        System.out.println("equal " + Arrays.toString(equal) + " area " + LargestRectangle.stack(equal).largest()
                + " pops " + LargestRectangle.stack(equal).pops());
        System.out.println("1277 first gives " + Q1277.countSquares(new int[][] {{0, 1, 1, 1}, {1, 1, 1, 1}, {0, 1, 1, 1}})
                + ", second gives " + Q1277.countSquares(new int[][] {{1, 0, 1}, {1, 1, 0}, {1, 1, 0}}));
        System.out.println("764 first gives " + Q764.orderOfLargestPlusSign(5, new int[][] {{4, 2}})
                + ", second gives " + Q764.orderOfLargestPlusSign(1, new int[][] {{0, 0}}));
    }
}
