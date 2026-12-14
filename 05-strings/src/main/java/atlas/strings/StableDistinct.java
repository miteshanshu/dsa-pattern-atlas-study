package atlas.strings;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Keeps first occurrences in input order. No sorting or normalization. */
public final class StableDistinct {
    private StableDistinct() { }

    /** Individual UTF-16 units. Output may form different surrogate pairs. */
    public static String unitsWithSet(String text) {
        Objects.requireNonNull(text, "text");
        Set<Character> seen = new HashSet<>();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (seen.add(unit)) result.append(unit);
        }
        return result.toString();
    }

    /** Direct-address membership over all 65536 possible UTF-16 units. */
    public static String unitsWithFlags(String text) {
        Objects.requireNonNull(text, "text");
        boolean[] seen = new boolean[Character.MAX_VALUE + 1];
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (!seen[unit]) {
                seen[unit] = true;
                result.append(unit);
            }
        }
        return result.toString();
    }

    /** Lowercase English only; rejects every other unit, including late ones. */
    public static String lowercaseWithFlags(String text) {
        Objects.requireNonNull(text, "text");
        boolean[] seen = new boolean[26];
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (unit < 'a' || unit > 'z') {
                throw new IllegalArgumentException("lowercase English required");
            }
            int index = unit - 'a';
            if (!seen[index]) {
                seen[index] = true;
                result.append(unit);
            }
        }
        return result.toString();
    }

    /** Equality of Java-decoded values; does not segment grapheme clusters. */
    public static String codePointsWithSet(String text) {
        Objects.requireNonNull(text, "text");
        Set<Integer> seen = new HashSet<>();
        StringBuilder result = new StringBuilder();
        for (int offset = 0; offset < text.length();) {
            int value = text.codePointAt(offset);
            if (seen.add(value)) result.appendCodePoint(value);
            offset += Character.charCount(value);
        }
        return result.toString();
    }

    /** Checks the original prefix, with no membership table. */
    public static String unitsByPrefixScan(String text) {
        Objects.requireNonNull(text, "text");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            boolean earlier = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    earlier = true;
                    break;
                }
            }
            if (!earlier) result.append(text.charAt(i));
        }
        return result.toString();
    }
}
