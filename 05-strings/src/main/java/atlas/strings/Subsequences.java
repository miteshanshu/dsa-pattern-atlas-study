package atlas.strings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Order-preserving matching of UTF-16 code units. Null strings are rejected. */
public final class Subsequences {
    private Subsequences() {}

    public static boolean isSubsequence(String candidate, String text) {
        Objects.requireNonNull(candidate, "candidate");
        Objects.requireNonNull(text, "text");
        int matched = 0;
        for (int scanned = 0; scanned < text.length() && matched < candidate.length(); scanned++) {
            if (candidate.charAt(matched) == text.charAt(scanned)) matched++;
        }
        return matched == candidate.length();
    }

    /** Returns the earliest greedy embedding, or null if no embedding exists. */
    public static int[] embedding(String candidate, String text) {
        Objects.requireNonNull(candidate, "candidate");
        Objects.requireNonNull(text, "text");
        int[] positions = new int[candidate.length()];
        int matched = 0;
        for (int scanned = 0; scanned < text.length() && matched < candidate.length(); scanned++) {
            if (candidate.charAt(matched) == text.charAt(scanned)) positions[matched++] = scanned;
        }
        return matched == candidate.length() ? positions : null;
    }

    /** Immutable position lists for many candidates against one unchanged text. */
    public static final class Index {
        private final Map<Character, int[]> positions;

        public Index(String text) {
            Objects.requireNonNull(text, "text");
            Map<Character, List<Integer>> lists = new HashMap<>();
            for (int i = 0; i < text.length(); i++) {
                lists.computeIfAbsent(text.charAt(i), key -> new ArrayList<>()).add(i);
            }
            Map<Character, int[]> built = new HashMap<>();
            for (Map.Entry<Character, List<Integer>> row : lists.entrySet()) {
                int[] values = new int[row.getValue().size()];
                for (int i = 0; i < values.length; i++) values[i] = row.getValue().get(i);
                built.put(row.getKey(), values);
            }
            positions = Map.copyOf(built);
        }

        public boolean contains(String candidate) {
            Objects.requireNonNull(candidate, "candidate");
            int nextAllowed = 0;
            for (int i = 0; i < candidate.length(); i++) {
                int[] occurrences = positions.get(candidate.charAt(i));
                if (occurrences == null) return false;
                int at = firstAtLeast(occurrences, nextAllowed);
                if (at == occurrences.length) return false;
                nextAllowed = occurrences[at] + 1;
            }
            return true;
        }

        private static int firstAtLeast(int[] values, int target) {
            int low = 0, high = values.length;
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (values[mid] < target) low = mid + 1;
                else high = mid;
            }
            return low;
        }
    }
}
