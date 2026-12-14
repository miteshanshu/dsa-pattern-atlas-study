package atlas.nthroot;

/** Smallest good base: for a fixed number of ones, the run's value rises with the base. */
public final class Q483 {

    private Q483() {
    }

    public static String smallestGoodBase(String n) {
        long value = Long.parseLong(n);
        for (int digits = 60; digits >= 3; digits--) {
            long base = baseFor(value, digits);
            if (base >= 2) {
                return Long.toString(base);
            }
        }
        return Long.toString(value - 1);
    }

    /** The base whose run of the given number of ones equals the value, or -1 when there is none. */
    static long baseFor(long value, int digits) {
        long low = 2;
        long high = 2;
        while (sumOf(high, digits, value) != -1) {
            if (high > value / 2) {
                return -1;
            }
            high *= 2;
        }
        while (low < high) {
            long mid = low + (high - low + 1) / 2;
            if (sumOf(mid, digits, value) != -1) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return sumOf(low, digits, value) == value ? low : -1;
    }

    /** The run of ones at this base, or -1 when it passes the limit. */
    static long sumOf(long base, int digits, long limit) {
        long sum = 1;
        long power = 1;
        for (int i = 1; i < digits; i++) {
            if (power > (limit - sum) / base) {
                return -1;
            }
            power *= base;
            sum += power;
        }
        return sum;
    }
}
