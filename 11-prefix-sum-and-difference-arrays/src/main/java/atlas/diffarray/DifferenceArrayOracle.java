package atlas.diffarray;

import java.util.Arrays;

/** Direct marks that check the row: every update walked cell by cell. */
public final class DifferenceArrayOracle {
    private DifferenceArrayOracle() { }

    /** The array after each inclusive update [l, r, delta], by adding delta to every covered cell. */
    public static long[] applyUpdates(int n, int[][] updates) {
        long[] result = new long[n];
        for (int[] u : updates) {
            for (int i = u[0]; i <= u[1]; i++) result[i] += u[2];
        }
        return result;
    }

    /** The coverage of each index, by walking every range. */
    public static long[] coverages(int n, int[][] ranges) {
        long[] result = new long[n];
        for (int[] range : ranges) {
            for (int i = range[0]; i <= range[1]; i++) result[i]++;
        }
        return result;
    }

    /** Problem 1893 by checking every integer against every range. */
    public static boolean isCovered(int[][] ranges, int left, int right) {
        for (int x = left; x <= right; x++) {
            boolean covered = false;
            for (int[] range : ranges) {
                if (range[0] <= x && x <= range[1]) covered = true;
            }
            if (!covered) return false;
        }
        return true;
    }

    /** Problem 3355 by counting coverage with direct walks and comparing cell by cell. */
    public static boolean canZero(int[] nums, int[][] queries) {
        long[] cover = coverages(nums.length, queries);
        for (int i = 0; i < nums.length; i++) {
            if (cover[i] < nums[i]) return false;
        }
        return true;
    }

    /** Problem 1589 by the same direct coverage walks, then sorting and pairing. */
    public static int maxSumAfterPermutation(int[] nums, int[][] requests) {
        long[] cover = coverages(nums.length, requests);
        Arrays.sort(cover);
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        long total = 0;
        for (int i = 0; i < nums.length; i++) total += cover[i] * sorted[i];
        return (int) (total % 1000000007L);
    }
}
