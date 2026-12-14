package atlas.intervals;

import java.util.Arrays;

/** Prints the cases the remove-overlapping-intervals row's ledger records. */
public final class IntervalRemoveDemo {

    private IntervalRemoveDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        System.out.println("lesson kept " + IntervalRemove.maxKeep(lesson) + " removed "
                + IntervalRemove.removeCount(lesson) + " brute " + IntervalRemove.maxKeepBrute(lesson));

        int[][] apart = {{1, 2}, {4, 5}, {7, 8}};
        System.out.println("apart kept " + IntervalRemove.maxKeep(apart) + " removed "
                + IntervalRemove.removeCount(apart) + " brute " + IntervalRemove.maxKeepBrute(apart));

        int[][] same = {{1, 3}, {1, 3}, {1, 3}};
        System.out.println("same kept " + IntervalRemove.maxKeep(same) + " removed "
                + IntervalRemove.removeCount(same) + " brute " + IntervalRemove.maxKeepBrute(same));

        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        System.out.println("nested kept " + IntervalRemove.maxKeep(nested) + " removed "
                + IntervalRemove.removeCount(nested) + " brute " + IntervalRemove.maxKeepBrute(nested));

        int[][] none = {};
        System.out.println("none kept " + IntervalRemove.maxKeep(none) + " removed "
                + IntervalRemove.removeCount(none));

        int[][] weighted = {{1, 3}, {2, 5}, {4, 6}, {6, 9}};
        int[] weight = {5, 6, 5, 4};
        System.out.println("weighted closed " + IntervalRemove.maxWeight(weighted, weight, false) + " scan "
                + IntervalRemove.maxWeightByScan(weighted, weight, false) + " half-open "
                + IntervalRemove.maxWeight(weighted, weight, true) + " scan "
                + IntervalRemove.maxWeightByScan(weighted, weight, true));

        System.out.println("at most one " + IntervalRemove.maxWeightAtMost(weighted, weight, 1) + " at most two "
                + IntervalRemove.maxWeightAtMost(weighted, weight, 2) + " at most three "
                + IntervalRemove.maxWeightAtMost(weighted, weight, 3));

        System.out.println("q2008 first " + Q2008.maxTaxiEarnings(5, new int[][] {{2, 5, 4}, {1, 5, 1}}));
        System.out.println("q2008 second " + Q2008.maxTaxiEarnings(20,
                new int[][] {{1, 6, 1}, {3, 10, 2}, {10, 12, 3}, {11, 12, 2}, {12, 15, 2}, {13, 18, 1}}));
        System.out.println("q1751 first " + Q1751.maxValue(new int[][] {{1, 2, 4}, {3, 4, 3}, {2, 3, 1}}, 2));
        System.out.println("q1751 second " + Q1751.maxValue(
                new int[][] {{1, 2, 4}, {3, 4, 3}, {2, 3, 10}}, 2));

        int agree = 0;
        java.util.Random random = new java.util.Random(2205);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            if (IntervalRemove.maxKeep(cases) == IntervalRemove.maxKeepBrute(cases)) {
                agree++;
            }
        }
        System.out.println("two hundred cases agree " + agree);
    }

    private static int[][] randomCases(java.util.Random random) {
        int count = 1 + random.nextInt(5);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(9);
            cases[i] = new int[] {start, start + 1 + random.nextInt(3)};
        }
        return cases;
    }
}
