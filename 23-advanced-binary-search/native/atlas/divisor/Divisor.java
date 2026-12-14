package atlas.divisor;

/**
 * Smallest divisor: a divisor is feasible when every element divided by it and rounded up adds to
 * at most the threshold, and that sum only falls as the divisor rises.
 */
public final class Divisor {

    private Divisor() {
    }

    /** Sum of every element divided by this divisor and rounded up. */
    public static long sumWithDivisor(int[] nums, int divisor) {
        if (nums == null || divisor < 1) {
            return -1;
        }
        long sum = 0;
        for (int value : nums) {
            sum += (value + (long) divisor - 1) / divisor;
        }
        return sum;
    }

    /** True when the rounded-up sum at this divisor stays within the threshold. */
    public static boolean feasible(int[] nums, int threshold, int divisor) {
        long sum = sumWithDivisor(nums, divisor);
        return sum != -1 && sum <= threshold;
    }

    /** Smallest divisor whose rounded-up sum is within the threshold, or -1 when none is. */
    public static int smallestDivisor(int[] nums, int threshold) {
        if (nums == null || nums.length == 0 || threshold < 1) {
            return -1;
        }
        if (threshold < nums.length) {
            return -1;
        }
        int low = 1;
        int high = 0;
        for (int value : nums) {
            if (value > high) {
                high = value;
            }
        }
        int answer = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (feasible(nums, threshold, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }
}
