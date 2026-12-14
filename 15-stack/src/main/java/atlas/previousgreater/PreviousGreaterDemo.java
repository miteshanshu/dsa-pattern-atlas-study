package atlas.previousgreater;

import java.util.Arrays;

/** Prints the lesson array on both routes, the three edge shapes and the official examples of both problems. */
public final class PreviousGreaterDemo {
    private PreviousGreaterDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {2, 5, 1, 6, 3, 8, 4, 7};
        System.out.println("lesson " + Arrays.toString(lesson));
        System.out.println("brute  " + Arrays.toString(PreviousGreater.brute(lesson).answers())
                + " reads " + PreviousGreater.brute(lesson).reads());
        PgResult stack = PreviousGreater.stack(lesson);
        System.out.println("stack  " + Arrays.toString(stack.answers())
                + " pushes " + stack.pushes() + " pops " + stack.pops() + " waiting " + stack.waiting());
        int[] rising = {1, 3, 5, 7, 9};
        System.out.println("rising " + Arrays.toString(rising) + " brute " + Arrays.toString(PreviousGreater.brute(rising).answers())
                + " stack " + Arrays.toString(PreviousGreater.stack(rising).answers())
                + " pops " + PreviousGreater.stack(rising).pops());
        int[] falling = {9, 7, 5, 3, 1};
        System.out.println("falling " + Arrays.toString(falling) + " brute " + Arrays.toString(PreviousGreater.brute(falling).answers())
                + " stack " + Arrays.toString(PreviousGreater.stack(falling).answers())
                + " pops " + PreviousGreater.stack(falling).pops());
        int[] equal = {4, 4, 4};
        System.out.println("equal " + Arrays.toString(equal) + " stack " + Arrays.toString(PreviousGreater.stack(equal).answers())
                + " pops " + PreviousGreater.stack(equal).pops());
        int[] treeA = {6, 2, 4};
        int[] treeB = {4, 11};
        System.out.println("1130 " + Arrays.toString(treeA) + " gives " + Q1130.mctFromLeafValues(treeA)
                + ", " + Arrays.toString(treeB) + " gives " + Q1130.mctFromLeafValues(treeB));
        int[] strengthA = {1, 3, 1, 2};
        int[] strengthB = {5, 4, 6};
        System.out.println("2281 " + Arrays.toString(strengthA) + " gives " + Q2281.totalStrength(strengthA)
                + ", " + Arrays.toString(strengthB) + " gives " + Q2281.totalStrength(strengthB));
    }
}
