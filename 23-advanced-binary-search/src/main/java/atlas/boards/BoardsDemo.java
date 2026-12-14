package atlas.boards;

import java.util.Arrays;

/** Prints every number the chapter 23.07 pages quote. */
public final class BoardsDemo {

    private BoardsDemo() {
    }

    public static void main(String[] args) {
        int[] boards = {5, 10, 15, 20};
        System.out.println("boards " + Arrays.toString(boards));
        System.out.println("painters at 20: " + Painters.paintersNeeded(boards, 20));
        System.out.println("time for 2: " + Painters.minimiseMaximumTime(boards, 2));
        System.out.println("time for 3: " + Painters.minimiseMaximumTime(boards, 3));
        System.out.println("loads at 30: " + Arrays.toString(Painters.loadsAt(boards, 2, 30)));
        System.out.println("q2187 first: " + Q2187.minimumTime(new int[] {1, 2, 3}, 5));
        System.out.println("q2187 second: " + Q2187.minimumTime(new int[] {2}, 1));
        System.out.println("q1870 first: " + Q1870.minSpeedOnTime(new int[] {1, 3, 2}, 6));
        System.out.println("q1870 second: " + Q1870.minSpeedOnTime(new int[] {1, 3, 2}, 2.7));
        System.out.println("q1870 third: " + Q1870.minSpeedOnTime(new int[] {1, 3, 2}, 1.9));
    }
}
