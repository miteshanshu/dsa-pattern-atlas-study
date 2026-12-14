package atlas.atprefixeval;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Evaluates a prefix (Polish) expression.
 *
 * <p>The stack route reads the tokens from the right end. An operand is pushed at
 * once; an operator pops the left operand first and the right operand second,
 * because the token to its left in the expression is its left side. One value is
 * left on the stack at the end.
 */
public final class PrefixEvaluator {
    private PrefixEvaluator() {}

    /** Right to left stack pass. */
    public static EvalResult stack(String expression) {
        String[] tokens = expression.trim().split("\\s+");
        Deque<Integer> stack = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            reads++;
            if (isNumber(token)) {
                stack.push(Integer.parseInt(token));
                pushes++;
            } else {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("not enough operands for " + token);
                }
                int left = stack.pop();
                int right = stack.pop();
                pops += 2;
                stack.push(apply(token, left, right));
                pushes++;
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("expression leaves " + stack.size() + " values");
        }
        int value = stack.pop();
        return new EvalResult(value, reads, pushes, pops, pushes - pops);
    }

    /** Recursive descent from the left end: operator, left side, right side. */
    public static EvalResult recursive(String expression) {
        String[] tokens = expression.trim().split("\\s+");
        int[] pos = {0};
        int[] reads = {0};
        int[] pushes = {0};
        int[] pops = {0};
        int value = parse(tokens, pos, reads, pushes, pops);
        if (pos[0] != tokens.length) {
            throw new IllegalArgumentException("trailing tokens after " + pos[0]);
        }
        return new EvalResult(value, reads[0], pushes[0], pops[0], pushes[0] - pops[0]);
    }

    private static int parse(String[] tokens, int[] pos, int[] reads, int[] pushes, int[] pops) {
        if (pos[0] >= tokens.length) {
            throw new IllegalArgumentException("expression ends too early");
        }
        String token = tokens[pos[0]++];
        reads[0]++;
        if (isNumber(token)) {
            return Integer.parseInt(token);
        }
        int left = parse(tokens, pos, reads, pushes, pops);
        int right = parse(tokens, pos, reads, pushes, pops);
        pops[0] += 2;
        pushes[0]++;
        return apply(token, left, right);
    }

    static boolean isNumber(String token) {
        if (token.isEmpty()) {
            return false;
        }
        int start = token.charAt(0) == '-' ? 1 : 0;
        if (start == token.length()) {
            return false;
        }
        for (int i = start; i < token.length(); i++) {
            if (!Character.isDigit(token.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    static int apply(String operator, int left, int right) {
        switch (operator) {
            case "+": return left + right;
            case "-": return left - right;
            case "*": return left * right;
            case "/":
                if (right == 0) {
                    throw new ArithmeticException("division by zero");
                }
                return left / right;
            default:
                throw new IllegalArgumentException("unknown operator " + operator);
        }
    }
}
