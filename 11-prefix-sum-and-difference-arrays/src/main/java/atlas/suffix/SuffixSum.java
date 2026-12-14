package atlas.suffix;

import java.util.Objects;

/** Suffix sums: build once from the right, then read any tail, range or split by one cell or one subtraction. */
public final class SuffixSum {
    private SuffixSum() { }

    /** suf[i] is the sum of a[i..n-1], so suf has length n + 1 and suf[n] is 0. */
    public static long[] build(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] suf = new long[a.length + 1];
        for (int i = a.length - 1; i >= 0; i--) suf[i] = suf[i + 1] + a[i];
        return suf;
    }

    /** The sum of a[l..r], both ends included, from a suffix array built by build. */
    public static long inclusive(long[] suf, int l, int r) {
        Objects.requireNonNull(suf, "suf");
        if (l < 0 || r < l || r + 1 >= suf.length) throw new IllegalArgumentException("bad range " + l + ".." + r);
        return suf[l] - suf[r + 1];
    }

    /** Suffix counts of a yes/no flag per position: count[i] is how many of the flags at i and later are true. */
    public static int[] countFlags(boolean[] flags) {
        Objects.requireNonNull(flags, "flags");
        int[] count = new int[flags.length + 1];
        for (int i = flags.length - 1; i >= 0; i--) count[i] = count[i + 1] + (flags[i] ? 1 : 0);
        return count;
    }

    /** Cut a binary string into two non-empty parts: the best of (zeros on the left) + (ones on the right). */
    public static int maxSplitScore(String s) {
        Objects.requireNonNull(s, "s");
        if (s.length() < 2) throw new IllegalArgumentException("need two characters");
        boolean[] one = new boolean[s.length()];
        for (int i = 0; i < s.length(); i++) one[i] = s.charAt(i) == '1';
        int[] onesFrom = countFlags(one);
        int zerosLeft = 0, best = 0;
        for (int cut = 1; cut < s.length(); cut++) {
            if (s.charAt(cut - 1) == '0') zerosLeft++;
            best = Math.max(best, zerosLeft + onesFrom[cut]);
        }
        return best;
    }

    /** The earliest closing hour with the smallest penalty: an open hour with no customer, or a closed hour with one. */
    public static int bestClosingHour(String customers) {
        Objects.requireNonNull(customers, "customers");
        int n = customers.length();
        boolean[] yes = new boolean[n];
        for (int i = 0; i < n; i++) yes[i] = customers.charAt(i) == 'Y';
        int[] yesFrom = countFlags(yes);
        int noBefore = 0, bestPenalty = Integer.MAX_VALUE, bestHour = 0;
        for (int hour = 0; hour <= n; hour++) {
            int penalty = noBefore + yesFrom[hour];
            if (penalty < bestPenalty) {
                bestPenalty = penalty;
                bestHour = hour;
            }
            if (hour < n && !yes[hour]) noBefore++;
        }
        return bestHour;
    }

    /** The largest profit from at most two non-overlapping trades: best trade by day i from the left, best after day i from the right. */
    public static int maxProfitTwoTrades(int[] prices) {
        Objects.requireNonNull(prices, "prices");
        int n = prices.length;
        if (n == 0) return 0;
        int[] fromRight = new int[n + 1];
        int highest = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            highest = Math.max(highest, prices[i]);
            fromRight[i] = Math.max(fromRight[i + 1], highest - prices[i]);
        }
        int lowest = prices[0], bestLeft = 0, best = 0;
        for (int i = 0; i < n; i++) {
            lowest = Math.min(lowest, prices[i]);
            bestLeft = Math.max(bestLeft, prices[i] - lowest);
            best = Math.max(best, bestLeft + fromRight[i]);
        }
        return best;
    }
}
