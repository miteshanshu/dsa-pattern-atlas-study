package atlas.divisor;

/** 1283. Find the Smallest Divisor Given a Threshold. */
public final class Q1283 {

    private Q1283() {
    }

    public static int smallestDivisor(int[] nums, int threshold) {
        if (nums == null || nums.length == 0 || threshold < nums.length) {
            return -1;
        }
        int low = 1;
        int high = 0;
        for (int value : nums) {
            if (value > high) {
                high = value;
            }
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (sumAt(nums, mid) <= threshold) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    static long sumAt(int[] nums, int divisor) {
        long sum = 0;
        for (int value : nums) {
            sum += (value + (long) divisor - 1) / divisor;
        }
        return sum;
    }
}
