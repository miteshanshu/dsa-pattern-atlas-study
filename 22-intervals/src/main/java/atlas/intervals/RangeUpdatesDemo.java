package atlas.intervals;

import java.util.Arrays;

/**
 * Prints what {@link RangeUpdates} answers on the row's cases, so every number the pages quote
 * comes from the run rather than from arithmetic done by hand.
 */
public final class RangeUpdatesDemo {

    private RangeUpdatesDemo() {
    }

    private static void show(String name, int n, int[][] updates) {
        System.out.println(name + " values " + Arrays.toString(RangeUpdates.applyUpdates(n, updates)));
    }

    /** Run the demo. */
    public static void main(String[] args) {
        show("lesson", 5, new int[][] {{1, 3, 2}, {2, 4, 3}, {0, 2, 1}});
        show("single", 3, new int[][] {{0, 2, 5}});
        show("none", 4, new int[][] {});
        show("edge", 2, new int[][] {{1, 1, 7}});
        show("negative", 4, new int[][] {{0, 1, -3}, {2, 3, 4}});
        int[][] ranges = {{0, 2}, {1, 3}, {2, 4}};
        System.out.println("coverage " + Arrays.toString(RangeUpdates.coverage(5, ranges))
                + " max " + RangeUpdates.maxCoverage(5, ranges)
                + " firstTwo " + RangeUpdates.firstCoveredBy(5, ranges, 2)
                + " firstFour " + RangeUpdates.firstCoveredBy(5, ranges, 4));
        System.out.println("q1674 " + Q1674.minMoves(new int[] {1, 2, 4, 3}, 4)
                + " then " + Q1674.minMoves(new int[] {1, 2, 2, 1}, 2));
        System.out.println("q995 " + Q995.minKBitFlips(new int[] {0, 1, 0}, 1)
                + " then " + Q995.minKBitFlips(new int[] {1, 1, 0}, 2)
                + " then " + Q995.minKBitFlips(new int[] {0, 0, 0, 1, 0, 1, 1, 0}, 3));
    }
}
