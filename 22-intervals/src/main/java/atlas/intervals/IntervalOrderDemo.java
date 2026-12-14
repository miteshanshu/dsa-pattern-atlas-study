package atlas.intervals;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the sorting-intervals row's ledger records. */
public final class IntervalOrderDemo {

    private IntervalOrderDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{3, 5}, {1, 4}, {6, 8}, {2, 2}};
        System.out.println("by start " + Arrays.deepToString(IntervalOrder.sortedByStart(lesson)) + " by end "
                + Arrays.deepToString(IntervalOrder.sortedByEnd(lesson)));
        System.out.println("lesson kept " + IntervalOrder.maxDisjoint(lesson) + " brute "
                + IntervalOrder.brute(lesson) + " touching " + IntervalOrder.adjacentOverlaps(lesson));

        int[][] apart = {{1, 2}, {4, 5}, {7, 8}};
        System.out.println("apart kept " + IntervalOrder.maxDisjoint(apart) + " brute " + IntervalOrder.brute(apart)
                + " touching " + IntervalOrder.adjacentOverlaps(apart));

        int[][] same = {{1, 3}, {1, 3}, {1, 3}};
        System.out.println("same kept " + IntervalOrder.maxDisjoint(same) + " brute " + IntervalOrder.brute(same)
                + " touching " + IntervalOrder.adjacentOverlaps(same));

        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        System.out.println("nested kept " + IntervalOrder.maxDisjoint(nested) + " brute "
                + IntervalOrder.brute(nested) + " touching " + IntervalOrder.adjacentOverlaps(nested));

        int[][] none = {};
        System.out.println("no intervals kept " + IntervalOrder.maxDisjoint(none) + " brute "
                + IntervalOrder.brute(none));

        Random random = new Random(2202);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(6);
            int[][] made = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(10);
                made[i] = new int[] {start, start + random.nextInt(4)};
            }
            if (IntervalOrder.maxDisjoint(made) == IntervalOrder.brute(made)) {
                agreed++;
            }
        }
        System.out.println("two hundred cases agree " + agreed);

        System.out.println("q2580 first " + Q2580.countWays(new int[][] {{6, 10}, {5, 15}}) + " brute "
                + Q2580.brute(new int[][] {{6, 10}, {5, 15}}));
        System.out.println("q2580 second " + Q2580.countWays(new int[][] {{1, 3}, {10, 20}, {2, 5}, {4, 8}})
                + " brute " + Q2580.brute(new int[][] {{1, 3}, {10, 20}, {2, 5}, {4, 8}}));
        System.out.println("q2580 third " + Q2580.countWays(new int[][] {{1, 3}, {10, 20}}) + " brute "
                + Q2580.brute(new int[][] {{1, 3}, {10, 20}}));

        System.out.println("q2274 first " + Q2274.maxConsecutive(2, 9, new int[] {4, 6}) + " brute "
                + Q2274.brute(2, 9, new int[] {4, 6}));
        System.out.println("q2274 second " + Q2274.maxConsecutive(6, 8, new int[] {7, 6, 8}) + " brute "
                + Q2274.brute(6, 8, new int[] {7, 6, 8}));
    }
}
