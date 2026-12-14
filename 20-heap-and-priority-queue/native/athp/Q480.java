package atlas.athp;

/** LeetCode 480. Sliding Window Median. */
public final class Q480 {

    private Q480() {
    }

    /**
     * The median of every window of k values, as the window slides one place at a time.
     *
     * <p>The window is the reading of this row: two heaps hold its two halves, and a value that
     * leaves is recorded as delayed rather than removed from the middle of a heap, so a slide costs a
     * constant number of heap steps and one or two delayed values thrown away when they reach a
     * front. The answer holds one median per window, taken after each slide.</p>
     */
    public static double[] medianSlidingWindow(int[] nums, int k) {
        WindowMedian window = new WindowMedian();
        double[] answer = new double[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            window.add(nums[i]);
            if (i >= k) {
                window.remove(nums[i - k]);
            }
            if (i >= k - 1) {
                answer[i - k + 1] = window.median();
            }
        }
        return answer;
    }
}
