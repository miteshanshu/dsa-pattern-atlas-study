package atlas.intervals;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the merge-overlapping-intervals row's ledger records. */
public final class IntervalMergeDemo {

    private IntervalMergeDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println("lesson merged " + Arrays.deepToString(IntervalMerge.merge(lesson)) + " repair "
                + Arrays.deepToString(IntervalMerge.mergeByRepair(lesson)));
        System.out.println("lesson pieces " + IntervalMerge.merge(lesson).length + " repair "
                + IntervalMerge.mergeByRepair(lesson).length + " points " + IntervalMerge.coveredPoints(lesson)
                + " marked " + IntervalMerge.coveredPointsByMarking(lesson));

        int[][] touching = {{1, 2}, {2, 3}, {4, 5}};
        System.out.println("touching pieces " + IntervalMerge.merge(touching).length + " repair "
                + IntervalMerge.mergeByRepair(touching).length + " points " + IntervalMerge.coveredPoints(touching));

        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        System.out.println("nested pieces " + IntervalMerge.merge(nested).length + " repair "
                + IntervalMerge.mergeByRepair(nested).length + " points " + IntervalMerge.coveredPoints(nested));

        int[][] apart = {{1, 2}, {4, 5}, {7, 8}};
        System.out.println("apart pieces " + IntervalMerge.merge(apart).length + " repair "
                + IntervalMerge.mergeByRepair(apart).length + " points " + IntervalMerge.coveredPoints(apart));

        int[][] none = {};
        System.out.println("none pieces " + IntervalMerge.merge(none).length + " repair "
                + IntervalMerge.mergeByRepair(none).length + " points " + IntervalMerge.coveredPoints(none));

        System.out.println("insert first " + Arrays.deepToString(IntervalMerge.insert(new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5})));
        System.out.println("insert second " + Arrays.deepToString(IntervalMerge.insert(
                new int[][] {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[] {4, 8})));
        System.out.println("depth lesson " + IntervalMerge.maxDepth(lesson) + " nested " + IntervalMerge.maxDepth(nested));

        Random random = new Random(2203);
        int agree = 0;
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            if (Arrays.deepEquals(IntervalMerge.merge(cases), IntervalMerge.mergeByRepair(cases))
                    && IntervalMerge.coveredPoints(cases) == IntervalMerge.coveredPointsByMarking(cases)) {
                agree++;
            }
        }
        System.out.println("two hundred cases agree " + agree);

        Q729 first = new Q729();
        System.out.println("q729 first " + first.book(10, 20) + " second " + first.book(15, 25)
                + " third " + first.book(20, 30) + " pieces " + first.merged().length);

        Q731 second = new Q731();
        System.out.println("q731 first " + second.book(10, 20) + " second " + second.book(50, 60)
                + " third " + second.book(10, 40) + " fourth " + second.book(5, 15) + " fifth "
                + second.book(5, 10) + " sixth " + second.book(25, 55) + " doubles " + second.doubles());
    }

    private static int[][] randomCases(Random random) {
        int count = 1 + random.nextInt(6);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(12);
            int length = random.nextInt(4);
            cases[i] = new int[] {start, start + length};
        }
        return cases;
    }
}
