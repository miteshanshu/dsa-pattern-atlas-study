package atlas.nextgreater;

import java.util.Arrays;

/** Prints the lesson array on both routes, the two edge shapes and the official examples of both problems. */
public final class NextGreaterDemo {
    private NextGreaterDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {3, 1, 4, 1, 5, 9, 2, 6};
        System.out.println("lesson " + Arrays.toString(lesson));
        System.out.println("brute  " + Arrays.toString(NextGreater.brute(lesson).answers())
                + " reads " + NextGreater.brute(lesson).reads());
        NgResult stack = NextGreater.stack(lesson);
        System.out.println("stack  " + Arrays.toString(stack.answers())
                + " pushes " + stack.pushes() + " pops " + stack.pops() + " waiting " + stack.waiting());
        int[] falling = {9, 7, 5, 3, 1};
        System.out.println("falling " + Arrays.toString(falling) + " brute " + Arrays.toString(NextGreater.brute(falling).answers())
                + " stack " + Arrays.toString(NextGreater.stack(falling).answers())
                + " pops " + NextGreater.stack(falling).pops());
        int[] rising = {1, 3, 5, 7, 9};
        System.out.println("rising " + Arrays.toString(rising) + " brute " + Arrays.toString(NextGreater.brute(rising).answers())
                + " stack " + Arrays.toString(NextGreater.stack(rising).answers())
                + " pops " + NextGreater.stack(rising).pops());
        int[] stepsA = {5, 3, 4, 4, 7, 3, 6, 11, 8, 5, 11};
        int[] stepsB = {4, 5, 7, 7, 13};
        System.out.println("2289 " + Arrays.toString(stepsA) + " gives " + Q2289.totalSteps(stepsA)
                + ", " + Arrays.toString(stepsB) + " gives " + Q2289.totalSteps(stepsB));
        int[] seeA = {10, 6, 8, 5, 11, 9};
        int[] seeB = {5, 1, 2, 3, 10};
        System.out.println("1944 " + Arrays.toString(seeA) + " gives " + Arrays.toString(Q1944.canSeePersonsCount(seeA))
                + ", " + Arrays.toString(seeB) + " gives " + Arrays.toString(Q1944.canSeePersonsCount(seeB)));
    }
}
