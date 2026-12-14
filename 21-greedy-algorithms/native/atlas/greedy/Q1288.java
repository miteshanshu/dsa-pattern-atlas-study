package atlas.greedy;

import java.util.Arrays;

/**
 * Counts the intervals that are not covered by another interval, sorting on the left end.
 *
 * <p>An interval is covered when another interval starts at or before it and ends at or after it. Sorting on
 * the left end ascending and, for equal left ends, on the right end descending puts every covering interval
 * before the one it covers, so a single scan with the largest right end seen so far counts the ones that
 * survive.</p>
 */
public final class Q1288 {

    private Q1288() {
    }

    /** How many intervals remain after removing the covered ones. */
    public static int removeCoveredIntervals(int[][] intervals) {
        int[][] sorted = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(sorted, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        int kept = 0;
        int maxEnd = 0;
        for (int[] interval : sorted) {
            if (kept == 0 || interval[1] > maxEnd) {
                kept++;
                maxEnd = interval[1];
            }
        }
        return kept;
    }

    /** The same count by testing every interval against every other. */
    public static int brute(int[][] intervals) {
        int kept = 0;
        for (int i = 0; i < intervals.length; i++) {
            boolean covered = false;
            for (int j = 0; j < intervals.length; j++) {
                if (i == j) {
                    continue;
                }
                boolean startsBefore = intervals[j][0] < intervals[i][0];
                boolean endsAfter = intervals[j][1] > intervals[i][1];
                if (intervals[j][0] <= intervals[i][0] && intervals[j][1] >= intervals[i][1]
                        && (startsBefore || endsAfter || j < i)) {
                    covered = true;
                    break;
                }
            }
            if (!covered) {
                kept++;
            }
        }
        return kept;
    }
}
