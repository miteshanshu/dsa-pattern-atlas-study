package atlas.strings;

import java.util.Objects;

/** Sequential scans with an explicit unit and alphabet contract. */
public final class StringTraversal {
    private StringTraversal() { }

    public static int countCodeUnit(String text, char target) {
        Objects.requireNonNull(text, "text");
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) count++;
        }
        return count;
    }

    /** Unpaired surrogates are visited once, as their own numeric values. */
    public static int countCodePoint(String text, int target) {
        Objects.requireNonNull(text, "text");
        if (!Character.isValidCodePoint(target)) {
            throw new IllegalArgumentException("target outside Java code point range");
        }
        int count = 0;
        for (int offset = 0; offset < text.length(); ) {
            int value = text.codePointAt(offset);
            if (value == target) count++;
            offset += Character.charCount(value);
        }
        return count;
    }

    /** Changes only ASCII A..Z. Every other code unit is retained unchanged. */
    public static String lowerAscii(String text) {
        Objects.requireNonNull(text, "text");
        char[] output = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            char value = text.charAt(i);
            output[i] = value >= 'A' && value <= 'Z'
                    ? (char) (value + ('a' - 'A')) : value;
        }
        return new String(output);
    }

    /** English letters and literal spaces only. Empty/all-space input gives zero. */
    public static int lastWordLengthAscii(String text) {
        Objects.requireNonNull(text, "text");
        int current = 0;
        int last = 0;
        for (int i = 0; i < text.length(); i++) {
            char value = text.charAt(i);
            if (value == ' ') {
                current = 0;
            } else if ((value >= 'a' && value <= 'z')
                    || (value >= 'A' && value <= 'Z')) {
                current++;
                last = current;
            } else {
                throw new IllegalArgumentException("expected English letters and spaces");
            }
        }
        return last;
    }
}
