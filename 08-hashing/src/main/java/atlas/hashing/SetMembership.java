package atlas.hashing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Equality-based membership, with the earlier map owning bucket mechanics. */
public final class SetMembership {
    private SetMembership() { }
    private static <E> List<E> frozen(List<? extends E> values) {
        return Collections.unmodifiableList(new ArrayList<>(values));
    }
    public record State<E>(int capacity, int size, List<List<E>> buckets) {
        public State {
            List<List<E>> detached = new ArrayList<>();
            for (List<E> bucket : buckets) detached.add(frozen(bucket));
            buckets = frozen(detached);
        }
    }
    /** Equality must remain stable; null is a permitted element. */
    public static final class LinearSet<E> {
        private final List<E> values = new ArrayList<>();
        public int size() { return values.size(); }
        public boolean contains(E value) {
            for (E old : values) if (Objects.equals(value, old)) return true;
            return false;
        }
        public boolean add(E value) {
            if (contains(value)) return false;
            values.add(value);
            return true;
        }
        public boolean remove(E value) {
            for (int i = 0; i < values.size(); i++) {
                if (Objects.equals(value, values.get(i))) {
                    values.remove(i);
                    return true;
                }
            }
            return false;
        }
        public List<E> snapshot() { return frozen(values); }
    }
    /** No iteration order, synchronization or worst-case constant-time promise. */
    public static final class ChainedSet<E> {
        private final MappingLookup.ChainedMap<E, Boolean> map;
        public ChainedSet() { this(4); }
        public ChainedSet(int capacity) { map = new MappingLookup.ChainedMap<>(capacity); }
        public int size() { return map.size(); }
        public int capacity() { return map.capacity(); }
        public boolean contains(E value) { return map.containsKey(value); }
        public boolean add(E value) { return !map.put(value, Boolean.TRUE).present(); }
        public boolean remove(E value) { return map.remove(value).present(); }
        public State<E> snapshot() {
            var state = map.snapshot();
            List<List<E>> buckets = new ArrayList<>();
            for (var bucket : state.buckets()) {
                List<E> elements = new ArrayList<>();
                for (var entry : bucket) elements.add(entry.key());
                buckets.add(elements);
            }
            return new State<>(state.capacity(), state.size(), buckets);
        }
        /** Delegates an expensive diagnostic, never part of ordinary operation cost. */
        public boolean invariantHolds() { return map.invariantHolds(); }
    }
    /** Output order comes from the input traversal, not the set's bucket order. */
    public static <E> List<E> firstOccurrences(List<? extends E> input) {
        Objects.requireNonNull(input, "input");
        ChainedSet<E> seen = new ChainedSet<>();
        List<E> result = new ArrayList<>();
        for (E value : input) if (seen.add(value)) result.add(value);
        return frozen(result);
    }
    /** Return one answer per query, including repeated and null queries. */
    public static <E> List<Boolean> membership(List<? extends E> values, List<? extends E> queries) {
        Objects.requireNonNull(values, "values");
        Objects.requireNonNull(queries, "queries");
        ChainedSet<E> index = new ChainedSet<>();
        for (E value : values) index.add(value);
        List<Boolean> result = new ArrayList<>();
        for (E query : queries) result.add(index.contains(query));
        return frozen(result);
    }
    public enum Action { ADD, REMOVE, CONTAINS }
    public record Operation(Action action, String element) {
        public Operation { Objects.requireNonNull(action, "action"); }
    }
    public record Step(Operation operation, boolean result, State<String> after) { }
    /** Owns the set; snapshots cost capacity plus live size per recorded step. */
    public static List<Step> trace(List<Operation> operations) {
        Objects.requireNonNull(operations, "operations");
        if (operations.size() > 48) throw new IllegalArgumentException("at most48operations");
        List<Operation> commands = List.copyOf(operations);
        ChainedSet<String> set = new ChainedSet<>();
        List<Step> result = new ArrayList<>();
        for (Operation op : commands) {
            boolean answer = switch (op.action()) {
                case ADD -> set.add(op.element());
                case REMOVE -> set.remove(op.element());
                case CONTAINS -> set.contains(op.element());
            };
            result.add(new Step(op, answer, set.snapshot()));
        }
        return List.copyOf(result);
    }
}
