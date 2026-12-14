package atlas.greedy;

/**
 * Builds the lexicographically smallest string that satisfies a numeric condition, by taking the smallest next
 * character that still leaves the rest of the string possible.
 *
 * <p>The two readings answer the same question about a string of n lowercase letters whose values sum to k. The
 * first fills from the right, giving every position the largest value it can take once the positions to its left
 * are given the smallest value they are allowed. The second fills from the left, choosing at each position the
 * smallest letter for which the remaining sum is still reachable: the rest can hold at most nine per position and
 * at least one, so a choice is feasible exactly when the remaining sum sits inside that window.</p>
 *
 * <p>The two agree because a letter is only ever improved when the improvement keeps the completion possible, which
 * is the whole rule of a lexicographic greedy. The search over every string of that length is the check.</p>
 */
public final class LexSmallest {

    private LexSmallest() {
    }

    /** The smallest string of n letters with values summing to k, filling from the right. */
    public static String numericValue(int n, int k) {
        char[] out = new char[n];
        for (int i = 0; i < n; i++) {
            out[i] = 'a';
        }
        int extra = k - n;
        for (int i = n - 1; i >= 0 && extra > 0; i--) {
            int add = Math.min(25, extra);
            out[i] = (char) ('a' + add);
            extra -= add;
        }
        return new String(out);
    }

    /** The same string, choosing the smallest feasible letter at each position from the left. */
    public static String numericValueByFeasibility(int n, int k) {
        StringBuilder out = new StringBuilder();
        int rest = k;
        for (int position = 0; position < n; position++) {
            int remaining = n - position - 1;
            int lowest = 1;
            for (int value = lowest; value <= 26; value++) {
                int left = rest - value;
                if (left >= remaining && left <= remaining * 26) {
                    out.append((char) ('a' + value - 1));
                    rest = left;
                    break;
                }
            }
        }
        return out.toString();
    }

    /** The smallest string of n letters with values summing to k, by trying every string. */
    public static String brute(int n, int k) {
        if (n > 3) {
            throw new IllegalArgumentException("too long to enumerate: " + n);
        }
        char[] best = null;
        char[] current = new char[n];
        best = fill(current, 0, k, best);
        return best == null ? "" : new String(best);
    }

    private static char[] fill(char[] current, int at, int left, char[] best) {
        if (at == current.length) {
            if (left != 0) {
                return best;
            }
            String made = new String(current);
            if (best == null || made.compareTo(new String(best)) < 0) {
                return current.clone();
            }
            return best;
        }
        for (int value = 1; value <= 26; value++) {
            if (left - value < 0) {
                break;
            }
            current[at] = (char) ('a' + value - 1);
            best = fill(current, at + 1, left - value, best);
        }
        return best;
    }
}
