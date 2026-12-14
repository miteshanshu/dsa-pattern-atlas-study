package atlas.strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Exact ASCII bracket grammar, not a parser that skips ordinary text. */
public final class BracketValidation {
    private BracketValidation() { }

    /** Repeated adjacent-pair deletion baseline. Empty input is valid. */
    public static boolean byDeletion(String value) {
        Objects.requireNonNull(value, "value");
        for (int i = 0; i < value.length(); i++) if (!isBracket(value.charAt(i))) return false;
        StringBuilder pending = new StringBuilder(value);
        boolean changed;
        do {
            changed = false;
            for (int i = 0; i + 1 < pending.length(); i++) {
                if (closer(pending.charAt(i)) == pending.charAt(i + 1)) {
                    pending.delete(i, i + 2);
                    changed = true;
                    break;
                }
            }
        } while (changed);
        return pending.length() == 0;
    }

    /** Top of the stack is the next required closing bracket. */
    public static boolean byDeque(String value) {
        Objects.requireNonNull(value, "value");
        Deque<Character> expected = new ArrayDeque<>();
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            char required = closer(current);
            if (required != 0) expected.push(required);
            else {
                if (!isClosing(current) || expected.isEmpty() || expected.pop() != current) return false;
            }
        }
        return expected.isEmpty();
    }

    /** Primitive-array stack variant. Allocation uses the full input length. */
    public static boolean byArray(String value) {
        Objects.requireNonNull(value, "value");
        char[] expected = new char[value.length()];
        int size = 0;
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            char required = closer(current);
            if (required != 0) expected[size++] = required;
            else if (!isClosing(current) || size == 0 || expected[--size] != current) return false;
        }
        return size == 0;
    }

    /** Removes the outer pair of each primitive single-type valid parentheses block. */
    public static String removeOuter(String value) {
        Objects.requireNonNull(value, "value");
        int depth = 0;
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            if (current == '(') {
                if (depth > 0) output.append(current);
                depth++;
            } else if (current == ')') {
                if (depth == 0) throw new IllegalArgumentException("unmatched closing parenthesis");
                depth--;
                if (depth > 0) output.append(current);
            } else throw new IllegalArgumentException("only round parentheses supported");
        }
        if (depth != 0) throw new IllegalArgumentException("unmatched opening parenthesis");
        return output.toString();
    }

    private static char closer(char value) {
        return switch (value) { case '(' -> ')'; case '[' -> ']'; case '{' -> '}'; default -> 0; };
    }
    private static boolean isClosing(char value) { return value == ')' || value == ']' || value == '}'; }
    private static boolean isBracket(char value) { return closer(value) != 0 || isClosing(value); }
}
