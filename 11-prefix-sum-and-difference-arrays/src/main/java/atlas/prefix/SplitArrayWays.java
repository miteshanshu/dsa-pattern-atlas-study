package atlas.prefix;

/** Standalone solution: count the cuts whose left sum is at least the right sum, from the total and a running left sum. */
public final class SplitArrayWays {
    public int waysToSplitArray(int[] nums) {
        long total = 0;
        for (int v : nums) total += v;
        long left = 0;
        int count = 0;
        for (int i = 0; i + 1 < nums.length; i++) {
            left += nums[i];
            if (left >= total - left) count++;
        }
        return count;
    }
}
