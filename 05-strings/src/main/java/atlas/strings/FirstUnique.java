package atlas.strings;

import java.util.Map;
import java.util.Objects;

/** First globally unique value, returned as an original UTF-16 offset, or -1. */
public final class FirstUnique {
    private FirstUnique() { }

    /** Lowercase English only. Counting validates the full input before selection. */
    public static int lowercaseIndex(String text) {
        int[] counts = CharacterFrequencies.lowercase(text);
        for (int i = 0; i < text.length(); i++) {
            if (counts[text.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
    }

    /** Equality of individual UTF-16 units, not decoded characters. */
    public static int unitIndex(String text) {
        Map<Integer, Integer> counts = CharacterFrequencies.units(text);
        for (int i = 0; i < text.length(); i++) {
            if (counts.get((int) text.charAt(i)) == 1) return i;
        }
        return -1;
    }

    /** Java-decoded values. Unpaired surrogates remain individual numeric values. */
    public static int codePointOffset(String text) {
        Map<Integer, Integer> counts = CharacterFrequencies.codePoints(text);
        for (int offset = 0; offset < text.length();) {
            int value = text.codePointAt(offset);
            if (counts.get(value) == 1) return offset;
            offset += Character.charCount(value);
        }
        return -1;
    }

    /** Independent direct comparison baseline for the UTF-16 unit contract. */
    public static int unitIndexByRescanning(String text) {
        Objects.requireNonNull(text, "text");
        for (int i = 0; i < text.length(); i++) {
            int count = 0;
            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(i) == text.charAt(j)) count++;
            }
            if (count == 1) return i;
        }
        return -1;
    }
}
