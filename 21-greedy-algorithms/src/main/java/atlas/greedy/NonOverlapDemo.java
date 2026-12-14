package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the non-overlapping-intervals row's ledger records. */
public final class NonOverlapDemo {

    private NonOverlapDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        System.out.println("lesson erase " + NonOverlap.erase(lesson) + " start " + NonOverlap.eraseByStart(lesson)
                + " brute " + NonOverlap.brute(lesson) + " keep " + NonOverlap.keep(lesson));

        int[][] same = {{1, 2}, {1, 2}, {1, 2}};
        System.out.println("three copies erase " + NonOverlap.erase(same) + " start " + NonOverlap.eraseByStart(same)
                + " brute " + NonOverlap.brute(same));

        int[][] touching = {{1, 2}, {2, 3}};
        System.out.println("touching erase " + NonOverlap.erase(touching) + " start "
                + NonOverlap.eraseByStart(touching) + " brute " + NonOverlap.brute(touching));

        int[][] nested = {{1, 10}, {2, 3}, {4, 5}, {6, 7}};
        System.out.println("nested erase " + NonOverlap.erase(nested) + " start " + NonOverlap.eraseByStart(nested)
                + " brute " + NonOverlap.brute(nested));

        int[][] one = {{5, 9}};
        System.out.println("one interval erase " + NonOverlap.erase(one) + " keep " + NonOverlap.keep(one));

        Random random = new Random(2115);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(7) + 2;
            int[][] intervals = new int[size][2];
            for (int i = 0; i < size; i++) {
                int start = random.nextInt(20);
                intervals[i][0] = start;
                intervals[i][1] = start + random.nextInt(6) + 1;
            }
            if (NonOverlap.brute(intervals) == NonOverlap.erase(intervals)
                    && NonOverlap.eraseByStart(intervals) == NonOverlap.erase(intervals)) {
                agreed++;
            }
        }
        System.out.println("two hundred sets agree " + agreed);

        int[][] hundred = new int[100][2];
        int cursor = 0;
        for (int i = 0; i < 100; i++) {
            cursor += random.nextInt(3) + 1;
            hundred[i][0] = cursor;
            hundred[i][1] = cursor + random.nextInt(4) + 1;
        }
        System.out.println("a hundred intervals erase " + NonOverlap.erase(hundred) + " start "
                + NonOverlap.eraseByStart(hundred));

        System.out.println("covered 1,4 3,6 2,8 " + Q1288.removeCoveredIntervals(new int[][] {{1, 4}, {3, 6}, {2, 8}})
                + " brute " + Q1288.brute(new int[][] {{1, 4}, {3, 6}, {2, 8}}));
        System.out.println("covered 1,4 2,3 " + Q1288.removeCoveredIntervals(new int[][] {{1, 4}, {2, 3}})
                + " brute " + Q1288.brute(new int[][] {{1, 4}, {2, 3}}));

        System.out.println("points 1,3 3,7 8,9 " + Q757.intersectionSizeTwo(new int[][] {{1, 3}, {3, 7}, {8, 9}})
                + " brute " + Q757.brute(new int[][] {{1, 3}, {3, 7}, {8, 9}}));
        System.out.println("points 1,3 1,4 2,5 3,5 " + Q757.intersectionSizeTwo(new int[][] {{1, 3}, {1, 4}, {2, 5}, {3, 5}})
                + " brute " + Q757.brute(new int[][] {{1, 3}, {1, 4}, {2, 5}, {3, 5}}));

        System.out.println("sorted lesson " + Arrays.deepToString(NonOverlap.byEnd(lesson)));
    }
}
