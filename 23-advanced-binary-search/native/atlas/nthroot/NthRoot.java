package atlas.nthroot;

/**
 * Nth root: the floor of the nth root is the largest integer whose nth power stays at or below the
 * value, and that test never flips back as the candidate rises.
 */
public final class NthRoot {

    private NthRoot() {
    }

    /** Largest integer whose nth power is at most the value, or -1 when there is none. */
    public static long integerRoot(long value, int degree) {
        if (degree <= 0 || value < 0) {
            return -1;
        }
        if (degree == 1 || value < 2) {
            return value;
        }
        long low = 1;
        long high = value;
        while (low < high) {
            long mid = low + (high - low + 1) / 2;
            if (powerAtMost(mid, degree, value)) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }

    /** True when the base raised to the degree stays at or below the limit, without overflowing. */
    public static boolean powerAtMost(long base, int degree, long limit) {
        if (base < 1 || degree <= 0 || limit < 1) {
            return false;
        }
        long product = 1;
        for (int i = 0; i < degree; i++) {
            if (product > limit / base) {
                return false;
            }
            product *= base;
        }
        return true;
    }

    /** The nth root to a fixed number of halvings, which is the floating-point half of the walk. */
    public static double realRoot(double value, int degree, int halvings) {
        if (degree <= 0 || value < 0 || halvings < 0) {
            return Double.NaN;
        }
        double low = 0;
        double high = Math.max(1.0, value);
        for (int i = 0; i < halvings; i++) {
            double mid = (low + high) / 2;
            if (Math.pow(mid, degree) <= value) {
                low = mid;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
