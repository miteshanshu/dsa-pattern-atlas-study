package atlas.intervals;

import java.util.List;
import java.util.Random;

/** Prints the cases the interval-intersection row's ledger records. */
public final class IntervalIntersectionDemo {

    private IntervalIntersectionDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lessonFirst = {{0, 2}, {5, 10}, {13, 23}, {24, 25}};
        int[][] lessonSecond = {{1, 5}, {8, 12}, {15, 24}, {25, 26}};
        show("lesson", lessonFirst, lessonSecond);

        show("apart", new int[][] {{1, 2}}, new int[][] {{3, 4}});
        show("touching", new int[][] {{1, 5}}, new int[][] {{5, 8}});
        show("nested", new int[][] {{1, 10}}, new int[][] {{2, 3}, {4, 5}});
        show("empty", new int[0][], new int[][] {{1, 2}});

        System.out.println("q15 first " + Q15.threeSum(new int[] {-1, 0, 1, 2, -1, -4}));
        System.out.println("q15 second " + Q15.threeSum(new int[] {0, 1, 1}));
        System.out.println("q15 third " + Q15.threeSum(new int[] {0, 0, 0}));
        System.out.println("q392 first " + Q392.isSubsequence("abc", "ahbgdc"));
        System.out.println("q392 second " + Q392.isSubsequence("axc", "ahbgdc"));

        Random random = new Random(2209);
        int agree = 0;
        for (int i = 0; i < 200; i++) {
            int[][] first = randomIntervals(random);
            int[][] second = randomIntervals(random);
            if (sameStretches(IntervalIntersection.intersect(first, second), bruteForce(first, second))) {
                agree++;
            }
        }
        System.out.println("two hundred cases agree " + agree);
    }

    private static void show(String name, int[][] first, int[][] second) {
        List<int[]> shared = IntervalIntersection.intersect(first, second);
        System.out.println(name + " shared " + render(shared)
                + " count " + IntervalIntersection.intersectCount(first, second)
                + " length " + IntervalIntersection.coveredLength(first, second)
                + " halfOpen " + IntervalIntersection.intersectHalfOpen(first, second).size());
    }

    private static String render(List<int[]> stretches) {
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < stretches.size(); i++) {
            if (i > 0) {
                out.append(", ");
            }
            out.append('[').append(stretches.get(i)[0]).append(',').append(stretches.get(i)[1]).append(']');
        }
        return out.append(']').toString();
    }

    private static boolean sameStretches(List<int[]> one, List<int[]> other) {
        if (one.size() != other.size()) {
            return false;
        }
        for (int i = 0; i < one.size(); i++) {
            if (one.get(i)[0] != other.get(i)[0] || one.get(i)[1] != other.get(i)[1]) {
                return false;
            }
        }
        return true;
    }

    private static List<int[]> bruteForce(int[][] first, int[][] second) {
        List<int[]> shared = new java.util.ArrayList<>();
        for (int[] a : first) {
            for (int[] b : second) {
                int start = Math.max(a[0], b[0]);
                int end = Math.min(a[1], b[1]);
                if (start <= end) {
                    shared.add(new int[] {start, end});
                }
            }
        }
        shared.sort((x, y) -> x[0] != y[0] ? Integer.compare(x[0], y[0]) : Integer.compare(x[1], y[1]));
        return shared;
    }

    private static int[][] randomIntervals(Random random) {
        int count = 1 + random.nextInt(3);
        int[][] intervals = new int[count][];
        int start = random.nextInt(6);
        for (int i = 0; i < count; i++) {
            int end = start + random.nextInt(3);
            intervals[i] = new int[] {start, end};
            start = end + 1 + random.nextInt(3);
        }
        return intervals;
    }
}
