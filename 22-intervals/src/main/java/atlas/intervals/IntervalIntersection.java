package atlas.intervals;

import java.util.ArrayList;
import java.util.List;

/**
 * Walks two sorted lists of intervals with one pointer each and reads what they share.
 *
 * <p>Two intervals share a stretch when the later start is no later than the earlier end, and that stretch runs from
 * the later start to the earlier end. The walk is what makes the pairings cheap: the interval that ends first cannot
 * meet anything later in the other list, because every later interval there starts after this one ends, so its pointer
 * is the one that moves.</p>
 *
 * <p>The same walk counts the shared stretches and sums their length, which is why one reading answers the list, the
 * count and the total.</p>
 */
public final class IntervalIntersection {

    private IntervalIntersection() {
    }

    /** The stretches two sorted lists of closed intervals share, in order. */
    public static List<int[]> intersect(int[][] first, int[][] second) {
        List<int[]> shared = new ArrayList<>();
        int left = 0;
        int right = 0;
        while (left < first.length && right < second.length) {
            int start = Math.max(first[left][0], second[right][0]);
            int end = Math.min(first[left][1], second[right][1]);
            if (start <= end) {
                shared.add(new int[] {start, end});
            }
            if (first[left][1] < second[right][1]) {
                left++;
            } else {
                right++;
            }
        }
        return shared;
    }

    /** How many stretches the two lists share. */
    public static int intersectCount(int[][] first, int[][] second) {
        return intersect(first, second).size();
    }

    /** The total length of the stretches the two lists share. */
    public static int coveredLength(int[][] first, int[][] second) {
        int total = 0;
        for (int[] stretch : intersect(first, second)) {
            total += stretch[1] - stretch[0];
        }
        return total;
    }

    /** The stretches they share when intervals that only touch at a point do not count. */
    public static List<int[]> intersectHalfOpen(int[][] first, int[][] second) {
        List<int[]> shared = new ArrayList<>();
        int left = 0;
        int right = 0;
        while (left < first.length && right < second.length) {
            int start = Math.max(first[left][0], second[right][0]);
            int end = Math.min(first[left][1], second[right][1]);
            if (start < end) {
                shared.add(new int[] {start, end});
            }
            if (first[left][1] < second[right][1]) {
                left++;
            } else {
                right++;
            }
        }
        return shared;
    }

    /** The first stretch the two lists share, or an empty list when they share none. */
    public static int[] firstShared(int[][] first, int[][] second) {
        List<int[]> shared = intersect(first, second);
        return shared.isEmpty() ? new int[0] : shared.get(0);
    }
}
