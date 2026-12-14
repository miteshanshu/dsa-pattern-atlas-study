package atlas.window;

/** Standalone solution under the official positive values and nonnegative limit contract. */
public final class SpreadLimitWindow {
    public int longestSubarray(int[] nums, int limit) {
        int n = nums.length;
        int[] high = new int[n], low = new int[n];
        int hh = 0, ht = 0, lh = 0, lt = 0, left = 0, best = 0;
        for (int right = 0; right < n; right++) {
            while (ht > hh && nums[high[ht - 1]] <= nums[right]) ht--;
            high[ht++] = right;
            while (lt > lh && nums[low[lt - 1]] >= nums[right]) lt--;
            low[lt++] = right;
            while ((long) nums[high[hh]] - nums[low[lh]] > limit) {
                left++;
                if (high[hh] < left) hh++;
                if (low[lh] < left) lh++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
