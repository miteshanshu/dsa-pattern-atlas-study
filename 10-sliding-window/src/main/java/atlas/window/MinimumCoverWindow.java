package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Multiset cover by Java code points, not graphemes or UTF-16 units. */
public final class MinimumCoverWindow {
    private MinimumCoverWindow() { }
    /** Code-point coordinates choose the optimum; UTF-16 coordinates slice the source. */
    public record Range(int startCodePoint, int endCodePoint, int startUtf16, int endUtf16) {
        public Range {
            if (startCodePoint < 0 || endCodePoint < startCodePoint || startUtf16 < 0
                    || endUtf16 < startUtf16 || startUtf16 < startCodePoint
                    || endUtf16 - startUtf16 < endCodePoint - startCodePoint)
                throw new IllegalArgumentException("Invalid coordinates");
        }
        public int lengthCodePoints() { return endCodePoint - startCodePoint; }
    }
    /** A candidate is recorded before removing its leftmost token. */
    public record Candidate(int rightExclusive, int left, int satisfiedTypes, int requiredTypes,
                            Range range, boolean improvesBest) { }
    private record Input(int[] source, int[] target, int[] offsets) { }
    private record Scan(Optional<Range> best, List<Candidate> candidates) { }

    private static Input decode(String source, String target) {
        Objects.requireNonNull(source, "source"); Objects.requireNonNull(target, "target");
        int[] a = source.codePoints().toArray(), b = target.codePoints().toArray();
        int[] offsets = new int[a.length + 1];
        for (int i = 0; i < a.length; i++) offsets[i + 1] = offsets[i] + Character.charCount(a[i]);
        return new Input(a, b, offsets);
    }
    private static Map<Integer,Integer> requirements(int[] target) {
        Map<Integer,Integer> result = new HashMap<>();
        for (int token : target) result.merge(token, 1, Integer::sum);
        return result;
    }
    private static Range range(Input in, int start, int end) {
        return new Range(start, end, in.offsets[start], in.offsets[end]);
    }
    public static Optional<Range> shortest(String source, String target) {
        return formed(decode(source, target), 0).best;
    }
    /** Missing counts copies; formed counts satisfied distinct requirements. */
    public static Optional<Range> byMissingCopies(String source, String target) {
        Input in = decode(source, target);
        if (in.target.length == 0) return Optional.of(range(in, 0, 0));
        Map<Integer,Integer> deficit = requirements(in.target);
        int missing = in.target.length, left = 0, bestStart = -1, bestEnd = 0;
        for (int right = 0; right < in.source.length; right++) {
            int token = in.source[right]; Integer before = deficit.get(token);
            if (before != null) {
                if (before > 0) missing--;
                deficit.put(token, before - 1);
            }
            while (missing == 0) {
                if (bestStart < 0 || right + 1 - left < bestEnd - bestStart) {
                    bestStart = left; bestEnd = right + 1;
                }
                token = in.source[left++]; before = deficit.get(token);
                if (before != null) {
                    deficit.put(token, before + 1);
                    if (before == 0) missing++;
                }
            }
        }
        return bestStart < 0 ? Optional.empty() : Optional.of(range(in, bestStart, bestEnd));
    }
    /** Restart for every start and scan the required keys for coverage. */
    public static Optional<Range> quadratic(String source, String target) {
        Input in = decode(source, target);
        if (in.target.length == 0) return Optional.of(range(in, 0, 0));
        Map<Integer,Integer> need = requirements(in.target);
        int bestStart = -1, bestEnd = 0;
        for (int left = 0; left < in.source.length; left++) {
            Map<Integer,Integer> have = new HashMap<>();
            for (int right = left; right < in.source.length; right++) {
                if (need.containsKey(in.source[right])) have.merge(in.source[right], 1, Integer::sum);
                boolean covered = true;
                for (var entry : need.entrySet()) {
                    if (have.getOrDefault(entry.getKey(), 0) < entry.getValue()) { covered = false; break; }
                }
                if (covered) {
                    if (bestStart < 0 || right + 1 - left < bestEnd - bestStart) {
                        bestStart = left; bestEnd = right + 1;
                    }
                    break;
                }
            }
        }
        return bestStart < 0 ? Optional.empty() : Optional.of(range(in, bestStart, bestEnd));
    }
    /** Cap bounds retained candidates, not processing or final answer quality. */
    public static List<Candidate> trace(String source, String target, int cap) {
        if (cap < 0) throw new IllegalArgumentException("Negative trace cap");
        return formed(decode(source, target), cap).candidates;
    }
    private static Scan formed(Input in, int cap) {
        if (in.target.length == 0) return new Scan(Optional.of(range(in, 0, 0)), List.of());
        Map<Integer,Integer> need = requirements(in.target), have = new HashMap<>();
        int satisfied = 0, required = need.size(), left = 0, bestStart = -1, bestEnd = 0;
        List<Candidate> trace = new ArrayList<>();
        for (int right = 0; right < in.source.length; right++) {
            int token = in.source[right]; Integer goal = need.get(token);
            if (goal != null) {
                int count = have.merge(token, 1, Integer::sum);
                if (count == goal) satisfied++;
            }
            while (satisfied == required) {
                boolean improves = bestStart < 0 || right + 1 - left < bestEnd - bestStart;
                if (improves) { bestStart = left; bestEnd = right + 1; }
                if (trace.size() < cap) trace.add(new Candidate(right + 1, left, satisfied, required,
                        range(in, left, right + 1), improves));
                token = in.source[left++]; goal = need.get(token);
                if (goal != null) {
                    int count = have.get(token);
                    if (count == goal) satisfied--;
                    if (count == 1) have.remove(token); else have.put(token, count - 1);
                }
            }
        }
        Optional<Range> best = bestStart < 0 ? Optional.empty() : Optional.of(range(in, bestStart, bestEnd));
        return new Scan(best, List.copyOf(trace));
    }
}
