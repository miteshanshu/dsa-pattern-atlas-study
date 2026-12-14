package atlas.capacity;

/** 2141. Maximum Running Time of N Computers. */
public final class Q2141 {

    private Q2141() {
    }

    public static long maxRunTime(int n, int[] batteries) {
        if (batteries == null || batteries.length == 0 || n < 1 || n > batteries.length) {
            return -1;
        }
        long total = 0;
        for (int battery : batteries) {
            total += battery;
        }
        long low = 1;
        long high = total / n;
        while (low < high) {
            long mid = low + (high - low + 1) / 2;
            if (minutesAvailable(batteries, mid) >= (long) n * mid) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }

    static long minutesAvailable(int[] batteries, long minutes) {
        long total = 0;
        for (int battery : batteries) {
            total += Math.min(battery, minutes);
        }
        return total;
    }
}
