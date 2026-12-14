package atlas.intervals;

import java.util.Arrays;

/** Prints the cases the meeting-rooms row's ledger records. */
public final class OverlapDetectionDemo {

    private OverlapDetectionDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println("lesson overlap " + OverlapDetection.anyOverlap(lesson) + " pairs "
                + OverlapDetection.conflictingPairs(lesson) + " depth " + OverlapDetection.maxConcurrent(lesson)
                + " by point " + OverlapDetection.maxConcurrentByPoint(lesson));

        int[][] apart = {{7, 10}, {2, 4}};
        System.out.println("apart overlap " + OverlapDetection.anyOverlap(apart) + " pairs "
                + OverlapDetection.conflictingPairs(apart) + " depth " + OverlapDetection.maxConcurrent(apart)
                + " by point " + OverlapDetection.maxConcurrentByPoint(apart));

        int[][] touching = {{1, 5}, {5, 8}};
        System.out.println("touching overlap " + OverlapDetection.anyOverlap(touching) + " pairs "
                + OverlapDetection.conflictingPairs(touching) + " depth " + OverlapDetection.maxConcurrent(touching)
                + " by point " + OverlapDetection.maxConcurrentByPoint(touching));

        int[][] same = {{1, 3}, {1, 3}, {1, 3}};
        System.out.println("same overlap " + OverlapDetection.anyOverlap(same) + " pairs "
                + OverlapDetection.conflictingPairs(same) + " depth " + OverlapDetection.maxConcurrent(same));

        int[][] none = {};
        System.out.println("none overlap " + OverlapDetection.anyOverlap(none) + " pairs "
                + OverlapDetection.conflictingPairs(none) + " depth " + OverlapDetection.maxConcurrent(none));

        System.out.println("slots " + Arrays.toString(
                OverlapDetection.slotTotals(new int[][] {{1, 3}, {2, 5}}, 1, 5)));

        System.out.println("q1854 first " + Q1854.maximumPopulationYear(new int[][] {{1993, 1999}, {2000, 2010}}));
        System.out.println("q1854 second " + Q1854.maximumPopulationYear(new int[][] {{1950, 1961}, {1960, 1971}}));
        System.out.println("q1109 first " + Arrays.toString(
                Q1109.corpFlightBookings(new int[][] {{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5)));
        System.out.println("q1109 second " + Arrays.toString(
                Q1109.corpFlightBookings(new int[][] {{1, 2, 10}, {2, 2, 15}}, 2)));

        int agree = 0;
        java.util.Random random = new java.util.Random(2206);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            if (OverlapDetection.maxConcurrent(cases) == OverlapDetection.maxConcurrentByPoint(cases)
                    && (OverlapDetection.anyOverlap(cases) == (OverlapDetection.conflictingPairs(cases) > 0))) {
                agree++;
            }
        }
        System.out.println("two hundred cases agree " + agree);
    }

    private static int[][] randomCases(java.util.Random random) {
        int count = 1 + random.nextInt(5);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(10);
            cases[i] = new int[] {start, start + 1 + random.nextInt(3)};
        }
        return cases;
    }
}
