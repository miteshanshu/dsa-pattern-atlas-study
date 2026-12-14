package atlas.states;

import java.util.HashSet;
import java.util.Set;

/** Memoization of repeated states, taught with the binomial number C(n, k) = C(n - 1, k - 1) + C(n - 1, k). A state is the pair (n, k). The plain recursion meets the same pair again and again, and the memo solves each pair once. */
public final class RepeatedStates {
    private RepeatedStates() { }

    /** The largest n accepted: C(60, 30) is the largest binomial of that row and still fits in a long. */
    public static final int MAX_N = 60;
    /** The largest n of the plain recursion, which makes 2 * C(n, k) - 1 calls. */
    public static final int MAX_PLAIN_N = 24;

    /** The answer, the calls made, and the different pairs (n, k) that the calls asked for, base cases included. */
    public record Count(long value, long calls, long states) { }

    private static void check(int n, int k, int max) {
        if (n < 0 || n > max) throw new IllegalArgumentException("n must be from 0 to " + max);
        if (k < 0 || k > n) throw new IllegalArgumentException("k must be from 0 to n");
    }

    /** Plain recursion, with a set that only records which pairs were asked for. */
    public static Count binomialPlain(int n, int k) {
        check(n, k, MAX_PLAIN_N);
        Set<Long> seen = new HashSet<>();
        long[] calls = new long[1];
        long value = plain(n, k, seen, calls);
        return new Count(value, calls[0], seen.size());
    }

    private static long plain(int n, int k, Set<Long> seen, long[] calls) {
        calls[0]++;
        seen.add(n * 100L + k);
        if (k == 0 || k == n) return 1;
        return plain(n - 1, k - 1, seen, calls) + plain(n - 1, k, seen, calls);
    }

    /** The same recursion with a table keyed by the whole state (n, k). */
    public static Count binomialMemo(int n, int k) {
        check(n, k, MAX_N);
        long[][] memo = new long[n + 1][k + 1];
        for (long[] row : memo) java.util.Arrays.fill(row, -1);
        Set<Long> seen = new HashSet<>();
        long[] calls = new long[1];
        long value = memo(n, k, memo, calls, seen);
        return new Count(value, calls[0], seen.size());
    }

    private static long memo(int n, int k, long[][] memo, long[] calls, Set<Long> seen) {
        calls[0]++;
        seen.add(n * 100L + k);
        if (k == 0 || k == n) return 1;
        if (memo[n][k] >= 0) return memo[n][k];
        memo[n][k] = memo(n - 1, k - 1, memo, calls, seen) + memo(n - 1, k, memo, calls, seen);
        return memo[n][k];
    }

    /** A wrong table keyed by n alone: it forgets that the answer also depends on k, so a stored answer is reused for a different state. */
    public static long binomialWrongKey(int n, int k) {
        check(n, k, MAX_N);
        long[] memo = new long[n + 1];
        java.util.Arrays.fill(memo, -1);
        return wrong(n, k, memo);
    }

    private static long wrong(int n, int k, long[] memo) {
        if (k == 0 || k == n) return 1;
        if (memo[n] >= 0) return memo[n];
        memo[n] = wrong(n - 1, k - 1, memo) + wrong(n - 1, k, memo);
        return memo[n];
    }
}
