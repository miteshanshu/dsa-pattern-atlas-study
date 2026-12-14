package atlas.twopointers;

import java.util.Objects;

/** Partition one selected range. Regions are ordered, their contents need not be. */
public final class ThreeClassRanges {
    private ThreeClassRanges() {}
    public record Bounds(int equalStart, int equalEnd, long classifications, long swapCalls) {}
    public record Item(int key, String label) {}

    /** Full-int copied pivot. Mutates only [from,to), returning a half-open equal interval. */
    public static Bounds partition(int[] values, int from, int to, int pivot) {
        range(values, from, to);
        int low = from, mid = from, high = to - 1;
        long classifications = 0, swaps = 0;
        while (mid <= high) {
            int order = Integer.compare(values[mid], pivot);
            classifications++;
            if (order < 0) {
                swap(values, low++, mid++);
                swaps++;
            } else if (order > 0) {
                // This replacement came from the unknown interval.
                swap(values, mid, high--);
                swaps++;
            } else mid++;
        }
        return new Bounds(low, high + 1, classifications, swaps);
    }

    /** Full selected-domain validation precedes all writes; outside cells may be arbitrary. */
    public static Bounds colorsChecked(int[] values, int from, int to) {
        range(values, from, to);
        for (int i = from; i < to; i++) {
            if (values[i] < 0 || values[i] > 2) {
                throw new IllegalArgumentException("colors must be 0, 1 or 2");
            }
        }
        return partition(values, from, to, 1);
    }

    /** Three scalar counts are enough only when there is no payload identity to retain. */
    public static void colorsByCounts(int[] values, int from, int to) {
        range(values, from, to);
        int zero = 0, one = 0, two = 0;
        for (int i = from; i < to; i++) {
            switch (values[i]) {
                case 0 -> zero++;
                case 1 -> one++;
                case 2 -> two++;
                default -> throw new IllegalArgumentException("colors must be 0, 1 or 2");
            }
        }
        int out = from;
        while (zero-- > 0) values[out++] = 0;
        while (one-- > 0) values[out++] = 1;
        while (two-- > 0) values[out++] = 2;
    }

    /** Stable adjacent-insertion baseline. Worst quadratic, best linear; same selected range. */
    public static void colorsByInsertion(int[] values, int from, int to) {
        range(values, from, to);
        for (int i = from; i < to; i++) {
            if (values[i] < 0 || values[i] > 2) throw new IllegalArgumentException("invalid color");
        }
        for (int next = from; next < to; next++) {
            int value = values[next], hole = next;
            while (hole > from && values[hole - 1] > value) {
                values[hole] = values[hole - 1];
                hole--;
            }
            values[hole] = value;
        }
    }

    /** Fresh array of the same immutable Item references; retains encounter order in each class. */
    public static Item[] stableCopy(Item[] values, int pivot) {
        Objects.requireNonNull(values, "values");
        int less = 0, equal = 0;
        for (Item item : values) {
            Objects.requireNonNull(item, "item");
            if (item.key() < pivot) less++;
            else if (item.key() == pivot) equal++;
        }
        Item[] out = new Item[values.length];
        int left = 0, middle = less, right = less + equal;
        for (Item item : values) {
            if (item.key() < pivot) out[left++] = item;
            else if (item.key() == pivot) out[middle++] = item;
            else out[right++] = item;
        }
        return out;
    }

    /** Unstable reference-preserving partition, used to make the stability distinction observable. */
    public static Bounds partitionItems(Item[] values, int pivot) {
        Objects.requireNonNull(values, "values");
        for (Item item : values) Objects.requireNonNull(item, "item");
        int low = 0, mid = 0, high = values.length - 1;
        long classifications = 0, swaps = 0;
        while (mid <= high) {
            int order = Integer.compare(values[mid].key(), pivot);
            classifications++;
            if (order < 0) {
                Item saved = values[low]; values[low++] = values[mid]; values[mid++] = saved;
                swaps++;
            } else if (order > 0) {
                Item saved = values[mid]; values[mid] = values[high]; values[high--] = saved;
                swaps++;
            } else mid++;
        }
        return new Bounds(low, high + 1, classifications, swaps);
    }

    private static void range(int[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        if (from < 0 || from > to || to > values.length) {
            throw new IndexOutOfBoundsException("requires 0 <= from <= to <= length");
        }
    }
    private static void swap(int[] values, int a, int b) {
        int saved = values[a]; values[a] = values[b]; values[b] = saved;
    }
}
