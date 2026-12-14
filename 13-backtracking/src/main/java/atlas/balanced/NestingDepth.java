package atlas.balanced;

/**
 * Maximum Nesting Depth of the Parentheses (LeetCode 1614): one counter for the brackets open right now
 * and one for the deepest value it reached.
 */
public final class NestingDepth {
    private NestingDepth() { }

    public static int maxDepth(String s) {
        if (s == null) {
            throw new IllegalArgumentException("text must not be null");
        }
        int open = 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            if (letter == '(') {
                open++;
                best = Math.max(best, open);
            } else if (letter == ')') {
                open--;
            }
        }
        return best;
    }
}
