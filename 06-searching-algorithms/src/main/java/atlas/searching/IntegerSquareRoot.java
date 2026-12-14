package atlas.searching;

import java.util.ArrayList;
import java.util.List;

/** Integer answer search on nonnegative signed long values. */
public final class IntegerSquareRoot {
    private IntegerSquareRoot() { }
    public record Probe(long low, long high, long middle, long quotient,
                        boolean feasible) { }
    public record Trace(long root, List<Probe> probes) {
        public Trace { probes = List.copyOf(probes); }
    }

    /** O(sqrt(n) + 1) time. Teaching baseline, not suitable for huge values. */
    public static long linear(long n) {
        requireNonnegative(n);
        long root = 0;
        while (root + 1 <= n / (root + 1)) root++;
        return root;
    }

    /** O(log(n + 1)) time, O(1) auxiliary space, with no square multiplication. */
    public static long floor(long n) { return search(n, null); }

    /** Same search, but O(log(n + 1)) retained trace storage. */
    public static Trace trace(long n) {
        List<Probe> probes = new ArrayList<>();
        return new Trace(search(n, probes), probes);
    }

    private static long search(long n, List<Probe> probes) {
        requireNonnegative(n);
        if (n < 2) return n;
        long low = 1, high = n / 2 + 1, answer = 0;
        while (low <= high) {
            long middle = low + (high - low) / 2;
            long quotient = n / middle;
            boolean feasible = middle <= quotient;
            if (probes != null)
                probes.add(new Probe(low, high, middle, quotient, feasible));
            if (feasible) {
                answer = middle;
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return answer;
    }

    /** Zero is a perfect square. Negative values are outside this API's domain. */
    public static boolean isPerfectSquare(long n) {
        long root = floor(n);
        return root == 0 || (n / root == root && n % root == 0);
    }

    public static long ceiling(long n) {
        long root = floor(n);
        return root == 0 || (n / root == root && n % root == 0) ? root : root + 1;
    }

    /** Nonnegative int domain. O(sqrt(c) log(c + 1)) time, O(1) space. */
    public static boolean sumOfTwoSquaresBySearch(int c) {
        requireNonnegative(c);
        long limit = floor(c);
        for (long a = 0; a <= limit; a++) {
            if (isPerfectSquare(c - a * a)) return true;
        }
        return false;
    }

    /** Same int domain; ordered pair frontier reduces work to O(sqrt(c) + 1). */
    public static boolean sumOfTwoSquaresByPointers(int c) {
        requireNonnegative(c);
        long low = 0, high = floor(c);
        while (low <= high) {
            long sum = low * low + high * high;
            if (sum == c) return true;
            if (sum < c) low++;
            else high--;
        }
        return false;
    }

    private static void requireNonnegative(long n) {
        if (n < 0) throw new IllegalArgumentException("nonnegative value required");
    }
}
