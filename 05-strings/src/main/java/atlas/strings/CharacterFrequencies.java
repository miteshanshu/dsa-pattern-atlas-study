package atlas.strings;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Exact counts. No normalization, case folding or grapheme segmentation. */
public final class CharacterFrequencies {
    private CharacterFrequencies() { }

    /** Fresh 26-slot table, indexed by lowercase English letter minus 'a'. */
    public static int[] lowercase(String text) {
        Objects.requireNonNull(text, "text");
        int[] counts = new int[26];
        for (int i = 0; i < text.length(); i++) {
            char value = text.charAt(i);
            if (value < 'a' || value > 'z') {
                throw new IllegalArgumentException("Expected lowercase English letters");
            }
            counts[value - 'a']++;
        }
        return counts;
    }

    /** Fresh mutable map in first-seen UTF-16 unit order; absent values have no entry. */
    public static Map<Integer, Integer> units(String text) {
        Objects.requireNonNull(text, "text");
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) add(counts, text.charAt(i));
        return counts;
    }

    /** Java-decoded values, including unpaired surrogates as individual numeric values. */
    public static Map<Integer, Integer> codePoints(String text) {
        Objects.requireNonNull(text, "text");
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < text.length();) {
            int value = text.codePointAt(i);
            add(counts, value);
            i += Character.charCount(value);
        }
        return counts;
    }

    /** Baseline: for each newly seen unit, rescan the entire string for its count. */
    public static Map<Integer, Integer> unitsByRescanning(String text) {
        Objects.requireNonNull(text, "text");
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) {
            int value = text.charAt(i);
            if (counts.containsKey(value)) continue;
            int count = 0;
            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(j) == value) count++;
            }
            counts.put(value, count);
        }
        return counts;
    }

    /** Supply must cover every demand occurrence. Both complete alphabets are checked. */
    public static boolean canConstructLowercase(String demand, String supply) {
        int[] needed = lowercase(demand);
        int[] available = lowercase(supply);
        for (int i = 0; i < 26; i++) if (needed[i] > available[i]) return false;
        return true;
    }

    private static void add(Map<Integer, Integer> counts, int value) {
        counts.put(value, counts.getOrDefault(value, 0) + 1);
    }
}
