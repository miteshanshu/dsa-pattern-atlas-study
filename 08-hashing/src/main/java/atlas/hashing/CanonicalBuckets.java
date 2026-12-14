package atlas.hashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Stable groups of original indices for lowercase-English anagram equivalence. */
public final class CanonicalBuckets {
    private CanonicalBuckets() { }

    /** The full immutable vector is the key. The numeric hash only locates candidates. */
    public static final class Signature {
        private final int[] counts;
        private final int hash;

        private Signature(String word) {
            counts = new int[26];
            for (int i = 0; i < word.length(); i++) counts[word.charAt(i) - 'a']++;
            hash = Arrays.hashCode(counts);
        }

        public static Signature of(String word) {
            validateWord(word);
            return new Signature(word);
        }

        public int[] counts() { return counts.clone(); }
        @Override public int hashCode() { return hash; }
        @Override public boolean equals(Object other) {
            return other instanceof Signature signature && Arrays.equals(counts, signature.counts);
        }
    }

    public static List<List<Integer>> byCounts(String[] words) {
        validate(words);
        Map<Signature, List<Integer>> groups = new LinkedHashMap<>();
        for (int i = 0; i < words.length; i++) {
            Signature key = new Signature(words[i]);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(i);
        }
        return freeze(new ArrayList<>(groups.values()));
    }

    public static List<List<Integer>> bySortedLetters(String[] words) {
        validate(words);
        Map<String, List<Integer>> groups = new LinkedHashMap<>();
        for (int i = 0; i < words.length; i++) {
            char[] copy = words[i].toCharArray();
            Arrays.sort(copy);
            String key = new String(copy);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(i);
        }
        return freeze(new ArrayList<>(groups.values()));
    }

    /** Independent direct matching baseline. Each occurrence consumes one unused position. */
    public static List<List<Integer>> byRepresentatives(String[] words) {
        validate(words);
        List<List<Integer>> groups = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            List<Integer> destination = null;
            for (List<Integer> group : groups) {
                if (sameLetters(words[i], words[group.get(0)])) {
                    destination = group;
                    break;
                }
            }
            if (destination == null) {
                destination = new ArrayList<>();
                groups.add(destination);
            }
            destination.add(i);
        }
        return freeze(groups);
    }

    private static boolean sameLetters(String first, String second) {
        if (first.length() != second.length()) return false;
        boolean[] used = new boolean[second.length()];
        for (int i = 0; i < first.length(); i++) {
            int j = 0;
            while (j < second.length() && (used[j] || first.charAt(i) != second.charAt(j))) j++;
            if (j == second.length()) return false;
            used[j] = true;
        }
        return true;
    }

    private static List<List<Integer>> freeze(List<List<Integer>> groups) {
        List<List<Integer>> result = new ArrayList<>(groups.size());
        for (List<Integer> group : groups) result.add(List.copyOf(group));
        return List.copyOf(result);
    }

    private static void validate(String[] words) {
        Objects.requireNonNull(words, "words");
        for (String word : words) validateWord(word);
    }

    private static void validateWord(String word) {
        Objects.requireNonNull(word, "word");
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) < 'a' || word.charAt(i) > 'z') {
                throw new IllegalArgumentException("Expected lowercase English letters");
            }
        }
    }
}
