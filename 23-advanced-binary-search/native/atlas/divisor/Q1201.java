package atlas.divisor;

/** 1201. Ugly Number III. */
public final class Q1201 {

    private Q1201() {
    }

    public static int nthUglyNumber(int n, int a, int b, int c) {
        if (n < 1 || a < 1 || b < 1 || c < 1) {
            return -1;
        }
        long low = 1;
        long high = 2_000_000_000L;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (countAt(mid, a, b, c) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return (int) low;
    }

    /** Multiples of a, b or c that are at most this value, counted once each. */
    static long countAt(long value, int a, int b, int c) {
        return value / a + value / b + value / c
            - value / lcm(a, b) - value / lcm(a, c) - value / lcm(b, c)
            + value / lcm(lcm(a, b), c);
    }

    static long lcm(long p, long q) {
        return p / gcd(p, q) * q;
    }

    static long gcd(long p, long q) {
        while (q != 0) {
            long next = p % q;
            p = q;
            q = next;
        }
        return p;
    }
}
