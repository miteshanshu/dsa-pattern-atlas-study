package atlas.intervals;

import java.util.Arrays;

/**
 * Counts the ways to split a list of ranges into two groups so that overlapping ranges stay together.
 *
 * <p>Sorting on the left end turns the list into chains: a range joins the chain that is open when its start is
 * not past the open end, and otherwise it starts a new chain. Every chain must sit entirely in one group, and each
 * chain can go to either group, and the two groups are told apart, so the number of ways is two to the power of the number of chains.
 * Sorting on the left end is what makes one pass enough, because a range that starts later can never reach back
 * into a chain that has already closed.</p>
 *
 * <p>Trying every assignment of ranges to groups is the check.</p>
 */
public final class Q2580 {

    private static final int MOD = 1_000_000_007;

    private Q2580() {
    }

    /** The number of ways to split the ranges into two groups, modulo one billion and seven. */
    public static int countWays(int[][] ranges) {
        int[][] sorted = new int[ranges.length][];
        for (int i = 0; i < ranges.length; i++) {
            sorted[i] = ranges[i].clone();
        }
        Arrays.sort(sorted, (one, other) ->
                one[0] != other[0] ? Integer.compare(one[0], other[0]) : Integer.compare(one[1], other[1]));
        int chains = 0;
        int openEnd = 0;
        boolean open = false;
        for (int[] range : sorted) {
            if (!open || range[0] > openEnd) {
                chains++;
                openEnd = range[1];
                open = true;
            } else {
                openEnd = Math.max(openEnd, range[1]);
            }
        }
        long ways = 1;
        for (int step = 0; step < chains; step++) {
            ways = ways * 2 % MOD;
        }
        return (int) ways;
    }

    /** The same count, by trying every assignment of ranges to two groups. */
    public static int brute(int[][] ranges) {
        int n = ranges.length;
        int ways = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                for (int j = i + 1; j < n && ok; j++) {
                    boolean overlap = ranges[i][0] <= ranges[j][1] && ranges[j][0] <= ranges[i][1];
                    boolean sameGroup = ((mask >> i) & 1) == ((mask >> j) & 1);
                    if (overlap && !sameGroup) {
                        ok = false;
                    }
                }
            }
            if (ok) {
                ways++;
            }
        }
        return ways;
    }
}
