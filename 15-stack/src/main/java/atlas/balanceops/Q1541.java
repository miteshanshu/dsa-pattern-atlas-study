package atlas.balanceops;

/**
 * Problem 1541, Minimum Insertions to Balance a Parentheses String.
 * Every opener needs two closers after it, so a closer is read with the one after it: a pair of closers closes an
 * opener, a lone closer needs one inserted, and a closer with no opener needs an opener inserted before it.
 */
public final class Q1541 {
    private Q1541() {
    }

    public static int minInsertions(String s) {
        int open = 0;
        int additions = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                if (i + 1 < s.length() && s.charAt(i + 1) == ')') {
                    i++;
                } else {
                    additions++;
                }
                open--;
                if (open < 0) {
                    additions++;
                    open = 0;
                }
            }
        }
        return additions + 2 * open;
    }
}
