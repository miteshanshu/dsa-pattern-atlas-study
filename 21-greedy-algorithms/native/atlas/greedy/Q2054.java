package atlas.greedy;

import java.util.Arrays;

/**
 * Picks at most two events that do not overlap so that the sum of their values is as large as possible.
 *
 * <p>Sorting by end time turns the problem into a prefix question. For every event, the best single event that
 * finishes strictly before it starts is already known, so the best pair ending at this event is its own value plus
 * that prefix best. A prefix maximum over the sorted ends answers the lookup in logarithmic time, and the answer
 * also covers taking only one event, since a pair is allowed to be a single event.</p>
 *
 * <p>The search over every single event and every pair is the check.</p>
 */
public final class Q2054 {

    private Q2054() {
    }

    /** The largest value of at most two events that do not overlap. */
    public static int maxTwoEvents(int[][] events) {
        int n = events.length;
        int[][] sorted = new int[n][];
        for (int i = 0; i < n; i++) {
            sorted[i] = new int[] {events[i][0], events[i][1], events[i][2]};
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[1], b[1]));
        int[] ends = new int[n];
        int[] bestUpTo = new int[n];
        for (int i = 0; i < n; i++) {
            ends[i] = sorted[i][1];
            bestUpTo[i] = Math.max(i == 0 ? 0 : bestUpTo[i - 1], sorted[i][2]);
        }
        int best = 0;
        for (int i = 0; i < n; i++) {
            int start = sorted[i][0];
            int value = sorted[i][2];
            best = Math.max(best, value);
            int j = lastEndBefore(ends, start);
            if (j >= 0) {
                best = Math.max(best, value + bestUpTo[j]);
            }
        }
        return best;
    }

    private static int lastEndBefore(int[] ends, int start) {
        int lo = 0;
        int hi = ends.length - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (ends[mid] < start) {
                found = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return found;
    }

    /** The same answer by trying every single event and every pair. */
    public static int brute(int[][] events) {
        int best = 0;
        for (int i = 0; i < events.length; i++) {
            best = Math.max(best, events[i][2]);
            for (int j = i + 1; j < events.length; j++) {
                if (events[i][1] < events[j][0] || events[j][1] < events[i][0]) {
                    best = Math.max(best, events[i][2] + events[j][2]);
                }
            }
        }
        return best;
    }
}
