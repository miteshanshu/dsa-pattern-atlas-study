package atlas.greedy;

/**
 * Removes "ab" and "ba" pairs from a string for points, taking the more valuable pair first.
 *
 * <p>Taking the pair worth more first is the greedy choice, because every removal of one pair can create the other
 * and the more valuable removal is never worse. A stack removes each pair in one pass, and the string that is left
 * is passed to the second pair.</p>
 *
 * <p>Trying both orders and keeping the larger score is the check.</p>
 */
public final class Q1717 {

    private Q1717() {
    }

    /** The largest score from removing both kinds of pair. */
    public static int maximumGain(String s, int x, int y) {
        if (x >= y) {
            String left = remove(s, 'a', 'b');
            return x * ((s.length() - left.length()) / 2) + y * ((left.length() - remove(left, 'b', 'a').length()) / 2);
        }
        String left = remove(s, 'b', 'a');
        return y * ((s.length() - left.length()) / 2) + x * ((left.length() - remove(left, 'a', 'b').length()) / 2);
    }

    /** The same score by trying both removal orders. */
    public static int brute(String s, int x, int y) {
        String firstAb = remove(s, 'a', 'b');
        int abFirst = x * ((s.length() - firstAb.length()) / 2)
                + y * ((firstAb.length() - remove(firstAb, 'b', 'a').length()) / 2);
        String firstBa = remove(s, 'b', 'a');
        int baFirst = y * ((s.length() - firstBa.length()) / 2)
                + x * ((firstBa.length() - remove(firstBa, 'a', 'b').length()) / 2);
        return Math.max(abFirst, baFirst);
    }

    private static String remove(String s, char open, char close) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == close && stack.length() > 0 && stack.charAt(stack.length() - 1) == open) {
                stack.setLength(stack.length() - 1);
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }
}
