package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Employee free time: merge k schedules that are each sorted by start, then report the gaps
 * every schedule is free over.
 *
 * <p>Intervals are half-open, so an interval that ends where the next begins leaves no gap
 * between them.
 */
public final class EmployeeFreeTime {

    private EmployeeFreeTime() {
    }

    /** One schedule merged against itself: sorted by start, then touching or overlapping runs joined. */
    public static int[][] mergeOverlaps(int[][] intervals) {
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[0]));
        List<int[]> out = new ArrayList<>();
        for (int[] interval : sorted) {
            if (!out.isEmpty() && interval[0] <= out.get(out.size() - 1)[1]) {
                int[] last = out.get(out.size() - 1);
                last[1] = Math.max(last[1], interval[1]);
            } else {
                out.add(new int[] {interval[0], interval[1]});
            }
        }
        return out.toArray(new int[0][]);
    }

    /** The k-way merge of schedules that are each sorted by start, as one sorted list. */
    public static int[][] mergeSchedules(int[][][] schedules) {
        PriorityQueue<int[]> fronts = new PriorityQueue<>(
                (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        for (int s = 0; s < schedules.length; s++) {
            if (schedules[s].length > 0) {
                fronts.add(new int[] {schedules[s][0][0], schedules[s][0][1], s, 0});
            }
        }
        List<int[]> out = new ArrayList<>();
        while (!fronts.isEmpty()) {
            int[] front = fronts.poll();
            out.add(new int[] {front[0], front[1]});
            int next = front[3] + 1;
            if (next < schedules[front[2]].length) {
                fronts.add(new int[] {schedules[front[2]][next][0], schedules[front[2]][next][1], front[2], next});
            }
        }
        return out.toArray(new int[0][]);
    }

    /** The gaps every schedule is free over, in order. */
    public static int[][] freeTime(int[][][] schedules) {
        int[][] merged = mergeSchedules(schedules);
        List<int[]> out = new ArrayList<>();
        int end = merged.length == 0 ? 0 : merged[0][1];
        for (int i = 1; i < merged.length; i++) {
            if (merged[i][0] > end) {
                out.add(new int[] {end, merged[i][0]});
            }
            end = Math.max(end, merged[i][1]);
        }
        return out.toArray(new int[0][]);
    }

    /** The total length of the shared free time. */
    public static int freeTimeLength(int[][][] schedules) {
        int total = 0;
        for (int[] gap : freeTime(schedules)) {
            total += gap[1] - gap[0];
        }
        return total;
    }

    /** How many of the schedules are busy at a moment. */
    public static int busyAt(int[][][] schedules, int moment) {
        int busy = 0;
        for (int[][] schedule : schedules) {
            for (int[] interval : schedule) {
                if (interval[0] <= moment && moment < interval[1]) {
                    busy++;
                    break;
                }
            }
        }
        return busy;
    }
}
