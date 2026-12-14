package atlas.strings;

import java.util.Objects;

/** Public adapters enforce each official problem's distinct input contract. */
public final class BracketJudge {
    private BracketJudge() { }
    public static boolean isValid(String value) {
        Objects.requireNonNull(value, "value");
        if (value.length() < 1 || value.length() > 10000) throw new IllegalArgumentException("official length 1..10000 required");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c != '(' && c != ')' && c != '[' && c != ']' && c != '{' && c != '}') {
                throw new IllegalArgumentException("official six-bracket alphabet required");
            }
        }
        return BracketValidation.byDeque(value);
    }
    public static String removeOuterParentheses(String value) {
        Objects.requireNonNull(value, "value");
        if (value.length() < 1 || value.length() > 100000) throw new IllegalArgumentException("official length 1..100000 required");
        return BracketValidation.removeOuter(value);
    }
}
