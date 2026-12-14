package atlas.diffarray;

/** Standalone solution: coverage frequencies from a difference array, largest value paired with largest frequency. */
public final class MaxPermutationSum {
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n = nums.length;
        long[] diff = new long[n + 1];
        for (int[] r : requests) {
            diff[r[0]]++;
            diff[r[1] + 1]--;
        }
        long[] cover = new long[n];
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            cover[i] = run;
        }
        java.util.Arrays.sort(cover);
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        long total = 0;
        for (int i = 0; i < n; i++) total += cover[i] * sorted[i];
        return (int) (total % 1000000007L);
    }
}
