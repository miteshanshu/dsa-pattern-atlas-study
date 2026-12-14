package atlas.strings;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Minimum multiset cover, measured in UTF-16 code units, with earliest-start ties. */
public final class MinimumWindows {
    private MinimumWindows() { }

    /** Half-open offsets into the original source string. */
    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("invalid range");
        }
        public int length() { return end - start; }
    }

    private static Map<Character, Integer> requirements(String target) {
        Map<Character, Integer> needed = new HashMap<>();
        for (int i = 0; i < target.length(); i++) needed.merge(target.charAt(i), 1, Integer::sum);
        return needed;
    }

    /** Expected O(source.length + target.length) map work, O(distinct target units) state. */
    public static Optional<Range> byDeficitMap(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (target.isEmpty()) return Optional.of(new Range(0, 0));
        if (target.length() > source.length()) return Optional.empty();
        Map<Character, Integer> deficit = requirements(target);
        int missing = target.length(), left = 0;
        int bestStart = -1, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < source.length(); right++) {
            char incoming = source.charAt(right);
            Integer before = deficit.get(incoming);
            if (before != null) {
                if (before > 0) missing--;
                deficit.put(incoming, before - 1);
            }
            while (missing == 0) {
                int length = right - left + 1;
                if (bestStart < 0 || length < bestLength) { bestStart = left; bestLength = length; }
                char outgoing = source.charAt(left++);
                before = deficit.get(outgoing);
                if (before != null) {
                    deficit.put(outgoing, before + 1);
                    // A zero becomes one: the removed copy was necessary.
                    if (before == 0) missing++;
                }
            }
        }
        return bestStart < 0 ? Optional.empty()
                : Optional.of(new Range(bestStart, bestStart + bestLength));
    }

    /** Restart at every left boundary. Expected O(m^2+n) work after the length guard. */
    public static Optional<Range> byRestarting(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (target.isEmpty()) return Optional.of(new Range(0, 0));
        if (target.length() > source.length()) return Optional.empty();
        Map<Character, Integer> needed = requirements(target);
        int bestStart = -1, bestLength = Integer.MAX_VALUE;
        for (int start = 0; start < source.length(); start++) {
            Map<Character, Integer> deficit = new HashMap<>(needed);
            int missing = target.length();
            for (int end = start; end < source.length(); end++) {
                char unit = source.charAt(end);
                Integer before = deficit.get(unit);
                if (before != null) {
                    if (before > 0) missing--;
                    deficit.put(unit, before - 1);
                }
                if (missing == 0) {
                    if (bestStart < 0 || end - start + 1 < bestLength) {
                        bestStart = start;
                        bestLength = end - start + 1;
                    }
                    break; // Longer ranges with this start cannot improve the answer.
                }
            }
        }
        return bestStart < 0 ? Optional.empty()
                : Optional.of(new Range(bestStart, bestStart + bestLength));
    }

    /** Whole-source multiset coverage, not a claim about order or minimum length. */
    public static boolean covers(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        Map<Character, Integer> available = requirements(source);
        for (int i = 0; i < target.length(); i++) {
            char unit = target.charAt(i);
            int count = available.getOrDefault(unit, 0);
            if (count == 0) return false;
            available.put(unit, count - 1);
        }
        return true;
    }

    /** No match and an empty target both produce an empty string; range API distinguishes them. */
    public static String minimumSubstring(String source, String target) {
        return byDeficitMap(source, target).map(r -> source.substring(r.start(), r.end())).orElse("");
    }
}
