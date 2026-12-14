package atlas.intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * LeetCode 354 Russian Doll Envelopes: the largest number of envelopes that fit one inside another.
 *
 * <p>Sorting by width ascending and height descending puts a wider envelope after a narrower one
 * and keeps equal widths from chaining, so the answer is the longest strictly increasing run of
 * heights, which patience sorting finds with a binary search per envelope.
 */
public final class Q354 {

    private Q354() {
    }

    /** The largest number of envelopes that can be nested. */
    public static int maxEnvelopes(int[][] envelopes) {
        int[][] sorted = new int[envelopes.length][];
        for (int i = 0; i < envelopes.length; i++) {
            sorted[i] = new int[] {envelopes[i][0], envelopes[i][1]};
        }
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> -a[1]));
        int[] tails = new int[sorted.length];
        int size = 0;
        for (int[] envelope : sorted) {
            int low = 0;
            int high = size;
            while (low < high) {
                int mid = (low + high) >>> 1;
                if (tails[mid] < envelope[1]) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            tails[low] = envelope[1];
            if (low == size) {
                size++;
            }
        }
        return size;
    }
}
