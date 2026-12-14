package atlas.intervals;

import java.util.Arrays;

/** Prints the cases the insert-interval row's ledger records. */
public final class IntervalInsertDemo {

    private IntervalInsertDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] first = {{1, 3}, {6, 9}};
        System.out.println("first inserted " + Arrays.deepToString(IntervalInsert.insert(first, new int[] {2, 5}))
                + " appended " + Arrays.deepToString(IntervalInsert.insertByAppendAndMerge(first, new int[] {2, 5})));

        int[][] second = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        System.out.println("second inserted " + Arrays.deepToString(IntervalInsert.insert(second, new int[] {4, 8}))
                + " pieces " + IntervalInsert.piecesAfterInsert(second, new int[] {4, 8}));

        int[][] touching = {{1, 2}, {4, 5}};
        System.out.println("touching inserted " + Arrays.deepToString(IntervalInsert.insert(touching, new int[] {2, 4}))
                + " pieces " + IntervalInsert.piecesAfterInsert(touching, new int[] {2, 4}));

        int[][] inside = {{1, 10}};
        System.out.println("inside inserted " + Arrays.deepToString(IntervalInsert.insert(inside, new int[] {4, 5}))
                + " pieces " + IntervalInsert.piecesAfterInsert(inside, new int[] {4, 5}));

        int[][] before = {{5, 6}, {8, 9}};
        System.out.println("before inserted " + Arrays.deepToString(IntervalInsert.insert(before, new int[] {1, 2})));

        int[][] none = {};
        System.out.println("none inserted " + Arrays.deepToString(IntervalInsert.insert(none, new int[] {7, 8}))
                + " appended " + Arrays.deepToString(IntervalInsert.insertByAppendAndMerge(none, new int[] {7, 8})));

        System.out.println("runs first " + Arrays.toString(IntervalInsert.runLabels(new int[] {0, 1, 2, 4, 5, 7})));
        System.out.println("runs second " + Arrays.toString(IntervalInsert.runLabels(new int[] {0, 2, 3, 4, 6, 8, 9})));
        System.out.println("runs none " + Arrays.toString(IntervalInsert.runLabels(new int[] {})));
        System.out.println("runs single " + Arrays.toString(IntervalInsert.runLabels(new int[] {5})));

        System.out.println("q436 first " + Arrays.toString(Q436.rightInterval(new int[][] {{1, 2}}))
                + " brute " + Arrays.toString(Q436.rightIntervalBrute(new int[][] {{1, 2}})));
        System.out.println("q436 second " + Arrays.toString(Q436.rightInterval(new int[][] {{3, 4}, {2, 3}, {1, 2}}))
                + " brute " + Arrays.toString(Q436.rightIntervalBrute(new int[][] {{3, 4}, {2, 3}, {1, 2}})));
        System.out.println("q436 third " + Arrays.toString(Q436.rightInterval(new int[][] {{1, 4}, {2, 3}, {3, 4}}))
                + " brute " + Arrays.toString(Q436.rightIntervalBrute(new int[][] {{1, 4}, {2, 3}, {3, 4}})));

        System.out.println("q228 first " + Arrays.toString(Q228.summaryRanges(new int[] {0, 1, 2, 4, 5, 7})));
        System.out.println("q228 second " + Arrays.toString(Q228.summaryRanges(new int[] {0, 2, 3, 4, 6, 8, 9})));

        int agree = 0;
        java.util.Random random = new java.util.Random(2204);
        for (int i = 0; i < 200; i++) {
            int[][] merged = IntervalMerge.merge(randomCases(random));
            int[] added = randomInterval(random);
            if (Arrays.deepEquals(IntervalInsert.insert(merged, added),
                    IntervalInsert.insertByAppendAndMerge(merged, added))) {
                agree++;
            }
        }
        System.out.println("two hundred inserts agree " + agree);
    }

    private static int[] randomInterval(java.util.Random random) {
        int start = random.nextInt(10);
        return new int[] {start, start + random.nextInt(4)};
    }

    private static int[][] randomCases(java.util.Random random) {
        int count = 1 + random.nextInt(5);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(12);
            cases[i] = new int[] {start, start + random.nextInt(4)};
        }
        return cases;
    }
}
