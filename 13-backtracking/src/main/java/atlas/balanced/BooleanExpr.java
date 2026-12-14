package atlas.balanced;

/**
 * Parsing A Boolean Expression (LeetCode 1106): one walk over the text. A letter is its own value, a not
 * reads one inner expression, and an and or an or reads the inner expressions separated by commas, so
 * the bracket nesting is the only state the walk carries besides its position.
 */
public final class BooleanExpr {
    private BooleanExpr() { }

    private int at;

    public static boolean parse(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("expression must not be empty");
        }
        BooleanExpr reader = new BooleanExpr();
        boolean value = reader.value(expression);
        if (reader.at != expression.length()) {
            throw new IllegalArgumentException("the text has characters left over");
        }
        return value;
    }

    private boolean value(String text) {
        char letter = text.charAt(at);
        if (letter == 't') {
            at++;
            return true;
        }
        if (letter == 'f') {
            at++;
            return false;
        }
        at += 2;
        if (letter == '!') {
            boolean inner = value(text);
            at++;
            return !inner;
        }
        boolean result = letter == '&';
        boolean first = true;
        while (true) {
            boolean inner = value(text);
            result = first ? inner : (letter == '&' ? result && inner : result || inner);
            first = false;
            char next = text.charAt(at);
            at++;
            if (next == ')') {
                return result;
            }
        }
    }
}
