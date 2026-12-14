package atlas.intervals;

import java.util.Arrays;

/**
 * Counts how many events are running at once, and reads the busiest moment and the first moment a count is reached.
 *
 * <p>Every event contributes two boundary events: one that adds it at its start and one that takes it away at its end.
 * Sorted by time with the closings first, one pass keeps a running count, and the largest count is how many run at
 * once. The intervals are half-open, so an event that ends at a moment is over before another begins then.</p>
 *
 * <p>The same pass answers the busiest moment, the first moment a target count is reached, and the count at any one
 * moment, which is why the row keeps one reading and reads four answers off it.</p>
 */
public final class ConcurrentEvents {

    private ConcurrentEvents() {
    }

    /** How many events run at once at the busiest moment. */
    public static int maxConcurrent(int[][] events) {
        int best = 0;
        int running = 0;
        for (int[] event : boundaryEvents(events)) {
            running += event[1];
            best = Math.max(best, running);
        }
        return best;
    }

    /** The earliest moment at which the most events run at once. */
    public static int maxConcurrentMoment(int[][] events) {
        int best = 0;
        int running = 0;
        int moment = 0;
        for (int[] event : boundaryEvents(events)) {
            running += event[1];
            if (running > best) {
                best = running;
                moment = event[0];
            }
        }
        return moment;
    }

    /** How many events run at one moment. */
    public static int countAt(int[][] events, int moment) {
        int running = 0;
        for (int[] event : boundaryEvents(events)) {
            if (event[0] > moment) {
                break;
            }
            running += event[1];
        }
        return running;
    }

    /** The earliest moment at which at least the target number run at once, or minus one when it never happens. */
    public static int firstMomentReaching(int[][] events, int target) {
        int running = 0;
        for (int[] event : boundaryEvents(events)) {
            running += event[1];
            if (running >= target) {
                return event[0];
            }
        }
        return -1;
    }

    /** The number of events running at each instant from the first start up to the last end. */
    public static int[] countsPerInstant(int[][] events) {
        if (events.length == 0) {
            return new int[0];
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int[] event : events) {
            low = Math.min(low, event[0]);
            high = Math.max(high, event[1]);
        }
        int[] counts = new int[high - low + 1];
        int running = 0;
        int at = low;
        for (int[] event : boundaryEvents(events)) {
            while (at < event[0]) {
                counts[at - low] = running;
                at++;
            }
            running += event[1];
        }
        while (at <= high) {
            counts[at - low] = running;
            at++;
        }
        return counts;
    }

    private static int[][] boundaryEvents(int[][] events) {
        int[][] points = new int[events.length * 2][];
        for (int i = 0; i < events.length; i++) {
            points[2 * i] = new int[] {events[i][0], 1};
            points[2 * i + 1] = new int[] {events[i][1], -1};
        }
        Arrays.sort(points, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        return points;
    }
}
