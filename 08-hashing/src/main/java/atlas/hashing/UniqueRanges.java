package atlas.hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Distinct contiguous ranges over integer tokens or decoded Java code points. */
public final class UniqueRanges {
    private UniqueRanges() { }

    /** Half-open token offsets. Equal lengths retain the earliest start. */
    public record Range(int start, int end) {
        public int length() { return end - start; }
    }

    /** UTF-16 slice boundaries plus the number of decoded code points in it. */
    public record CodePointRange(int startUtf16, int endUtf16, int codePoints) { }

    private record Occurrence(int ordinal, int endUtf16) { }

    /** Fresh membership per start, with no state shared between candidates. */
    public static Range byFreshSets(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        int bestStart = 0, bestLength = 0;
        for (int start = 0; start < tokens.length; start++) {
            Set<Integer> live = new HashSet<>();
            for (int end = start; end < tokens.length; end++) {
                if (!live.add(tokens[end])) break;
                if (end - start + 1 > bestLength) {
                    bestStart = start;
                    bestLength = end - start + 1;
                }
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /** The map describes only live multiplicities, never expired history. */
    public static Range byFrequencies(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> live = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < tokens.length; right++) {
            int incoming = tokens[right];
            live.merge(incoming, 1, Integer::sum);
            // Before this arrival the range was distinct. Only incoming can repeat.
            while (live.get(incoming) > 1) {
                int outgoing = tokens[left++];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /** The map retains latest positions across the entire processed prefix. */
    public static Range byLastSeen(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> last = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < tokens.length; right++) {
            Integer previous = last.put(tokens[right], right);
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /**
     * Uses String.codePointAt semantics, including isolated surrogate units.
     * Does not normalize text or combine multiple points into graphemes.
     * No decoded array or copied candidate substring is retained.
     */
    public static CodePointRange byDecodedCodePoints(String text) {
        Objects.requireNonNull(text, "text");
        Map<Integer, Occurrence> last = new HashMap<>();
        int leftOrdinal = 0, leftUtf16 = 0, bestStart = 0, bestEnd = 0, bestLength = 0;
        int ordinal = 0;
        for (int offset = 0; offset < text.length(); ordinal++) {
            int point = text.codePointAt(offset);
            int end = offset + Character.charCount(point);
            Occurrence previous = last.put(point, new Occurrence(ordinal, end));
            if (previous != null && previous.ordinal() >= leftOrdinal) {
                leftOrdinal = previous.ordinal() + 1;
                leftUtf16 = previous.endUtf16();
            }
            int length = ordinal - leftOrdinal + 1;
            if (length > bestLength) {
                bestStart = leftUtf16;
                bestEnd = end;
                bestLength = length;
            }
            offset = end;
        }
        return new CodePointRange(bestStart, bestEnd, bestLength);
    }
}
