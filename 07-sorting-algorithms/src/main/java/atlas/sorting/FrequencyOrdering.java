package atlas.sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Count first, freeze each distinct key, sort groups, then expand. */
public final class FrequencyOrdering {
    private FrequencyOrdering() { }
    public enum Direction { INCREASING, DECREASING }
    public enum Tie { VALUE_ASCENDING, VALUE_DESCENDING, FIRST_APPEARANCE }
    public record Group(int value, int count, int firstIndex) { }

    public static int[] sorted(int[] values, Direction direction, Tie tie) {
        return measured(values, direction, tie).values();
    }

    public static Result measured(int[] values, Direction direction, Tie tie) {
        Objects.requireNonNull(values, "values");
        Comparator<Group> order = comparator(direction, tie);
        Map<Integer, Group> counts = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            Group old = counts.get(values[i]);
            counts.put(values[i], old == null ? new Group(values[i], 1, i)
                    : new Group(old.value(), old.count() + 1, old.firstIndex()));
        }
        List<Group> groups = new ArrayList<>(counts.values());
        long[] comparisons = {0};
        groups.sort((a, b) -> { comparisons[0]++; return order.compare(a, b); });
        int[] result = new int[values.length];
        int next = 0;
        for (Group group : groups)
            for (int i = 0; i < group.count(); i++) result[next++] = group.value();
        return new Result(result, groups, comparisons[0]);
    }

    /** Comparator fields never change while sorting. No key subtraction or global reversal. */
    public static Comparator<Group> comparator(Direction direction, Tie tie) {
        Objects.requireNonNull(direction, "direction");
        Objects.requireNonNull(tie, "tie");
        return (a, b) -> {
            int frequency = direction == Direction.INCREASING
                    ? Integer.compare(a.count(), b.count()) : Integer.compare(b.count(), a.count());
            if (frequency != 0) return frequency;
            return switch (tie) {
                case VALUE_ASCENDING -> Integer.compare(a.value(), b.value());
                case VALUE_DESCENDING -> Integer.compare(b.value(), a.value());
                // Value fallback makes this public comparator deterministic even on fabricated groups.
                case FIRST_APPEARANCE -> {
                    int position = Integer.compare(a.firstIndex(), b.firstIndex());
                    yield position != 0 ? position : Integer.compare(a.value(), b.value());
                }
            };
        };
    }

    public record Result(int[] values, List<Group> groups, long comparisons) {
        public Result {
            values = values.clone();
            groups = List.copyOf(groups);
        }
        @Override public int[] values() { return values.clone(); }
    }

    /** Readable quadratic reference: recount each new value and insertion-sort distinct groups. */
    public static int[] quadratic(int[] values, Direction direction, Tie tie) {
        Objects.requireNonNull(values, "values");
        Comparator<Group> order = comparator(direction, tie);
        List<Group> groups = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            boolean seen = false;
            for (int j = 0; j < i; j++) if (values[j] == values[i]) { seen = true; break; }
            if (seen) continue;
            int count = 0;
            for (int value : values) if (value == values[i]) count++;
            Group group = new Group(values[i], count, i);
            int insertion = groups.size();
            groups.add(group);
            while (insertion > 0 && order.compare(groups.get(insertion - 1), group) > 0) {
                groups.set(insertion, groups.get(insertion - 1));
                insertion--;
            }
            groups.set(insertion, group);
        }
        int[] result = new int[values.length];
        int next = 0;
        for (Group group : groups)
            for (int i = 0; i < group.count(); i++) result[next++] = group.value();
        return result;
    }

    /** At most64input items; snapshots are groups after counting and after sorting, not each compare. */
    public static Trace trace(int[] values, Direction direction, Tie tie) {
        Objects.requireNonNull(values, "values");
        if (values.length > 64) throw new IllegalArgumentException("trace limit is 64 values");
        Result result = measured(values, direction, tie);
        List<Group> firstSeen = new ArrayList<>(result.groups());
        firstSeen.sort(Comparator.comparingInt(Group::firstIndex));
        return new Trace(firstSeen, result.groups());
    }
    public record Trace(List<Group> countedInFirstAppearanceOrder, List<Group> ranked) {
        public Trace {
            countedInFirstAppearanceOrder = List.copyOf(countedInFirstAppearanceOrder);
            ranked = List.copyOf(ranked);
        }
    }
}
