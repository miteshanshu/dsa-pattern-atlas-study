package atlas.nextsmaller;

import java.util.Arrays;

/** Prints the lesson array on both routes, the three edge shapes and the official examples of both problems. */
public final class NextSmallerDemo {
    private NextSmallerDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {5, 2, 7, 4, 3, 8, 1, 6};
        System.out.println("lesson " + Arrays.toString(lesson));
        System.out.println("brute  " + Arrays.toString(NextSmaller.brute(lesson).answers())
                + " reads " + NextSmaller.brute(lesson).reads());
        NsResult stack = NextSmaller.stack(lesson);
        System.out.println("stack  " + Arrays.toString(stack.answers())
                + " pushes " + stack.pushes() + " pops " + stack.pops() + " waiting " + stack.waiting());
        int[] rising = {1, 3, 5, 7, 9};
        System.out.println("rising " + Arrays.toString(rising) + " brute " + Arrays.toString(NextSmaller.brute(rising).answers())
                + " stack " + Arrays.toString(NextSmaller.stack(rising).answers())
                + " pops " + NextSmaller.stack(rising).pops());
        int[] falling = {9, 7, 5, 3, 1};
        System.out.println("falling " + Arrays.toString(falling) + " brute " + Arrays.toString(NextSmaller.brute(falling).answers())
                + " stack " + Arrays.toString(NextSmaller.stack(falling).answers())
                + " pops " + NextSmaller.stack(falling).pops());
        int[] equal = {4, 4, 4};
        System.out.println("equal " + Arrays.toString(equal) + " stack " + Arrays.toString(NextSmaller.stack(equal).answers())
                + " pops " + NextSmaller.stack(equal).pops());
        int[] boundaryA = {1, 4, 3, 3, 2};
        System.out.println("3113 " + Arrays.toString(boundaryA) + " gives " + Q3113.numberOfSubarrays(boundaryA));
        int[] pickA = {3, 5, 2, 6};
        int[] pickB = {2, 4, 3, 3, 5, 4, 9, 6};
        System.out.println("1673 " + Arrays.toString(pickA) + " k 2 gives " + Arrays.toString(Q1673.mostCompetitive(pickA, 2))
                + ", " + Arrays.toString(pickB) + " k 4 gives " + Arrays.toString(Q1673.mostCompetitive(pickB, 4)));
    }
}
