package atlas.greedy;

/**
 * Builds the lexicographically smallest string of a given length whose letter values sum to a given total.
 *
 * <p>Filling from the right gives every position the largest value it can take once the positions to its left
 * are given the smallest value they may take, which leaves the smallest string.</p>
 */
public final class Q1663 {

    private Q1663() {
    }

    /** The smallest string of n letters with values summing to k. */
    public static String getSmallestString(int n, int k) {
        return LexSmallest.numericValue(n, k);
    }

    /** The same string from the feasible-prefix reading. */
    public static String byFeasibility(int n, int k) {
        return LexSmallest.numericValueByFeasibility(n, k);
    }

    /** The same string by search. */
    public static String brute(int n, int k) {
        return LexSmallest.brute(n, k);
    }
}
