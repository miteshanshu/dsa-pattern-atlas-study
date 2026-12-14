package atlas.strings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Longest distinct contiguous range, with explicit UTF-16 or code-point units. */
public final class UniqueWindows {
    private UniqueWindows() { }

    /** Half-open UTF-16 offsets; equal lengths retain the earliest start. */
    public record Range(int start, int end) {
        public int length() { return end - start; }
    }

    public static Range bySet(String text) {
        Objects.requireNonNull(text, "text");
        Set<Character> live = new HashSet<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            char incoming = text.charAt(right);
            while (live.contains(incoming)) live.remove(text.charAt(left++));
            live.add(incoming);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    public static Range byLastSeen(String text) {
        Objects.requireNonNull(text, "text");
        Map<Character, Integer> last = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            Integer previous = last.put(text.charAt(right), right);
            // A repeat outside the live window must not move left backwards.
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /** O(n^4) reference: checks every pair in every candidate range. */
    public static Range byPairChecks(String text) {
        Objects.requireNonNull(text, "text");
        int bestStart = 0, bestLength = 0;
        for (int start = 0; start < text.length(); start++) {
            for (int end = start + 1; end <= text.length(); end++) {
                boolean distinct = true;
                for (int i = start; i < end && distinct; i++) {
                    for (int j = i + 1; j < end; j++) {
                        if (text.charAt(i) == text.charAt(j)) { distinct = false; break; }
                    }
                }
                if (distinct && end - start > bestLength) {
                    bestStart = start;
                    bestLength = end - start;
                }
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /** Length in decoded code points, not UTF-16 units or grapheme clusters. */
    public static int codePointLength(String text) {
        Objects.requireNonNull(text, "text");
        Map<Integer, Integer> last = new HashMap<>();
        int left = 0, position = 0, best = 0;
        for (int offset = 0; offset < text.length(); position++) {
            int point = text.codePointAt(offset);
            Integer previous = last.put(point, position);
            if (previous != null) left = Math.max(left, previous + 1);
            best = Math.max(best, position - left + 1);
            offset += Character.charCount(point);
        }
        return best;
    }
}
