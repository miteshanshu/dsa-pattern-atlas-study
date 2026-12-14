package atlas.intervals;

/**
 * Range updates: many inclusive range updates, then one read of every value.
 *
 * <p>An update adds its delta where it starts and takes it away just past where it stops, so the
 * marks array records it in two cells. One prefix walk over the marks then recovers every value,
 * because the running total at a position has collected the start of exactly the updates that
 * cover it.
 */
public final class RangeUpdates {

    private RangeUpdates() {
    }

    /** The values after every inclusive update {@code [left, right, delta]}. */
    public static long[] applyUpdates(int n, int[][] updates) {
        long[] marks = new long[n + 1];
        for (int[] update : updates) {
            marks[update[0]] += update[2];
            marks[update[1] + 1] -= update[2];
        }
        long[] values = new long[n];
        long running = 0;
        for (int i = 0; i < n; i++) {
            running += marks[i];
            values[i] = running;
        }
        return values;
    }

    /** How many of the ranges cover each position. */
    public static int[] coverage(int n, int[][] ranges) {
        long[] values = applyUpdates(n, unitUpdates(ranges));
        int[] counts = new int[n];
        for (int i = 0; i < n; i++) {
            counts[i] = (int) values[i];
        }
        return counts;
    }

    /** The largest coverage any position reaches. */
    public static int maxCoverage(int n, int[][] ranges) {
        int best = 0;
        for (int count : coverage(n, ranges)) {
            best = Math.max(best, count);
        }
        return best;
    }

    /** The first position covered by at least this many ranges, or -1 when none is. */
    public static int firstCoveredBy(int n, int[][] ranges, int target) {
        int[] counts = coverage(n, ranges);
        for (int i = 0; i < n; i++) {
            if (counts[i] >= target) {
                return i;
            }
        }
        return -1;
    }

    private static int[][] unitUpdates(int[][] ranges) {
        int[][] updates = new int[ranges.length][];
        for (int i = 0; i < ranges.length; i++) {
            updates[i] = new int[] {ranges[i][0], ranges[i][1], 1};
        }
        return updates;
    }
}
