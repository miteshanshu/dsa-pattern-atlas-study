package atlas.greedy;

/**
 * Finds the length of the longest balanced bracket substring of a bracket string.
 *
 * <p>One pass left to right counts openings and closings: whenever the two are equal the run is balanced and
 * its length is a candidate, and whenever closings outnumber openings the run cannot be repaired, so the
 * counters restart. That pass misses a run that ends with openings left over, so a second pass from the right
 * counts the same way with the roles swapped. The larger of the two answers is the length.</p>
 *
 * <p>Trying every substring and checking each one is the check.</p>
 */
public final class Q32 {

    private Q32() {
    }

    /** The length of the longest balanced bracket substring. */
    public static int longestValidParentheses(String s) {
        int best = 0;
        int open = 0;
        int close = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }
            if (open == close) {
                best = Math.max(best, 2 * close);
            } else if (close > open) {
                open = 0;
                close = 0;
            }
        }
        open = 0;
        close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }
            if (open == close) {
                best = Math.max(best, 2 * open);
            } else if (open > close) {
                open = 0;
                close = 0;
            }
        }
        return best;
    }

    /** The same length by checking every substring. */
    public static int brute(String s) {
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 2; j <= s.length(); j += 2) {
                if (j - i <= best) {
                    continue;
                }
                if (ParenWildcards.isBalanced(s.substring(i, j))) {
                    best = j - i;
                }
            }
        }
        return best;
    }
}
