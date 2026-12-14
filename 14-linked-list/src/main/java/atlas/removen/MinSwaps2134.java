package atlas.removen;

/**
 * Problem 2134. The ones have to end up in some window as long as the number of ones, so the
 * answer is that many ones minus the most ones any such window already holds. The array is
 * circular, so the window is walked over two copies of it.
 */
public final class MinSwaps2134 {
    private int windows;

    public int windows() {
        return windows;
    }

    public int minSwaps(int[] nums) {
        windows = 0;
        int ones = 0;
        for (int value : nums) {
            ones += value;
        }
        if (ones == 0 || ones == nums.length) {
            return 0;
        }
        int n = nums.length;
        int inWindow = 0;
        for (int i = 0; i < ones; i++) {
            inWindow += nums[i];
        }
        windows = 1;
        int best = inWindow;
        for (int end = ones; end < n + ones - 1; end++) {
            inWindow += nums[end % n];
            inWindow -= nums[(end - ones) % n];
            best = Math.max(best, inWindow);
            windows++;
        }
        return ones - best;
    }
}
