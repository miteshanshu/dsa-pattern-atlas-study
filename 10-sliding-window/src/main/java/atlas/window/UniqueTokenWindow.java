package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Longest contiguous range of distinct int tokens, with earliest ties. */
public final class UniqueTokenWindow {
    private UniqueTokenWindow() { }

    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("range geometry");
        }
        public int length() { return end - start; }
    }

    /** Local shape checks do not prove that a user-created frame came from a scan. */
    public record Step(int right, int incoming, int previous, int leftBefore,
                       int leftAfter, Range best) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (right < 0 || previous < -1 || previous >= right || leftBefore < 0
                    || leftBefore > leftAfter || leftAfter > right || best.end() > right + 1L) {
                throw new IllegalArgumentException("step geometry");
            }
        }
        public int liveLength() { return right - leftAfter + 1; }
    }

    /** A separate set is rebuilt for each start; expected O(n squared) time. */
    public static Range quadratic(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Range best = new Range(0, 0);
        for (int start = 0; start < tokens.length; start++) {
            Set<Integer> seen = new HashSet<>();
            for (int end = start; end < tokens.length && seen.add(tokens[end]); end++) {
                if (end - start + 1 > best.length()) best = new Range(start, end + 1);
            }
        }
        return best;
    }

    /** The set is exact live membership, so expiry removes every skipped token. */
    public static Range bySet(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Set<Integer> live = new HashSet<>();
        int left = 0;
        Range best = new Range(0, 0);
        for (int right = 0; right < tokens.length; right++) {
            while (live.contains(tokens[right])) live.remove(tokens[left++]);
            live.add(tokens[right]);
            if (right - left + 1 > best.length()) best = new Range(left, right + 1);
        }
        return best;
    }

    public static Range byLastSeen(int[] tokens) {
        return scan(tokens, 0, null);
    }

    /** Cap limits retained frames only. Even cap zero scans the whole input. */
    public static List<Step> trace(int[] tokens, int cap) {
        Objects.requireNonNull(tokens, "tokens");
        if (cap < 0) throw new IllegalArgumentException("negative trace cap");
        List<Step> rows = new ArrayList<>();
        scan(tokens, cap, rows);
        return List.copyOf(rows);
    }

    private static Range scan(int[] tokens, int cap, List<Step> rows) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> last = new HashMap<>();
        int left = 0;
        Range best = new Range(0, 0);
        for (int right = 0; right < tokens.length; right++) {
            int before = left;
            Integer previous = last.put(tokens[right], right);
            // Historical positions before left cannot undo an earlier repair.
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > best.length()) best = new Range(left, right + 1);
            if (rows != null && rows.size() < cap) {
                rows.add(new Step(right, tokens[right], previous == null ? -1 : previous,
                        before, left, best));
            }
        }
        return best;
    }

    /** Token offsets count Unicode scalar values; source offsets count UTF-16 units. */
    public record TextRange(Range tokens, Range utf16) {
        public TextRange {
            Objects.requireNonNull(tokens, "tokens");
            Objects.requireNonNull(utf16, "utf16");
            if (utf16.length() < tokens.length() || (long) utf16.length() > 2L * tokens.length()) {
                throw new IllegalArgumentException("incompatible widths");
            }
        }
    }

    /** Rejects unpaired surrogates. Does not normalize or segment grapheme clusters. */
    public static TextRange codePoints(String text) {
        Objects.requireNonNull(text, "text");
        // Validate the full string before returning any answer or allocating projection arrays.
        int count = 0;
        for (int i = 0; i < text.length(); count++) {
            char ch = text.charAt(i++);
            if (Character.isHighSurrogate(ch)) {
                if (i == text.length() || !Character.isLowSurrogate(text.charAt(i++))) {
                    throw new IllegalArgumentException("unpaired high surrogate");
                }
            } else if (Character.isLowSurrogate(ch)) {
                throw new IllegalArgumentException("unpaired low surrogate");
            }
        }
        int[] points = new int[count];
        int[] offsets = new int[count];
        for (int i = 0, offset = 0; i < count; i++) {
            offsets[i] = offset;
            points[i] = text.codePointAt(offset);
            offset += Character.charCount(points[i]);
        }
        Range chosen = byLastSeen(points);
        int begin = chosen.start() == count ? text.length() : offsets[chosen.start()];
        int end = chosen.end() == count ? text.length() : offsets[chosen.end()];
        return new TextRange(chosen, new Range(begin, end));
    }
}
