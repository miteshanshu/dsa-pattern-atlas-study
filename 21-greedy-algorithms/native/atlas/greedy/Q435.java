package atlas.greedy;

import java.util.Arrays;

/** LeetCode 435. Non-overlapping Intervals. */
public final class Q435 {

    private Q435() {
    }

    /**
     * Returns the fewest intervals to remove so the rest do not overlap.
     *
     * @param intervals pairs of a start and an end, where intervals that only touch do not overlap
     * @return the number of intervals to remove
     */
    public static int eraseOverlapIntervals(int[][] intervals) {
        int[][] byEnd = intervals.clone();
        Arrays.sort(byEnd, (one, other) -> Integer.compare(one[1], other[1]));
        long lastEnd = Long.MIN_VALUE;
        int kept = 0;
        for (int[] interval : byEnd) {
            if (interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return intervals.length - kept;
    }
}
