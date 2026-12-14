package atlas.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;

/** Unit-cost replacements in uppercase A-Z text. Input strings are never changed. */
public final class ReplacementFrontier {
    private ReplacementFrontier() { }

    /** Half-open original offsets. Shape checks do not bind a range to a string. */
    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("range");
        }
        public int length() { return end - start; }
    }

    /** Actual edits returned by plan; manual construction checks shape, not source truth. */
    public record Plan(Range range, OptionalInt target, List<Integer> editIndices) {
        public Plan {
            Objects.requireNonNull(range, "range");
            Objects.requireNonNull(target, "target");
            editIndices = List.copyOf(editIndices);
            if (range.length() == 0) {
                if (range.start() != 0 || target.isPresent() || !editIndices.isEmpty()) {
                    throw new IllegalArgumentException("noncanonical empty plan");
                }
            } else if (target.isEmpty() || target.getAsInt() < 'A' || target.getAsInt() > 'Z') {
                throw new IllegalArgumentException("target");
            }
            int previous = -1;
            for (int index : editIndices) {
                if (index <= previous || index < range.start() || index >= range.end()) {
                    throw new IllegalArgumentException("edit order or bounds");
                }
                previous = index;
            }
        }
    }

    /** Post-repair scalar snapshot; target is the smallest letter tied for the live mode. */
    public record Step(int end, int left, char target, int maximum, int deficit,
                       int removed, Range best) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (left < 0 || end <= left || target < 'A' || target > 'Z'
                    || maximum < 1 || maximum > end - left
                    || deficit != end - left - maximum || removed < 0
                    || best.end() > end) throw new IllegalArgumentException("step");
        }
    }

    /** Retained prefix only. A cap never limits scanning or validation. */
    public record Trace(Range best, int processed, int removals, List<Step> steps) {
        public Trace {
            Objects.requireNonNull(best, "best");
            steps = List.copyOf(steps);
            if (processed < 0 || removals < 0 || removals > processed
                    || best.end() > processed || steps.size() > processed) {
                throw new IllegalArgumentException("trace shape");
            }
        }
    }

    private static void validate(String text, int budget) {
        Objects.requireNonNull(text, "text");
        if (budget < 0) throw new IllegalArgumentException("negative budget");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 'A' || c > 'Z') throw new IllegalArgumentException("expected A-Z");
        }
    }

    private static int mode(int[] counts) {
        int winner = 0;
        for (int i = 1; i < 26; i++) {
            if (counts[i] > counts[winner]) winner = i;
        }
        return winner;
    }

    private static boolean improves(int start, int end, Range best) {
        int length = end - start;
        return length > best.length() || (length == best.length() && start < best.start());
    }

    /** O(n squared + 26n) reference with a fresh running histogram for each start. */
    public static Range quadratic(String text, int budget) {
        validate(text, budget);
        Range best = new Range(0, 0);
        for (int start = 0; start < text.length(); start++) {
            int[] counts = new int[26];
            int maximum = 0;
            for (int end = start + 1; end <= text.length(); end++) {
                maximum = Math.max(maximum, ++counts[text.charAt(end - 1) - 'A']);
                if (end - start - maximum > budget) break;
                if (improves(start, end, best)) best = new Range(start, end);
                if (end == text.length()) break; // Never increment Integer.MAX_VALUE.
            }
        }
        return best;
    }

    /** O(26n) target-first derivation: every other letter is one invalid unit. */
    public static Range byFixedTargets(String text, int budget) {
        validate(text, budget);
        Range best = new Range(0, 0);
        for (char target = 'A'; target <= 'Z'; target++) {
            int left = 0, changes = 0;
            for (int right = 0; right < text.length(); right++) {
                if (text.charAt(right) != target) changes++;
                while (changes > budget) {
                    if (text.charAt(left++) != target) changes--;
                }
                int end = right + 1;
                if (improves(left, end, best)) best = new Range(left, end);
            }
        }
        return best;
    }

    /** Earliest longest genuinely feasible range. O(26n) time, O(26) live space. */
    public static Range exact(String text, int budget) {
        return trace(text, budget, 0).best();
    }

    public static Trace trace(String text, int budget, int cap) {
        validate(text, budget);
        if (cap < 0) throw new IllegalArgumentException("negative cap");
        int[] counts = new int[26];
        int left = 0, removals = 0;
        Range best = new Range(0, 0);
        List<Step> steps = new ArrayList<>();
        for (int right = 0; right < text.length(); right++) {
            counts[text.charAt(right) - 'A']++;
            int target = mode(counts), removed = 0;
            int end = right + 1;
            while (end - left - counts[target] > budget) {
                counts[text.charAt(left++) - 'A']--;
                removed++;
                target = mode(counts);
            }
            removals += removed;
            if (improves(left, end, best)) best = new Range(left, end);
            if (steps.size() < cap) {
                steps.add(new Step(end, left, (char) ('A' + target), counts[target],
                        end - left - counts[target], removed, best));
            }
        }
        return new Trace(best, text.length(), removals, steps);
    }

    /** Minimal edits for the chosen range, not an instruction to mutate the input. */
    public static Plan plan(String text, int budget) {
        Range best = exact(text, budget);
        if (best.length() == 0) return new Plan(best, OptionalInt.empty(), List.of());
        int[] counts = new int[26];
        for (int i = best.start(); i < best.end(); i++) counts[text.charAt(i) - 'A']++;
        char target = (char) ('A' + mode(counts));
        List<Integer> edits = new ArrayList<>();
        for (int i = best.start(); i < best.end(); i++) {
            if (text.charAt(i) != target) edits.add(i);
        }
        return new Plan(best, OptionalInt.of(target), edits);
    }

    /** O(n) length only; its final live positions need not form a feasible range. */
    public static int historicalLength(String text, int budget) {
        validate(text, budget);
        int[] counts = new int[26];
        int left = 0, high = 0;
        for (int right = 0; right < text.length(); right++) {
            high = Math.max(high, ++counts[text.charAt(right) - 'A']);
            if (right + 1 - left - high > budget) counts[text.charAt(left++) - 'A']--;
        }
        return text.length() - left;
    }
}
