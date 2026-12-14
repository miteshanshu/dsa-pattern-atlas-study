package atlas.bouquet;

import java.util.Arrays;

/** Prints every number the chapter 23.11 pages quote. */
public final class BouquetsDemo {

    private BouquetsDemo() {
    }

    public static void main(String[] args) {
        int[] bloomDay = {1, 10, 3, 10, 2};
        System.out.println("bloomDays " + Arrays.toString(bloomDay));
        System.out.println("bouquets at 3: " + Bouquets.bouquetsAt(bloomDay, 3, 1));
        System.out.println("runs at 3: " + Arrays.toString(Bouquets.runsAt(bloomDay, 3)));
        System.out.println("min days for 3 of 1: " + Bouquets.minimumDays(bloomDay, 3, 1));
        System.out.println("min days for 3 of 2: " + Bouquets.minimumDays(bloomDay, 3, 2));
        System.out.println("q1482 first: " + Q1482.minDays(new int[] {1, 10, 3, 10, 2}, 3, 1));
        System.out.println("q1482 second: " + Q1482.minDays(new int[] {1, 10, 3, 10, 2}, 3, 2));
        System.out.println("q1482 third: " + Q1482.minDays(new int[] {7, 7, 7, 7, 12, 7, 7}, 2, 3));
        System.out.println("q1631 first: " + Q1631.minimumEffortPath(new int[][] {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}}));
        System.out.println("q1631 second: " + Q1631.minimumEffortPath(new int[][] {{1, 2, 3}, {3, 8, 4}, {5, 3, 5}}));
        System.out.println("q1631 third: " + Q1631.minimumEffortPath(new int[][] {
            {1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}}));
    }
}
