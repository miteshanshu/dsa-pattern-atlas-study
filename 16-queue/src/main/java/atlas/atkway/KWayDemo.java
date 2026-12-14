package atlas.atkway;

import java.util.Arrays;

/** The lesson's four runs, the oracle beside them and the official examples of both problems. */
public final class KWayDemo {

    private KWayDemo() {
    }

    public static void main(String[] args) {
        SortedRun[] runs = {
            new SortedRun(new int[] {1, 4, 7}),
            new SortedRun(new int[] {2, 5, 8}),
            new SortedRun(new int[] {3, 6, 9}),
            new SortedRun(new int[] {0, 10}),
        };
        MergeStats stats = new MergeStats();
        int[] merged = KWayMerge.merge(runs, stats);
        System.out.println("lesson: four runs of three, three, three and two numbers");
        System.out.println("merged " + Arrays.toString(merged));
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + Arrays.equals(MergeOracle.merge(fresh()), merged));
        System.out.println("1985 first -> " + Q1985.kthLargestNumber(new String[] {"3", "6", "7", "10"}, 4));
        System.out.println("1985 second -> " + Q1985.kthLargestNumber(new String[] {"2", "21", "12", "1"}, 3));
        System.out.println("1985 third -> " + Q1985.kthLargestNumber(new String[] {"0", "0"}, 2));
        System.out.println("1705 first -> " + Q1705.eatenApples(new int[] {1, 2, 3, 5, 2}, new int[] {3, 2, 1, 4, 2}));
        System.out.println("1705 second -> " + Q1705.eatenApples(new int[] {3, 0, 0, 0, 0, 2}, new int[] {3, 0, 0, 0, 0, 2}));
    }

    private static SortedRun[] fresh() {
        return new SortedRun[] {
            new SortedRun(new int[] {1, 4, 7}),
            new SortedRun(new int[] {2, 5, 8}),
            new SortedRun(new int[] {3, 6, 9}),
            new SortedRun(new int[] {0, 10}),
        };
    }
}
