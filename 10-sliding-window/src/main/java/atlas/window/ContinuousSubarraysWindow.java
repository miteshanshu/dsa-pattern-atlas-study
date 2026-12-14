package atlas.window;

/** Standalone solution: count subarrays whose largest and smallest values differ by at most two. */
public final class ContinuousSubarraysWindow {
    public long continuousSubarrays(int[] nums) {
        int n = nums.length;
        int[] high = new int[n], low = new int[n];
        int hh = 0, ht = 0, lh = 0, lt = 0, left = 0;
        long total = 0;
        for (int right = 0; right < n; right++) {
            while (ht > hh && nums[high[ht - 1]] <= nums[right]) ht--;
            high[ht++] = right;
            while (lt > lh && nums[low[lt - 1]] >= nums[right]) lt--;
            low[lt++] = right;
            while ((long) nums[high[hh]] - nums[low[lh]] > 2) {
                left++;
                if (high[hh] < left) hh++;
                if (low[lh] < left) lh++;
            }
            total += right - left + 1;
        }
        return total;
    }
}
