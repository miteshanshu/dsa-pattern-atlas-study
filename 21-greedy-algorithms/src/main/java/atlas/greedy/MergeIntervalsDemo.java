package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the insert and merge row's ledger records. */
public final class MergeIntervalsDemo {

    private MergeIntervalsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println("lesson " + show(MergeIntervals.merge(lesson)) + " brute " + show(MergeIntervals.brute(lesson)));

        int[][] touching = {{1, 2}, {2, 3}};
        System.out.println("touching " + show(MergeIntervals.merge(touching)) + " brute " + show(MergeIntervals.brute(touching)));

        int[][] nested = {{1, 4}, {2, 3}};
        System.out.println("nested " + show(MergeIntervals.merge(nested)) + " brute " + show(MergeIntervals.brute(nested)));

        int[][] apart = {{1, 2}, {5, 6}};
        System.out.println("apart " + show(MergeIntervals.merge(apart)) + " brute " + show(MergeIntervals.brute(apart)));

        int[][] one = {{4, 9}};
        System.out.println("one " + show(MergeIntervals.merge(one)) + " brute " + show(MergeIntervals.brute(one)));

        Random random = new Random(2116);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(7) + 1;
            int[][] intervals = new int[size][2];
            for (int i = 0; i < size; i++) {
                int start = random.nextInt(18);
                intervals[i][0] = start;
                intervals[i][1] = start + random.nextInt(5) + 1;
            }
            if (show(MergeIntervals.merge(intervals)).equals(show(MergeIntervals.brute(intervals)))) {
                agreed++;
            }
        }
        System.out.println("two hundred sets agree " + agreed);

        int[][] hundred = new int[100][2];
        int cursor = 0;
        for (int i = 0; i < 100; i++) {
            cursor += random.nextInt(4);
            hundred[i][0] = cursor;
            hundred[i][1] = cursor + random.nextInt(3) + 1;
        }
        System.out.println("a hundred intervals merge to " + MergeIntervals.merge(hundred).length);

        int[][] sorted = {{1, 3}, {6, 9}};
        System.out.println("insert 2,5 " + show(MergeIntervals.insert(sorted, new int[] {2, 5})) + " merge "
                + show(MergeIntervals.insertByMerge(sorted, new int[] {2, 5})));
        System.out.println("insert 4,8 " + show(MergeIntervals.insert(sorted, new int[] {4, 8})) + " merge "
                + show(MergeIntervals.insertByMerge(sorted, new int[] {4, 8})));

        System.out.println("q56 lesson " + show(Q56.merge(lesson)) + " brute " + show(Q56.brute(lesson)));
        System.out.println("q57 first " + show(Q57.insert(new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5}))
                + " second " + show(Q57.insert(new int[][] {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[] {4, 8})));
    }

    private static String show(int[][] intervals) {
        StringBuilder text = new StringBuilder("[");
        for (int i = 0; i < intervals.length; i++) {
            if (i > 0) {
                text.append(", ");
            }
            text.append("[").append(intervals[i][0]).append(", ").append(intervals[i][1]).append("]");
        }
        return text.append("]").toString();
    }
}
