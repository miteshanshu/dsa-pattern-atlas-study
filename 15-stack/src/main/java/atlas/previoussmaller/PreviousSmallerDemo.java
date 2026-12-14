package atlas.previoussmaller;

import java.util.Arrays;

/** Prints the lesson array on both routes, the three edge shapes and the official examples of both problems. */
public final class PreviousSmallerDemo {
    private PreviousSmallerDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {6, 2, 7, 4, 1, 5, 3, 8};
        System.out.println("lesson " + Arrays.toString(lesson));
        System.out.println("brute  " + Arrays.toString(PreviousSmaller.brute(lesson).answers())
                + " reads " + PreviousSmaller.brute(lesson).reads());
        PsResult stack = PreviousSmaller.stack(lesson);
        System.out.println("stack  " + Arrays.toString(stack.answers())
                + " pushes " + stack.pushes() + " pops " + stack.pops() + " waiting " + stack.waiting());
        int[] rising = {1, 3, 5, 7, 9};
        System.out.println("rising " + Arrays.toString(rising) + " brute " + Arrays.toString(PreviousSmaller.brute(rising).answers())
                + " stack " + Arrays.toString(PreviousSmaller.stack(rising).answers())
                + " pops " + PreviousSmaller.stack(rising).pops());
        int[] falling = {9, 7, 5, 3, 1};
        System.out.println("falling " + Arrays.toString(falling) + " brute " + Arrays.toString(PreviousSmaller.brute(falling).answers())
                + " stack " + Arrays.toString(PreviousSmaller.stack(falling).answers())
                + " pops " + PreviousSmaller.stack(falling).pops());
        int[] equal = {4, 4, 4};
        System.out.println("equal " + Arrays.toString(equal) + " stack " + Arrays.toString(PreviousSmaller.stack(equal).answers())
                + " pops " + PreviousSmaller.stack(equal).pops());
        int[][] onesA = {{1, 0, 1}, {1, 1, 0}, {1, 1, 0}};
        int[][] onesB = {{0, 1, 1, 0}, {0, 1, 1, 1}, {1, 1, 1, 0}};
        System.out.println("1504 first gives " + Q1504.numSubmat(onesA) + ", second gives " + Q1504.numSubmat(onesB));
        int[][] subA = {{0, 0, 1}, {1, 1, 1}, {1, 0, 1}};
        int[][] subB = {{1, 0, 1, 0, 1}};
        int[][] subC = {{1, 1, 0}, {1, 0, 1}};
        System.out.println("1727 first gives " + Q1727.largestSubmatrix(subA) + ", second gives " + Q1727.largestSubmatrix(subB)
                + ", third gives " + Q1727.largestSubmatrix(subC));
    }
}
