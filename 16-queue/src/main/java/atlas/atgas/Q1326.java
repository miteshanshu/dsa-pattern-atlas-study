package atlas.atgas;

/** 1326. Minimum Number of Taps to Open to Water a Garden. */
public final class Q1326 {

    private Q1326() {
    }

    /** The fewest taps that water the whole garden, or -1 when no choice does. */
    public static int minTaps(int n, int[] ranges) {
        if (ranges == null || ranges.length != n + 1) {
            throw new IllegalArgumentException("a garden of n needs n + 1 taps");
        }
        if (n < 1) {
            throw new IllegalArgumentException("a garden is at least one unit long");
        }
        for (int range : ranges) {
            if (range < 0) {
                throw new IllegalArgumentException("a range is zero or more");
            }
        }
        int[] reach = new int[n + 1];
        for (int tap = 0; tap <= n; tap++) {
            int left = Math.max(0, tap - ranges[tap]);
            int right = Math.min(n, tap + ranges[tap]);
            reach[left] = Math.max(reach[left], right);
        }
        int taps = 0;
        int covered = 0;
        int farthest = 0;
        while (covered < n) {
            int next = farthest;
            for (int point = 0; point <= covered; point++) {
                next = Math.max(next, reach[point]);
            }
            if (next <= covered) {
                return -1;
            }
            taps++;
            farthest = next;
            covered = next;
        }
        return taps;
    }
}
