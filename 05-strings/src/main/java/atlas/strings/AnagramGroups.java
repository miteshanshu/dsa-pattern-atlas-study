package atlas.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Group order follows first occurrence; member order follows input order. */
public final class AnagramGroups {
    private AnagramGroups() { }

    /** Lowercase English only. Empty strings and an empty input array are valid. */
    public static List<List<String>> lowercaseFrequency(String[] words) {
        requireWords(words);
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) < 'a' || word.charAt(i) > 'z') {
                    throw new IllegalArgumentException("Expected lowercase English");
                }
            }
        }
        Map<FrequencyKey, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            FrequencyKey key = new FrequencyKey(word);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    /** Exact UTF-16 unit multisets. No case folding or normalization. */
    public static List<List<String>> sortedUnits(String[] words) {
        requireWords(words);
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] units = word.toCharArray();
            Arrays.sort(units);
            String key = new String(units);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    /** Java-decoded value multisets, including unpaired surrogates as individual values. */
    public static List<List<String>> sortedCodePoints(String[] words) {
        requireWords(words);
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            int[] points = word.codePoints().toArray();
            Arrays.sort(points);
            StringBuilder encoded = new StringBuilder();
            for (int point : points) encoded.append(point).append('#');
            String key = encoded.toString();
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    /** Slow baseline. Match unused units against one representative per existing group. */
    public static List<List<String>> pairwiseUnits(String[] words) {
        requireWords(words);
        List<List<String>> groups = new ArrayList<>();
        for (String word : words) {
            List<String> target = null;
            for (List<String> group : groups) {
                if (sameUnits(word, group.get(0))) { target = group; break; }
            }
            if (target == null) { target = new ArrayList<>(); groups.add(target); }
            target.add(word);
        }
        return groups;
    }

    private static boolean sameUnits(String first, String second) {
        if (first.length() != second.length()) return false;
        boolean[] used = new boolean[second.length()];
        for (int i = 0; i < first.length(); i++) {
            int match = -1;
            for (int j = 0; j < second.length(); j++) {
                if (!used[j] && first.charAt(i) == second.charAt(j)) { match = j; break; }
            }
            if (match < 0) return false;
            used[match] = true;
        }
        return true;
    }

    private static void requireWords(String[] words) {
        Objects.requireNonNull(words, "words");
        for (String word : words) Objects.requireNonNull(word, "word");
    }

    /** Counts never escape or change after construction. Hash collisions still use equals. */
    private static final class FrequencyKey {
        private final int[] counts = new int[26];
        private final int hash;
        FrequencyKey(String word) {
            for (int i = 0; i < word.length(); i++) counts[word.charAt(i) - 'a']++;
            hash = Arrays.hashCode(counts);
        }
        @Override public int hashCode() { return hash; }
        @Override public boolean equals(Object other) {
            return other instanceof FrequencyKey key && Arrays.equals(counts, key.counts);
        }
    }
}
