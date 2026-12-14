package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;

/** Read-only merging of non-decreasing rows. Null or unsorted rows are rejected. */
public final class SortedSources {
    private SortedSources() { }
    public record Occurrence(int value, int row, int column) { }
    private static final Comparator<Occurrence> ORDER = Comparator.comparingInt(Occurrence::value)
            .thenComparingInt(Occurrence::row).thenComparingInt(Occurrence::column);
    public record Step(List<Occurrence> candidates, Occurrence emitted, List<Integer> prefix) {
        public Step { candidates = List.copyOf(candidates); prefix = List.copyOf(prefix); }
    }
    public record Trace(List<Integer> result, List<Step> steps) {
        public Trace { result = List.copyOf(result); steps = List.copyOf(steps); }
    }

    public static int[] heapMerge(int[][] rows) {
        int[] result = new int[checkedLength(rows)];
        PriorityQueue<Occurrence> heads = seed(rows);
        int write = 0;
        while (!heads.isEmpty()) {
            Occurrence next = heads.remove();
            result[write++] = next.value();
            advance(rows, heads, next);
        }
        return result;
    }

    /** Exposes the deterministic value/row/column tie policy. */
    public static List<Occurrence> mergeWithOrigins(int[][] rows) {
        checkedLength(rows);
        PriorityQueue<Occurrence> heads = seed(rows);
        List<Occurrence> result = new ArrayList<>();
        while (!heads.isEmpty()) {
            Occurrence next = heads.remove(); result.add(next);
            advance(rows, heads, next);
        }
        return List.copyOf(result);
    }

    /** Reference that ignores the fact that each row was already ordered. */
    public static int[] flattenAndSort(int[][] rows) {
        int[] result = new int[checkedLength(rows)];
        int write = 0;
        for (int[] row : rows) for (int value : row) result[write++] = value;
        Arrays.sort(result); return result;
    }

    /** Straightforward selection scans all supplied rows for each emitted value. */
    public static int[] scanHeads(int[][] rows) {
        int[] result = new int[checkedLength(rows)];
        int[] positions = new int[rows.length];
        for (int write = 0; write < result.length; write++) {
            int best = -1;
            for (int r = 0; r < rows.length; r++) {
                if (positions[r] < rows[r].length && (best < 0
                        || rows[r][positions[r]] < rows[best][positions[best]])) best = r;
            }
            result[write] = rows[best][positions[best]++];
        }
        return result;
    }

    /** Adjacent nonempty groups are merged in rounds, not into one growing accumulator. */
    public static int[] balancedMerge(int[][] rows) {
        checkedLength(rows);
        List<int[]> level = new ArrayList<>();
        for (int[] row : rows) if (row.length > 0) level.add(row);
        if (level.isEmpty()) return new int[0];
        if (level.size() == 1) return level.get(0).clone();
        while (level.size() > 1) {
            List<int[]> next = new ArrayList<>();
            for (int i = 0; i < level.size(); i += 2) {
                next.add(i + 1 < level.size() ? mergeTwo(level.get(i), level.get(i + 1)) : level.get(i));
            }
            level = next;
        }
        return level.get(0);
    }

    /** Teaching snapshots are sorted views, not PriorityQueue iterator order. */
    public static Trace trace(int[][] rows) {
        int total = checkedLength(rows);
        if (total > 48 || rows.length > 48) throw new IllegalArgumentException("Trace limit is 48 rows and values");
        PriorityQueue<Occurrence> heads = seed(rows);
        List<Integer> output = new ArrayList<>();
        List<Step> steps = new ArrayList<>();
        while (!heads.isEmpty()) {
            List<Occurrence> candidates = new ArrayList<>(heads); candidates.sort(ORDER);
            Occurrence next = heads.remove(); output.add(next.value());
            steps.add(new Step(candidates, next, output));
            advance(rows, heads, next);
        }
        return new Trace(output, steps);
    }

    private static PriorityQueue<Occurrence> seed(int[][] rows) {
        PriorityQueue<Occurrence> heads = new PriorityQueue<>(ORDER);
        for (int r = 0; r < rows.length; r++) if (rows[r].length > 0)
            heads.offer(new Occurrence(rows[r][0], r, 0));
        return heads;
    }
    private static void advance(int[][] rows, PriorityQueue<Occurrence> heads, Occurrence previous) {
        int r = previous.row(), c = previous.column() + 1;
        if (c < rows[r].length) heads.offer(new Occurrence(rows[r][c], r, c));
    }
    private static int[] mergeTwo(int[] left, int[] right) {
        int[] output = new int[left.length + right.length];
        int i = 0, j = 0, w = 0;
        while (i < left.length && j < right.length)
            output[w++] = left[i] <= right[j] ? left[i++] : right[j++];
        while (i < left.length) output[w++] = left[i++];
        while (j < right.length) output[w++] = right[j++];
        return output;
    }
    private static int checkedLength(int[][] rows) {
        Objects.requireNonNull(rows, "rows");
        long total = 0;
        for (int[] row : rows) {
            Objects.requireNonNull(row, "row"); total += row.length;
            if (total > Integer.MAX_VALUE) throw new IllegalArgumentException("Result cannot use an int array index");
            for (int i = 1; i < row.length; i++) if (row[i - 1] > row[i])
                throw new IllegalArgumentException("Rows must be non-decreasing");
        }
        return (int) total;
    }
}
