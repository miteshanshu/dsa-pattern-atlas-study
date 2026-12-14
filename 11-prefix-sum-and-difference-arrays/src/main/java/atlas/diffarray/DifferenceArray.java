package atlas.diffarray;

import java.util.Arrays;
import java.util.Objects;

/** Difference array: batch range updates land in two cells each, and one final prefix sum rebuilds every value. */
public final class DifferenceArray {
    private DifferenceArray() { }

    /** The array after applying each inclusive update [l, r, delta] to a zero array of length n. */
    public static long[] applyUpdates(int n, int[][] updates) {
        Objects.requireNonNull(updates, "updates");
        if (n < 0) throw new IllegalArgumentException("negative length");
        long[] diff = new long[n + 1];
        for (int[] u : updates) {
            Objects.requireNonNull(u, "update");
            if (u.length != 3) throw new IllegalArgumentException("update must be [l, r, delta]");
            int l = u[0], r = u[1];
            if (l < 0 || r < l || r >= n) throw new IllegalArgumentException("update outside the array");
            diff[l] += u[2];
            diff[r + 1] -= u[2];
        }
        long[] result = new long[n];
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            result[i] = run;
        }
        return result;
    }

    /** The number of inclusive ranges that cover each index 0..n-1. */
    public static long[] coverages(int n, int[][] ranges) {
        Objects.requireNonNull(ranges, "ranges");
        int[][] updates = new int[ranges.length][3];
        for (int i = 0; i < ranges.length; i++) {
            int[] range = Objects.requireNonNull(ranges[i], "range");
            if (range.length != 2) throw new IllegalArgumentException("range must be [l, r]");
            updates[i][0] = range[0];
            updates[i][1] = range[1];
            updates[i][2] = 1;
        }
        return applyUpdates(n, updates);
    }

    /** Problem 1893: whether every integer in [left, right] is covered by at least one inclusive range. */
    public static boolean isCovered(int[][] ranges, int left, int right) {
        long[] cover = coverages(51, ranges);
        for (int x = left; x <= right; x++) {
            if (cover[x] == 0) return false;
        }
        return true;
    }

    /** Problem 3355: whether the queries let nums become a zero array, each index decremented at most its coverage. */
    public static boolean canZero(int[] nums, int[][] queries) {
        Objects.requireNonNull(nums, "nums");
        long[] cover = coverages(nums.length, queries);
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) throw new IllegalArgumentException("negative value");
            if (cover[i] < nums[i]) return false;
        }
        return true;
    }

    /** Problem 1589: the largest request total over all permutations of nums, modulo 1e9+7. */
    public static int maxSumAfterPermutation(int[] nums, int[][] requests) {
        Objects.requireNonNull(nums, "nums");
        long[] cover = coverages(nums.length, requests);
        Arrays.sort(cover);
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        long total = 0;
        for (int i = 0; i < nums.length; i++) total += cover[i] * sorted[i];
        return (int) (total % 1000000007L);
    }
}
