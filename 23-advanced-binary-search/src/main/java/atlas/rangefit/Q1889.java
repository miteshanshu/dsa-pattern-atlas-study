package atlas.rangefit;

import java.util.Arrays;

/**
 * 1889. Minimum Space Wasted From Packaging: one supplier, every package in
 * the smallest box that holds it, and the waste of a run of packages read
 * from a prefix sum.
 */
public final class Q1889 {

    private static final long MOD = 1_000_000_007L;

    private Q1889() {
    }

    public static int minWastedSpace(int[] packages, int[][] boxes) {
        int[] sorted = packages.clone();
        Arrays.sort(sorted);
        long[] prefix = RangeFit.prefix(sorted);
        int last = sorted[sorted.length - 1];
        long best = Long.MAX_VALUE;
        for (int[] sizes : boxes) {
            int[] offered = sizes.clone();
            Arrays.sort(offered);
            if (offered[offered.length - 1] < last) {
                continue;
            }
            long waste = 0;
            int placed = 0;
            for (int size : offered) {
                int count = upperBound(sorted, size);
                if (count == placed) {
                    continue;
                }
                waste += (long) size * (count - placed);
                waste -= prefix[count] - prefix[placed];
                placed = count;
                if (placed == sorted.length) {
                    break;
                }
            }
            if (placed < sorted.length) {
                continue;
            }
            if (waste < best) {
                best = waste;
            }
        }
        if (best == Long.MAX_VALUE) {
            return -1;
        }
        return (int) (best % MOD);
    }

    /** The first index whose value is above the given size. */
    private static int upperBound(int[] sorted, int size) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int middle = (low + high) / 2;
            if (sorted[middle] <= size) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
