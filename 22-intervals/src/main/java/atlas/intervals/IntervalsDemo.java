package atlas.intervals;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the interval-representation row's ledger records. */
public final class IntervalsDemo {

    private IntervalsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 3}, {2, 6}, {8, 10}};
        System.out.println("lesson union " + IntervalPairs.unionLength(lesson) + " marking "
                + IntervalPairs.unionLengthByMarking(lesson) + " free "
                + IntervalPairs.freeDays(10, lesson));

        int[] one = {1, 3};
        int[] two = {2, 6};
        System.out.println("overlap " + IntervalPairs.overlaps(one, two) + " shared "
                + IntervalPairs.sharedLength(one, two) + " contains " + IntervalPairs.contains(one, two));

        int[] touching = {6, 8};
        int[] apart = {7, 9};
        System.out.println("touching " + IntervalPairs.overlaps(two, touching) + " apart "
                + IntervalPairs.overlaps(two, apart) + " shared apart " + IntervalPairs.sharedLength(two, apart));

        int[][] nested = {{1, 10}, {2, 4}, {5, 6}};
        System.out.println("nested union " + IntervalPairs.unionLength(nested) + " marking "
                + IntervalPairs.unionLengthByMarking(nested));

        int[][] none = {};
        System.out.println("no intervals union " + IntervalPairs.unionLength(none) + " free "
                + IntervalPairs.freeDays(7, none));

        Random random = new Random(2201);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(4);
            int[][] made = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(12);
                int end = start + random.nextInt(5);
                made[i] = new int[] {start, end};
            }
            if (IntervalPairs.unionLength(made) == IntervalPairs.unionLengthByMarking(made)) {
                agreed++;
            }
        }
        System.out.println("two hundred cases agree " + agreed);

        System.out.println("q3169 first " + Q3169.countDays(10, new int[][] {{5, 7}, {1, 3}, {9, 10}}) + " brute "
                + Q3169.brute(10, new int[][] {{5, 7}, {1, 3}, {9, 10}}));
        System.out.println("q3169 second " + Q3169.countDays(5, new int[][] {{2, 4}, {1, 3}}) + " brute "
                + Q3169.brute(5, new int[][] {{2, 4}, {1, 3}}));
        System.out.println("q3169 third " + Q3169.countDays(6, new int[][] {{1, 6}}) + " brute "
                + Q3169.brute(6, new int[][] {{1, 6}}));

        System.out.println("q2446 first "
                + Q2446.haveConflict(new String[] {"01:15", "02:00"}, new String[] {"02:00", "03:00"}) + " brute "
                + Q2446.brute(new String[] {"01:15", "02:00"}, new String[] {"02:00", "03:00"}));
        System.out.println("q2446 second "
                + Q2446.haveConflict(new String[] {"01:00", "02:00"}, new String[] {"01:20", "03:00"}) + " brute "
                + Q2446.brute(new String[] {"01:00", "02:00"}, new String[] {"01:20", "03:00"}));
        System.out.println("q2446 third "
                + Q2446.haveConflict(new String[] {"10:00", "11:00"}, new String[] {"14:00", "15:00"}) + " brute "
                + Q2446.brute(new String[] {"10:00", "11:00"}, new String[] {"14:00", "15:00"}));
        System.out.println("q2446 minutes " + Q2446.minutes("09:45"));
    }
}
