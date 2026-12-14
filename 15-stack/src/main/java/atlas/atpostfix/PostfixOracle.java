package atlas.atpostfix;

import java.util.ArrayDeque;
import java.util.Deque;

/** The reference the conversion row is checked against, and the evaluator both forms are scored on. */
public final class PostfixOracle {
    private PostfixOracle() {
    }

    /** Split at the loosest operator outside any bracket, then convert each side. */
    public static String toPostfix(String infix) {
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
        return convert(cur.substring(0, split)) + convert(cur.substring(split + 1)) + cur.charAt(split);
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

    private static boolean isOp(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    /** Evaluate a postfix string of digits and operators, using exact integer arithmetic. */
    public static int evaluate(String postfix) {
        Deque<Integer> vals = new ArrayDeque<>();
        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            if (Character.isDigit(c)) {
                vals.push(c - '0');
            } else {
                int b = vals.pop();
                int a = vals.pop();
                if (c == '+') {
                    vals.push(a + b);
                } else if (c == '-') {
                    vals.push(a - b);
                } else if (c == '*') {
                    vals.push(a * b);
                } else if (c == '/') {
                    vals.push(a / b);
                } else {
                    int p = 1;
                    for (int t = 0; t < b; t++) {
                        p *= a;
                    }
                    vals.push(p);
                }
            }
        }
        return vals.pop();
    }
}
