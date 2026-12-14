package atlas.window;

/** Standalone solution: count subarrays whose maximum lies in [left, right] as atMost(right) minus atMost(left - 1). */
public final class BoundedMaximumWindow {
    /** Subarrays whose maximum is at most bound: each right end adds the run since the last larger value. */
    private long atMost(int[] nums, long bound) {
        long total = 0;
        int lastBig = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > bound) lastBig = i;
            total += i - lastBig;
        }
        return total;
    }

    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        return (int) (atMost(nums, right) - atMost(nums, (long) left - 1));
    }
}
