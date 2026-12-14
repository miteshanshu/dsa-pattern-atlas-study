package atlas.atprefixeval;

/**
 * Independent reference for a prefix expression: no stack and no descent over
 * shared code, only token spans. The span of a subtree is 1 for an operand and
 * 1 + span(left) + span(right) for an operator, so the two sides of the first
 * token can be split off and evaluated on their own.
 */
public final class PrefixOracle {
    private PrefixOracle() {}

    public static int value(String expression) {
        String[] tokens = expression.trim().split("\\s+");
        int end = span(tokens, 0);
        if (end != tokens.length) {
            throw new IllegalArgumentException("expression does not consume every token");
        }
        return eval(tokens, 0);
    }

    static int span(String[] tokens, int i) {
        if (i >= tokens.length) {
            throw new IllegalArgumentException("span past the end");
        }
        if (PrefixEvaluator.isNumber(tokens[i])) {
            return 1;
        }
        int leftStart = i + 1;
        int leftSpan = span(tokens, leftStart);
        int rightSpan = span(tokens, leftStart + leftSpan);
        return 1 + leftSpan + rightSpan;
    }

    static int eval(String[] tokens, int i) {
        if (PrefixEvaluator.isNumber(tokens[i])) {
            return Integer.parseInt(tokens[i]);
        }
        int leftStart = i + 1;
        int leftSpan = span(tokens, leftStart);
        int left = eval(tokens, leftStart);
        int right = eval(tokens, leftStart + leftSpan);
        return PrefixEvaluator.apply(tokens[i], left, right);
    }
}
