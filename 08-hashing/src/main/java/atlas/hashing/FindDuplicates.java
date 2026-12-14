package atlas.hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/** Read-only integer input. Report order is part of each method's contract. */
public final class FindDuplicates {
    private FindDuplicates() { }
    public record Repeat(int value, int firstIndex, int repeatedIndex) { }
    public record Count(int value, int copies) { }

    /** Earliest repeated arrival, paired with its earliest previous position. */
    public static Optional<Repeat> firstByScan(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int right = 0; right < values.length; right++) {
            for (int left = 0; left < right; left++) {
                if (values[left] == values[right]) {
                    return Optional.of(new Repeat(values[right], left, right));
                }
            }
        }
        return Optional.empty();
    }
    /** Membership alone answers existence without retaining multiplicities. */
    public static boolean anyBySet(int[] values) {
        Objects.requireNonNull(values, "values");
        Set<Integer> seen = new HashSet<>();
        for (int value : values) if (!seen.add(value)) return true;
        return false;
    }
    /** A map retains the index that a plain membership set cannot return. */
    public static Optional<Repeat> firstByMap(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> first = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            Integer old = first.putIfAbsent(values[i], i);
            if (old != null) return Optional.of(new Repeat(values[i], old, i));
        }
        return Optional.empty();
    }
    /** Each repeated value once, ordered by its second arrival. */
    public static List<Integer> distinctRepeatedBySets(int[] values) {
        Objects.requireNonNull(values, "values");
        Set<Integer> seen = new HashSet<>();
        Set<Integer> reported = new HashSet<>();
        List<Integer> answer = new ArrayList<>();
        for (int value : values) {
            if (!seen.add(value) && reported.add(value)) answer.add(value);
        }
        return List.copyOf(answer);
    }
    /** Same second-arrival order, recording only the count transition 1 to 2. */
    public static List<Integer> distinctRepeatedByCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> counts = new HashMap<>();
        List<Integer> answer = new ArrayList<>();
        for (int value : values) {
            int next = counts.getOrDefault(value, 0) + 1;
            counts.put(value, next);
            if (next == 2) answer.add(value);
        }
        return List.copyOf(answer);
    }
    /** Final repeated counts, ordered by first arrival, not second arrival. */
    public static List<Count> repeatedCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int value : values) counts.merge(value, 1, Integer::sum);
        List<Count> answer = new ArrayList<>();
        for (var entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                answer.add(new Count(entry.getKey(), entry.getValue()));
            }
        }
        return List.copyOf(answer);
    }
}
