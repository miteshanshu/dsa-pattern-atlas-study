package atlas.atprefix;

/** A reference that splits at the loosest operator outside any bracket, then converts each side. */
public final class PrefixOracle {
    private PrefixOracle() {
    }

    public static String toPrefix(String infix) {
        return convert(infix);
    }

    private static String convert(String s) {
        String cur = s;
        while (wrapped(cur)) {
            cur = cur.substring(1, cur.length() - 1);
        }
        int depth = 0;
        int split = -1;
        int best = 99;
        for (int i = 0; i < cur.length(); i++) {
            char c = cur.charAt(i);
            if (c == '(') {
                depth++;
            } else if (c == ')') {
                depth--;
            } else if (depth == 0 && isOp(c)) {
                int p = prec(c);
                if (p < best) {
                    best = p;
                    split = i;
                } else if (p == best && c != '^') {
                    split = i;
                }
            }
        }
        if (split < 0) {
            return cur;
        }
        return cur.charAt(split) + convert(cur.substring(0, split)) + convert(cur.substring(split + 1));
    }

    private static boolean wrapped(String s) {
        if (s.length() < 2 || s.charAt(0) != '(' || s.charAt(s.length() - 1) != ')') {
            return false;
        }
        int depth = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                depth++;
            } else if (s.charAt(i) == ')') {
                depth--;
                if (depth == 0 && i < s.length() - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isOp(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    private static int prec(char c) {
        if (c == '+' || c == '-') {
            return 1;
        }
        if (c == '*' || c == '/') {
            return 2;
        }
        if (c == '^') {
            return 3;
        }
        return 0;
    }

    /** Evaluate a prefix string, one digit per operand. */
    public static int evaluate(String prefix) {
        int[] pos = {0};
        return value(prefix, pos);
    }

    private static int value(String s, int[] pos) {
        char c = s.charAt(pos[0]++);
        if (Character.isDigit(c)) {
            return c - '0';
        }
        int left = value(s, pos);
        int right = value(s, pos);
        if (c == '+') {
            return left + right;
        }
        if (c == '-') {
            return left - right;
        }
        if (c == '*') {
            return left * right;
        }
        if (c == '/') {
            return left / right;
        }
        return (int) Math.pow(left, right);
    }
}
