package atlas.strings;

import java.util.Objects;

/** Decimal prefix parsing with explicit ASCII rules and saturated int results. */
public final class IntegerParsing {
    private IntegerParsing() { }

    /** Index-based baseline. The long accumulator never exceeds 2147483648. */
    public static int atoiIndexed(String text) {
        Objects.requireNonNull(text, "text");
        int index = 0;
        while (index < text.length() && text.charAt(index) == ' ') index++;
        boolean negative = false;
        if (index < text.length() && (text.charAt(index) == '+' || text.charAt(index) == '-')) {
            negative = text.charAt(index++) == '-';
        }
        long limit = negative ? 2147483648L : Integer.MAX_VALUE;
        long magnitude = 0;
        while (index < text.length()) {
            char current = text.charAt(index++);
            if (current < '0' || current > '9') break;
            int digit = current - '0';
            if (magnitude > (limit - digit) / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            magnitude = magnitude * 10 + digit;
        }
        return negative ? (int) -magnitude : (int) magnitude;
    }

    private enum State { LEADING, NUMBER }

    /** State-machine parser using only int arithmetic and negative accumulation. */
    public static int atoiStateMachine(String text) {
        Objects.requireNonNull(text, "text");
        State state = State.LEADING;
        boolean negative = false;
        int result = 0;
        int limit = -Integer.MAX_VALUE;
        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            if (state == State.LEADING) {
                if (current == ' ') continue;
                state = State.NUMBER;
                if (current == '+' || current == '-') {
                    negative = current == '-';
                    limit = negative ? Integer.MIN_VALUE : -Integer.MAX_VALUE;
                    continue;
                }
            }
            if (current < '0' || current > '9') break;
            int digit = current - '0';
            if (result < limit / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result *= 10;
            if (result < limit + digit) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result -= digit;
        }
        return negative ? result : -result;
    }

    /** Reverses signed decimal digits, returning zero on overflow, without long. */
    public static int reverseChecked(int value) {
        int reversed = 0;
        while (value != 0) {
            int digit = value % 10;
            value /= 10;
            if (reversed > Integer.MAX_VALUE / 10
                    || (reversed == Integer.MAX_VALUE / 10 && digit > 7)
                    || reversed < Integer.MIN_VALUE / 10
                    || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
            reversed = reversed * 10 + digit;
        }
        return reversed;
    }
}
