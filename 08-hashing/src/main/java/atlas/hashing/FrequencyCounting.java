package atlas.hashing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Exact multiplicities. No order, concurrency or bounded-latency promise. */
public final class FrequencyCounting {
    private FrequencyCounting() { }
    private static void positive(long copies) {
        if (copies <= 0) throw new IllegalArgumentException("copies must be positive");
    }
    /** Equality and hashing of keys must stay stable. Null is a valid key. */
    public static final class Sparse<E> {
        private final Map<E, Long> counts = new HashMap<>();
        private long total;
        public long count(E key) { return counts.getOrDefault(key, 0L); }
        public long total() { return total; }
        public int distinct() { return counts.size(); }
        public long add(E key) { return add(key, 1); }
        public long add(E key, long copies) {
            positive(copies);
            long nextCount = Math.addExact(count(key), copies);
            long nextTotal = Math.addExact(total, copies);
            counts.put(key, nextCount);
            total = nextTotal;
            return nextCount;
        }
        /** Refuse an unavailable multiplicity without changing any count. */
        public boolean remove(E key, long copies) {
            positive(copies);
            long old = count(key);
            if (old < copies) return false;
            if (old == copies) counts.remove(key);
            else counts.put(key, old - copies);
            total -= copies;
            return true;
        }
        /** Detached map structure; key objects themselves are not cloned. */
        public Map<E, Long> snapshot() {
            return Collections.unmodifiableMap(new HashMap<>(counts));
        }
    }
    public record Entry(int key, long count) { }
    /** Domain is min through min+slots-1; the allocation limit is explicit. */
    public static final class Dense {
        public static final int MAX_SLOTS = 1_000_000;
        private final int min;
        private final long[] counts;
        private long total;
        private int distinct;
        public Dense(int min, int slots) {
            if (slots <= 0 || slots > MAX_SLOTS
                    || (long) min + slots - 1 > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("invalid or oversized domain");
            }
            this.min = min;
            counts = new long[slots];
        }
        private int index(int key) {
            long offset = (long) key - min;
            if (offset < 0 || offset >= counts.length) {
                throw new IllegalArgumentException("key outside declared domain");
            }
            return (int) offset;
        }
        public int min() { return min; }
        public int slots() { return counts.length; }
        public long total() { return total; }
        public int distinct() { return distinct; }
        public long count(int key) { return counts[index(key)]; }
        public long add(int key) { return add(key, 1); }
        public long add(int key, long copies) {
            positive(copies);
            int i = index(key);
            long nextCount = Math.addExact(counts[i], copies);
            long nextTotal = Math.addExact(total, copies);
            if (counts[i] == 0) distinct++;
            counts[i] = nextCount;
            total = nextTotal;
            return nextCount;
        }
        public boolean remove(int key, long copies) {
            positive(copies);
            int i = index(key);
            if (counts[i] < copies) return false;
            counts[i] -= copies;
            total -= copies;
            if (counts[i] == 0) distinct--;
            return true;
        }
        /** Ascending key order follows the array scan, not hashing. */
        public List<Entry> snapshot() {
            List<Entry> result = new ArrayList<>();
            for (int i = 0; i < counts.length; i++) {
                if (counts[i] != 0) result.add(new Entry((int) ((long) min + i), counts[i]));
            }
            return List.copyOf(result);
        }
    }
    /** A deliberately quadratic reference: re-count every value by scanning. */
    public static Map<Integer, Long> repeatedScan(int[] input) {
        Objects.requireNonNull(input, "input");
        Map<Integer, Long> result = new LinkedHashMap<>();
        for (int value : input) {
            long count = 0;
            for (int candidate : input) if (candidate == value) count++;
            result.put(value, count);
        }
        return Collections.unmodifiableMap(result);
    }
    public static <E> Map<E, Long> hashCounts(List<? extends E> input) {
        Objects.requireNonNull(input, "input");
        Sparse<E> result = new Sparse<>();
        for (E key : input) result.add(key);
        return result.snapshot();
    }
}
