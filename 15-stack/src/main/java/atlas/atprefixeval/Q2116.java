package atlas.atprefixeval;

/**
 * 2116. Check if a Parentheses String Can Be Valid.
 *
 * <p>A locked bracket is fixed; an unlocked one may be either bracket. Two
 * passes keep the lowest and highest balance still reachable. The left to right
 * pass makes sure no prefix is forced negative, and the right to left pass does
 * the same for suffixes, which is this row's direction of travel.
 */
public final class Q2116 {
    private Q2116() {}

    public static boolean canBeValid(String s, String locked) {
        int n = s.length();
        if (n % 2 == 1) {
            return false;
        }
        int low = 0;
        int high = 0;
        for (int i = 0; i < n; i++) {
            boolean free = locked.charAt(i) == '0';
            boolean open = s.charAt(i) == '(';
            if (free) {
                low = Math.max(0, low - 1);
                high++;
            } else if (open) {
                low++;
                high++;
            } else {
                low--;
                high--;
                if (high < 0) {
                    return false;
                }
                low = Math.max(low, 0);
            }
        }
        if (low != 0) {
            return false;
        }
        low = 0;
        high = 0;
        for (int i = n - 1; i >= 0; i--) {
            boolean free = locked.charAt(i) == '0';
            boolean close = s.charAt(i) == ')';
            if (free) {
                low = Math.max(0, low - 1);
                high++;
            } else if (close) {
                low++;
                high++;
            } else {
                low--;
                high--;
                if (high < 0) {
                    return false;
                }
                low = Math.max(low, 0);
            }
        }
        return low == 0;
    }
}
