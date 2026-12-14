package atlas.intervals;

import java.util.Arrays;

/**
 * Counts the days no meeting covers, after pairing the meeting starts with the meeting ends.
 *
 * <p>Meetings are closed intervals, so two meetings that share a day overlap on it and the shared day counts once.
 * Sorting the starts and the ends separately and pairing them by position walks the union without building it:
 * a run closes when the next start is past the current end, and the run's size is its end minus its start plus
 * one. The free days are the total days minus the size of the union.</p>
 *
 * <p>Marking every covered day is the check.</p>
 */
public final class Q3169 {

    private Q3169() {
    }

    /** The number of days with no meeting. */
    public static long countDays(int days, int[][] meetings) {
        int n = meetings.length;
        if (n == 0) {
            return days;
        }
        long[] starts = new long[n];
        long[] ends = new long[n];
        for (int i = 0; i < n; i++) {
            starts[i] = meetings[i][0];
            ends[i] = meetings[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        long covered = 0;
        long runStart = starts[0];
        for (int i = 0; i < n; i++) {
            boolean last = i == n - 1;
            if (last || starts[i + 1] > ends[i]) {
                covered += ends[i] - runStart + 1;
                if (!last) {
                    runStart = starts[i + 1];
                }
            }
        }
        return days - covered;
    }

    /** The same count, by marking every day a meeting covers. */
    public static long brute(int days, int[][] meetings) {
        boolean[] busy = new boolean[days + 1];
        for (int[] meeting : meetings) {
            for (int day = meeting[0]; day <= meeting[1]; day++) {
                busy[day] = true;
            }
        }
        long free = 0;
        for (int day = 1; day <= days; day++) {
            if (!busy[day]) {
                free++;
            }
        }
        return free;
    }
}
