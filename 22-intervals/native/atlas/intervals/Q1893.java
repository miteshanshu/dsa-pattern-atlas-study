package atlas.intervals;

/**
 * LeetCode 1893 Check if All the Integers in a Range Are Covered: whether every value in a range
 * is covered by at least one of the given ranges.
 *
 * <p>A difference array marks where coverage starts and stops, and one prefix walk over the range
 * says whether any position is left uncovered.
 */
public final class Q1893 {

    private Q1893() {
    }

    /** Whether every value from left to right is inside at least one of the ranges. */
    public static boolean isCovered(int[][] ranges, int left, int right) {
        int[] marks = new int[right + 2];
        for (int[] range : ranges) {
            int start = Math.max(range[0], left);
            int end = Math.min(range[1], right);
            if (start <= end) {
                marks[start] += 1;
                marks[end + 1] -= 1;
            }
        }
        int running = 0;
        for (int day = left; day <= right; day++) {
            running += marks[day];
            if (running <= 0) {
                return false;
            }
        }
        return true;
    }
}
