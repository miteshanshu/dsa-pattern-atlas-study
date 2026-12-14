package atlas.atstack2;

import java.util.ArrayDeque;
import java.util.Deque;

/** The postfix evaluation row in two forms: one operand stack pass and a walk from the right. */
public final class PostfixEvaluator {
    private PostfixEvaluator() {
    }

    private static boolean isOp(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static int apply(char op, int left, int right) {
        if (op == '+') {
            return left + right;
        }
        if (op == '-') {
            return left - right;
        }
        if (op == '*') {
            return left * right;
        }
        return left / right;
    }

    /** One pass left to right: operands are pushed, an operator pops two and pushes its result. */
    public static EvalResult stack(String postfix) {
        Deque<Integer> values = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            reads++;
            if (isOp(c)) {
                int right = values.pop();
                int left = values.pop();
                pops += 2;
                values.push(apply(c, left, right));
                pushes++;
            } else {
                values.push(c - '0');
                pushes++;
            }
        }
        int value = values.isEmpty() ? 0 : values.pop();
        return new EvalResult(value, reads, pushes, pops);
    }

    /** A walk from the right: the last character is the outermost operator, and each side is evaluated first. */
    public static EvalResult recursive(String postfix) {
        int[] pos = {postfix.length() - 1};
        int[] counts = {0, 0, 0};
        int value = value(postfix, pos, counts);
        return new EvalResult(value, counts[0], counts[1], counts[2]);
    }

    private static int value(String s, int[] pos, int[] counts) {
        char c = s.charAt(pos[0]--);
        counts[0]++;
        if (!isOp(c)) {
            return c - '0';
        }
        int right = value(s, pos, counts);
        int left = value(s, pos, counts);
        counts[1]++;
        counts[2] += 2;
        return apply(c, left, right);
    }
}
