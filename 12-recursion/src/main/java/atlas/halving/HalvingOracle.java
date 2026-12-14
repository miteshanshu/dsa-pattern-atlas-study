package atlas.halving;

/** Scanning oracles for the halving class and the practice problems. None of them halves anything. */
public final class HalvingOracle {
    private HalvingOracle() { }

    public static boolean contains(int[] values, int target) {
        for (int v : values) if (v == target) return true;
        return false;
    }

    public static int firstAtLeastByScan(int[] sorted, int target) {
        for (int i = 0; i < sorted.length; i++) if (sorted[i] >= target) return i;
        return sorted.length;
    }

    public static long firstTrueByScan(long low, long high, java.util.function.LongPredicate test) {
        for (long x = low; x <= high; x++) if (test.test(x)) return x;
        return high + 1;
    }

    /** Problem 441 by adding rows one at a time until the coins run out. */
    public static int rowsByLoop(long n) {
        int rows = 0;
        long left = n;
        while (left >= rows + 1) {
            rows++;
            left -= rows;
        }
        return rows;
    }

    /** Problem 540 by folding every value with xor, which cancels each pair. */
    public static int singleByXor(int[] nums) {
        int x = 0;
        for (int v : nums) x ^= v;
        return x;
    }

    /** The trailing zeros of x factorial by counting the factors of 5 in every number up to x. */
    public static long zerosByFactors(long x) {
        long z = 0;
        for (long i = 1; i <= x; i++) for (long m = i; m % 5 == 0; m /= 5) z++;
        return z;
    }

    /** Problem 793 by scanning x upward until the zeros pass k. */
    public static int preimageByScan(int k) {
        int count = 0;
        for (long x = 0; zerosByFactors(x) <= k; x++) if (zerosByFactors(x) == k) count++;
        return count;
    }
}
