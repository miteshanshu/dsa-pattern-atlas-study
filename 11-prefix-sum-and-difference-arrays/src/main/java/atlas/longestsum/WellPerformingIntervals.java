package atlas.longestsum;

import java.util.Arrays;

/** Standalone solution: a +1/-1 walk with the earliest index of each prefix value, kept in an offset array. */
public final class WellPerformingIntervals {
    public int longestWPI(int[] hours) {
        int n = hours.length, off = n + 1;
        int[] first = new int[2 * n + 3];
        Arrays.fill(first, -1);
        first[off] = 0;
        int prefix = 0, best = 0;
        for (int i = 1; i <= n; i++) {
            prefix += hours[i - 1] > 8 ? 1 : -1;
            if (prefix > 0) {
                best = i;
            } else if (first[prefix - 1 + off] >= 0) {
                best = Math.max(best, i - first[prefix - 1 + off]);
            }
            if (first[prefix + off] < 0) first[prefix + off] = i;
        }
        return best;
    }
}
