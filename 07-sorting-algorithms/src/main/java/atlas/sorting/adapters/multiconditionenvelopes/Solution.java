package atlas.sorting.adapters.multiconditionenvelopes;

import java.util.Arrays;
import java.util.Comparator;

public class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        int[][] sorted = new int[envelopes.length][2];
        for (int i = 0; i < envelopes.length; i++) {
            sorted[i][0] = envelopes[i][0];
            sorted[i][1] = envelopes[i][1];
        }
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0])
                .thenComparing((a, b) -> Integer.compare(b[1], a[1])));
        int[] tails = new int[sorted.length];
        int length = 0;
        for (int[] envelope : sorted) {
            int height = envelope[1], lo = 0, hi = length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < height) lo = mid + 1;
                else hi = mid;
            }
            tails[lo] = height;
            if (lo == length) length++;
        }
        return length;
    }
}
