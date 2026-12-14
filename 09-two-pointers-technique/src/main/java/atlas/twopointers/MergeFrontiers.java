package atlas.twopointers;

import java.util.Objects;

/** Checked ordered inputs. Counts key comparisons and array assignments in the merge only. */
public final class MergeFrontiers {
    private MergeFrontiers() {}

    public record Work(long comparisons, long writes) {}
    /** Values are a fresh, caller-owned mutable output, never an input alias. */
    public record Output(int[] values, Work work) {}
    /** Immutable provenance makes stability visible even when keys are equal. */
    public record Item(int key, String origin, int ordinal) {}

    public static Output fresh(int[] left, int[] right) {
        ordered(left, left.length);
        ordered(right, right.length);
        int[] out = new int[Math.addExact(left.length, right.length)];
        int i = 0, j = 0, k = 0;
        long comparisons = 0;
        while (i < left.length && j < right.length) {
            comparisons++;
            out[k++] = left[i] <= right[j] ? left[i++] : right[j++];
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return new Output(out, new Work(comparisons, k));
    }

    /** All meaningful keys are validated before mutation; cells after m+n stay unchanged. */
    public static Work spareTail(int[] destination, int m, int[] source, int n) {
        prefixes(destination, m, source, n);
        int i = m - 1, j = n - 1, k = m + n - 1;
        long comparisons = 0, writes = 0;
        while (j >= 0) {
            boolean leftWins = false;
            if (i >= 0) {
                comparisons++;
                leftWins = destination[i] > source[j];
            }
            if (leftWins) destination[k--] = destination[i--];
            else destination[k--] = source[j--];
            writes++;
        }
        return new Work(comparisons, writes);
    }

    /** Correct shifting baseline, not an unsafe forward overwrite. Stable left-before-right ties. */
    public static Work shiftIntoPrefix(int[] destination, int m, int[] source, int n) {
        prefixes(destination, m, source, n);
        int i = 0, j = 0, end = m;
        long comparisons = 0, writes = 0;
        while (j < n) {
            if (i < end) {
                comparisons++;
                if (destination[i] <= source[j]) { i++; continue; }
            }
            for (int k = end; k > i; k--) { destination[k] = destination[k - 1]; writes++; }
            destination[i++] = source[j++];
            writes++;
            end++;
        }
        return new Work(comparisons, writes);
    }

    public static Item[] freshItems(Item[] left, Item[] right) {
        items(left, left.length);
        items(right, right.length);
        Item[] out = new Item[Math.addExact(left.length, right.length)];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length)
            out[k++] = left[i].key() <= right[j].key() ? left[i++] : right[j++];
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return out;
    }

    /** Take right ties while filling backward, so left ties appear earlier in final order. */
    public static void spareTailItems(Item[] destination, int m, Item[] source, int n) {
        dimensions(destination, m, source, n);
        items(destination, m); items(source, n);
        int i = m - 1, j = n - 1, k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && destination[i].key() > source[j].key()) destination[k--] = destination[i--];
            else destination[k--] = source[j--];
        }
    }

    private static void prefixes(int[] destination, int m, int[] source, int n) {
        Objects.requireNonNull(destination, "destination"); Objects.requireNonNull(source, "source");
        if (destination == source || m < 0 || n < 0 || m > destination.length
                || n > source.length || n > destination.length - m)
            throw new IllegalArgumentException("distinct source, meaningful prefixes and spare capacity required");
        ordered(destination, m); ordered(source, n);
    }

    private static void dimensions(Item[] destination, int m, Item[] source, int n) {
        Objects.requireNonNull(destination, "destination"); Objects.requireNonNull(source, "source");
        if (destination == source || m < 0 || n < 0 || m > destination.length
                || n > source.length || n > destination.length - m)
            throw new IllegalArgumentException("distinct source, meaningful prefixes and spare capacity required");
    }

    private static void ordered(int[] a, int n) {
        Objects.requireNonNull(a, "input");
        for (int i = 1; i < n; i++)
            if (a[i - 1] > a[i]) throw new IllegalArgumentException("nondecreasing input required");
    }

    private static void items(Item[] a, int n) {
        Objects.requireNonNull(a, "input");
        for (int i = 0; i < n; i++) Objects.requireNonNull(a[i], "item");
        for (int i = 1; i < n; i++)
            if (a[i - 1].key() > a[i].key()) throw new IllegalArgumentException("nondecreasing input required");
    }
}
