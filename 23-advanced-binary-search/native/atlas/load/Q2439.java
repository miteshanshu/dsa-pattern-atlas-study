package atlas.load;

/** 2439. Minimize Maximum of Array. */
public final class Q2439 {

    private Q2439() {
    }

    /** The smallest maximum reachable, which is the largest prefix average rounded up. */
    public static int minimizeMax(int[] nums) {
        long sum = 0;
        long best = 0;
        int count = 0;
        for (int value : nums) {
            sum += value;
            count++;
            long needed = (sum + count - 1) / count;
            if (needed > best) {
                best = needed;
            }
        }
        return (int) best;
    }

    /** True when no prefix average rounds up above the cap. */
    static boolean feasible(int[] nums, long cap) {
        long sum = 0;
        int count = 0;
        for (int value : nums) {
            sum += value;
            count++;
            if ((sum + count - 1) / count > cap) {
                return false;
            }
        }
        return true;
    }

    /** The same answer found by searching the cap, kept as the check on the prefix reading. */
    static int bySearch(int[] nums) {
        long high = 0;
        for (int value : nums) {
            if (value > high) {
                high = value;
            }
        }
        long low = 0;
        long answer = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (feasible(nums, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (int) answer;
    }
}
