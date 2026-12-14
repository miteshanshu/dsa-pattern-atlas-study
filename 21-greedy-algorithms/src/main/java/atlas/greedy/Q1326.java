package atlas.greedy;

/**
 * Finds the fewest taps that water a whole garden, where a tap at i waters the closed interval around i.
 *
 * <p>Each tap becomes the furthest right end reachable from every position it can water, and then the reading walks
 * the garden one reach at a time: from the position reached so far, open the tap that extends the covered prefix
 * furthest, and count one. If no tap reaches past the covered prefix the garden cannot be watered at all.</p>
 *
 * <p>The search over every set of taps is the check.</p>
 */
public final class Q1326 {

    private Q1326() {
    }

    /** The fewest taps that water every point from 0 to n, or minus one when no set does. */
    public static int minTaps(int n, int[] ranges) {
        int[] reach = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            int left = Math.max(0, i - ranges[i]);
            int right = Math.min(n, i + ranges[i]);
            reach[left] = Math.max(reach[left], right);
        }
        int taps = 0;
        int covered = 0;
        int furthest = 0;
        int next = 0;
        while (covered < n) {
            taps++;
            int best = furthest;
            while (next <= covered && next <= n) {
                best = Math.max(best, reach[next]);
                next++;
            }
            if (best <= covered) {
                return -1;
            }
            furthest = best;
            covered = best;
        }
        return taps;
    }

    /** The same answer by trying every set of taps, smallest first. */
    public static int brute(int n, int[] ranges) {
        int count = ranges.length;
        for (int size = 0; size <= count; size++) {
            for (int mask = 0; mask < (1 << count); mask++) {
                if (Integer.bitCount(mask) != size) {
                    continue;
                }
                if (waters(n, ranges, mask)) {
                    return size;
                }
            }
        }
        return -1;
    }

    private static boolean waters(int n, int[] ranges, int mask) {
        int[][] spans = new int[ranges.length][2];
        int count = 0;
        for (int i = 0; i < ranges.length; i++) {
            if ((mask & (1 << i)) == 0) {
                continue;
            }
            spans[count++] = new int[] {Math.max(0, i - ranges[i]), Math.min(n, i + ranges[i])};
        }
        int[][] chosen = new int[count][];
        for (int i = 0; i < count; i++) {
            chosen[i] = spans[i];
        }
        java.util.Arrays.sort(chosen, (a, b) -> Integer.compare(a[0], b[0]));
        int covered = 0;
        for (int[] span : chosen) {
            if (span[0] > covered) {
                return false;
            }
            covered = Math.max(covered, span[1]);
            if (covered >= n) {
                return true;
            }
        }
        return covered >= n;
    }
}
