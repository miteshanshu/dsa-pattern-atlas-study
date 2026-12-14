package atlas.strings;

import java.util.Objects;

public final class IntegerParsingJudge {
    private IntegerParsingJudge() { }

    public static int myAtoi(String text) {
        Objects.requireNonNull(text, "text");
        if (text.length() > 200) throw new IllegalArgumentException("length exceeds 200");
        for (int index = 0; index < text.length(); index++) {
            char c = text.charAt(index);
            if (!(c >= 'a' && c <= 'z') && !(c >= 'A' && c <= 'Z')
                    && !(c >= '0' && c <= '9') && c != ' ' && c != '+' && c != '-' && c != '.') {
                throw new IllegalArgumentException("outside official ASCII alphabet");
            }
        }
        return IntegerParsing.atoiStateMachine(text);
    }

    public static int reverse(int value) {
        return IntegerParsing.reverseChecked(value);
    }
}
