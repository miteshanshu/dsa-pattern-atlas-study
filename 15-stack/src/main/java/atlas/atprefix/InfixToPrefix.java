package atlas.atprefix;

import java.util.ArrayDeque;
import java.util.Deque;

/** The infix to prefix row in two forms: a right to left stack pass and a recursive descent. */
public final class InfixToPrefix {
    private InfixToPrefix() {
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

    /** One pass from right to left, popping every operator that is strictly tighter than the arrival. */
    public static PrefixResult stack(String infix) {
        StringBuilder out = new StringBuilder();
        Deque<Character> ops = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = infix.length() - 1; i >= 0; i--) {
            char c = infix.charAt(i);
            reads++;
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else if (c == ')') {
                ops.push(c);
                pushes++;
            } else if (c == '(') {
                while (!ops.isEmpty() && ops.peek() != ')') {
                    out.append(ops.pop());
                    pops++;
                }
                if (!ops.isEmpty()) {
                    ops.pop();
                    pops++;
                }
            } else {
                while (!ops.isEmpty() && ops.peek() != ')' && (prec(ops.peek()) > prec(c)
                        || (prec(ops.peek()) == prec(c) && c == '^'))) {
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
            if (c != ')') {
                out.append(c);
            }
        }
        return new PrefixResult(out.reverse().toString(), reads, pushes, pops);
    }

    /** A recursive descent that returns the prefix of each bracketed part. */
    public static PrefixResult recursive(String infix) {
        int[] pos = {0};
        int[] counts = {0, 0, 0};
        String out = parse(infix, pos, 0, counts);
        return new PrefixResult(out, counts[0], counts[1], counts[2]);
    }

    private static String parse(String s, int[] pos, int minPrec, int[] counts) {
        String left = atom(s, pos, counts);
        while (pos[0] < s.length()) {
            char c = s.charAt(pos[0]);
            if (c == ')' || prec(c) < minPrec) {
                break;
            }
            counts[0]++;
            pos[0]++;
            int next = c == '^' ? prec(c) : prec(c) + 1;
            String right = parse(s, pos, next, counts);
            left = c + left + right;
            counts[1]++;
            counts[2]++;
        }
        return left;
    }

    private static String atom(String s, int[] pos, int[] counts) {
        if (pos[0] < s.length() && s.charAt(pos[0]) == '(') {
            counts[0]++;
            pos[0]++;
            String inner = parse(s, pos, 0, counts);
            if (pos[0] < s.length() && s.charAt(pos[0]) == ')') {
                counts[0]++;
                pos[0]++;
            }
            return inner;
        }
        counts[0]++;
        return String.valueOf(s.charAt(pos[0]++));
    }
}
