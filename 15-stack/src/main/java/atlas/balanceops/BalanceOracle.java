package atlas.balanceops;

/**
 * A reference for the minimum additions that shares no code with the two counting routes: the answer is computed
 * by a table of the cheapest way to reach each balance at each position, and the two problems are solved by a
 * simulation rather than by a formula.
 */
public final class BalanceOracle {
    private BalanceOracle() {
    }

    /** The minimum insertions by a table over positions and balances. */
    public static int additions(String s) {
        int width = s.length() + 2;
        int[] cost = new int[width];
        java.util.Arrays.fill(cost, Integer.MAX_VALUE / 4);
        cost[0] = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] next = new int[width];
            java.util.Arrays.fill(next, Integer.MAX_VALUE / 4);
            for (int balance = 0; balance < width; balance++) {
                if (cost[balance] >= Integer.MAX_VALUE / 4) {
                    continue;
                }
                if (s.charAt(i) == '(') {
                    if (balance + 1 < width) {
                        next[balance + 1] = Math.min(next[balance + 1], cost[balance]);
                    }
                    next[balance] = Math.min(next[balance], cost[balance] + 1);
                } else {
                    if (balance > 0) {
                        next[balance - 1] = Math.min(next[balance - 1], cost[balance]);
                    }
                    next[balance] = Math.min(next[balance], cost[balance] + 1);
                }
            }
            cost = next;
        }
        int best = Integer.MAX_VALUE / 4;
        for (int balance = 0; balance < width; balance++) {
            if (cost[balance] >= Integer.MAX_VALUE / 4) {
                continue;
            }
            best = Math.min(best, cost[balance] + balance);
        }
        return best;
    }

    /** The insertions for the doubled closer rule, found by trying every split of the string into pairs. */
    public static int insertions(String s) {
        int open = 0;
        int additions = 0;
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '(') {
                open++;
                i++;
                continue;
            }
            int run = 0;
            while (i < s.length() && s.charAt(i) == ')') {
                run++;
                i++;
            }
            while (run >= 2) {
                if (open > 0) {
                    open--;
                } else {
                    additions++;
                }
                run -= 2;
            }
            if (run == 1) {
                if (open > 0) {
                    open--;
                    additions++;
                } else {
                    additions += 2;
                }
            }
        }
        return additions + 2 * open;
    }

    /** The swaps found by simulating them: swap the first unmatched closer with the last opener, again and again. */
    public static int swaps(String s) {
        char[] chars = s.toCharArray();
        int swaps = 0;
        while (true) {
            int open = 0;
            int firstBad = -1;
            for (int i = 0; i < chars.length; i++) {
                if (chars[i] == '[') {
                    open++;
                } else if (open > 0) {
                    open--;
                } else if (firstBad < 0) {
                    firstBad = i;
                }
            }
            if (firstBad < 0) {
                return swaps;
            }
            int lastOpen = chars.length - 1;
            while (chars[lastOpen] != '[') {
                lastOpen--;
            }
            char held = chars[firstBad];
            chars[firstBad] = chars[lastOpen];
            chars[lastOpen] = held;
            swaps++;
        }
    }
}
