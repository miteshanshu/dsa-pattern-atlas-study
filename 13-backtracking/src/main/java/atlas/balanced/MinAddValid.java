package atlas.balanced;

/**
 * Minimum Add to Make Parentheses Valid (LeetCode 921): count the closing brackets with no opening
 * bracket before them, then add the opening brackets still unclosed at the end.
 */
public final class MinAddValid {
    private MinAddValid() { }

    public static int minAddToMakeValid(String s) {
        if (s == null) {
            throw new IllegalArgumentException("text must not be null");
        }
        int open = 0;
        int missing = 0;
        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            if (letter == '(') {
                open++;
            } else if (letter == ')') {
                if (open == 0) {
                    missing++;
                } else {
                    open--;
                }
            } else {
                throw new IllegalArgumentException("text must hold brackets only");
            }
        }
        return missing + open;
    }
}
