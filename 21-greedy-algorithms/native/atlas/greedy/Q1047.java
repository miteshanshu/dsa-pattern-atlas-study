package atlas.greedy;

/**
 * Removes adjacent equal characters repeatedly until none are left.
 *
 * <p>A stack holds the result built so far, and a character that equals the top cancels it. Every cancellation
 * is one round of the removal, and the stack is the string that survives all of them.</p>
 */
public final class Q1047 {

    private Q1047() {
    }

    /** The string after every adjacent pair is removed. */
    public static String removeDuplicates(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (stack.length() > 0 && stack.charAt(stack.length() - 1) == c) {
                stack.setLength(stack.length() - 1);
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }

    /** The same answer by rewriting the string until nothing changes. */
    public static String brute(String s) {
        String current = s;
        boolean changed = true;
        while (changed) {
            changed = false;
            StringBuilder next = new StringBuilder();
            int i = 0;
            while (i < current.length()) {
                if (i + 1 < current.length() && current.charAt(i) == current.charAt(i + 1)) {
                    i += 2;
                    changed = true;
                } else {
                    next.append(current.charAt(i));
                    i++;
                }
            }
            current = next.toString();
        }
        return current;
    }
}
