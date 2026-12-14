package atlas.atpostfix;

import java.util.ArrayDeque;
import java.util.Deque;

/** The infix to postfix row in two forms: the precedence stack and a recursive descent. */
public final class ShuntingYard {
    private ShuntingYard() {
    }

    private static int prec(char op) {
        if (op == '+' || op == '-') {
            return 1;
        }
        if (op == '*' || op == '/') {
            return 2;
        }
        if (op == '^') {
            return 3;
        }
        return 0;
    }

    /** One pass with a stack of operators, popping every operator that is at least as tight. */
    public static ShuntResult stack(String infix) {
        StringBuilder out = new StringBuilder();
        Deque<Character> ops = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            reads++;
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else if (c == '(') {
                ops.push(c);
                pushes++;
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    out.append(ops.pop());
                    pops++;
                }
                if (!ops.isEmpty()) {
                    ops.pop();
                    pops++;
                }
            } else {
                while (!ops.isEmpty() && ops.peek() != '(' && (prec(ops.peek()) > prec(c)
                        || (prec(ops.peek()) == prec(c) && c != '^'))) {
                    out.append(ops.pop());
                    pops++;
                }
                ops.push(c);
                pushes++;
            }
        }
        while (!ops.isEmpty()) {
            char c = ops.pop();
            pops++;
            if (c != '(') {
                out.append(c);
            }
        }
        return new ShuntResult(out.toString(), reads, pushes, pops);
    }

    /** A recursive descent that returns the postfix of each parenthesised part. */
    public static ShuntResult recursive(String infix) {
        int[] pos = {0};
        int[] counts = {0, 0, 0};
        String out = parse(infix, pos, 0, counts);
        return new ShuntResult(out, counts[0], counts[1], counts[2]);
    }

    private static String parse(String s, int[] pos, int minPrec, int[] counts) {
        StringBuilder out = new StringBuilder();
        while (pos[0] < s.length()) {
            char c = s.charAt(pos[0]);
            counts[0]++;
            if (c == '(') {
                pos[0]++;
                counts[1]++;
                String inner = parse(s, pos, 0, counts);
                out.append(inner);
                if (pos[0] < s.length() && s.charAt(pos[0]) == ')') {
                    pos[0]++;
                    counts[2]++;
                }
            } else if (c == ')') {
                return out.toString();
            } else if (Character.isLetterOrDigit(c)) {
                out.append(c);
                pos[0]++;
            } else {
                int p = prec(c);
                if (p < minPrec) {
                    return out.toString();
                }
                pos[0]++;
                String right = parse(s, pos, c == '^' ? p : p + 1, counts);
                out.append(right).append(c);
            }
        }
        return out.toString();
    }
}
