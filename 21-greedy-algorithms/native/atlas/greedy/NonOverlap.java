package atlas.greedy;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Removes the fewest intervals so that the ones left do not overlap, by sorting on the right end.
 *
 * <p>Two intervals overlap when one starts before the other ends, and touching intervals such as [1, 2] and
 * [2, 3] do not overlap, so a kept interval may start exactly where the last one ended. Sorting on the right
 * end and keeping an interval whenever it starts at or after the last kept end is exact: among all intervals
 * that start at or after the current point, the one that ends first leaves the most room, so no other choice
 * can keep more.</p>
 *
 * <p>The row reads it two ways. Keeping the earliest ending interval is the reading that counts removals.
 * Sorting on the left end and pulling the current right end in whenever the next interval overlaps is the
 * same count read from the other side, and the two agree on every case.</p>
 */
public final class NonOverlap {

    private NonOverlap() {
    }

    /** The fewest intervals to remove, by keeping the interval that ends first each time. */
    public static int erase(int[][] intervals) {
        int[][] sorted = byEnd(intervals);
        int kept = 0;
        int lastEnd = 0;
        for (int[] interval : sorted) {
            if (kept == 0 || interval[0] >= lastEnd) {
                kept++;
                lastEnd = interval[1];
            }
        }
        return intervals.length - kept;
    }

    /** The most intervals that can be kept, which is the same count read the other way round. */
    public static int keep(int[][] intervals) {
        return intervals.length - erase(intervals);
    }

    /** The same count by sorting on the left end and pulling the right end in when the next interval overlaps. */
    public static int eraseByStart(int[][] intervals) {
        int[][] sorted = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> a[1]));
        int removed = 0;
        boolean started = false;
        int currentEnd = 0;
        for (int[] interval : sorted) {
            if (started && interval[0] < currentEnd) {
                removed++;
                currentEnd = Math.min(currentEnd, interval[1]);
            } else {
                currentEnd = interval[1];
                started = true;
            }
        }
        return removed;
    }

    /** The fewest removals by trying every subset. Only for small inputs. */
    public static int brute(int[][] intervals) {
        int n = intervals.length;
        int best = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            int count = Integer.bitCount(mask);
            if (count <= best) {
                continue;
            }
            if (clear(intervals, mask)) {
                best = count;
            }
        }
        return n - best;
    }

    private static boolean clear(int[][] intervals, int mask) {
        int[][] chosen = new int[Integer.bitCount(mask)][];
        int kept = 0;
        for (int i = 0; i < intervals.length; i++) {
            if ((mask & (1 << i)) != 0) {
                chosen[kept++] = intervals[i];
            }
        }
        int[][] sorted = byEnd(chosen);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] < sorted[i - 1][1]) {
                return false;
            }
        }
        return true;
    }

    static int[][] byEnd(int[][] intervals) {
        int[][] sorted = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[1]).thenComparingInt(a -> a[0]));
        return sorted;
    }
}
