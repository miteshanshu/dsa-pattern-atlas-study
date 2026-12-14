package atlas.sorting.adapters.rangegap;
public class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) return 0;
        int min = nums[0], max = nums[0];
        for (int value : nums) { min = Math.min(min, value); max = Math.max(max, value); }
        long range = (long) max - min;
        if (range == 0) return 0;
        long width = (range + n - 2) / (n - 1);
        int count = (int) (range / width + 1);
        int[] low = new int[count], high = new int[count];
        boolean[] used = new boolean[count];
        for (int value : nums) {
            int b = (int) (((long) value - min) / width);
            if (!used[b]) { low[b] = high[b] = value; used[b] = true; }
            else { low[b] = Math.min(low[b], value); high[b] = Math.max(high[b], value); }
        }
        long best = 0;
        int previous = min;
        for (int b = 0; b < count; b++) if (used[b]) {
            best = Math.max(best, (long) low[b] - previous);
            previous = high[b];
        }
        return (int) best;
    }
}
