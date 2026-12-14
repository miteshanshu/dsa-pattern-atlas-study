import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Template: sorting plus duplicate skipping. Sorting puts equal values next to each other, the loop at one position skips a value equal to the one just tried, and each distinct subset is then built once. */
public final class DuplicateSkippingTemplate {
    private DuplicateSkippingTemplate() { }

    /** Every distinct subset of the values, each built once. */
    public static List<List<Integer>> distinct(int[] values) {
        if (values == null || values.length > 16) throw new IllegalArgumentException("values missing or too many");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        List<List<Integer>> out = new ArrayList<>();
        walk(sorted, 0, new ArrayList<>(), out);
        return out;
    }

    private static void walk(int[] values, int start, List<Integer> current, List<List<Integer>> out) {
        out.add(List.copyOf(current));
        for (int i = start; i < values.length; i++) {
            if (repeatsAtSameLevel(values, start, i)) continue;
            current.add(values[i]);
            walk(values, i + 1, current, out);
            current.remove(current.size() - 1);
        }
    }

    /** Whether the value at an index repeats one already tried at the same position. The values must be sorted. */
    public static boolean repeatsAtSameLevel(int[] values, int start, int index) {
        if (values == null || index <= start) return false;
        if (index >= values.length || start < 0) throw new IllegalArgumentException("index outside the values");
        return values[index] == values[index - 1];
    }

    /** The number of distinct subsets: the product over distinct values of its count plus one. */
    public static long count(int[] values) {
        if (values == null || values.length > 30) throw new IllegalArgumentException("values missing or too many");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        long total = 1;
        int i = 0;
        while (i < sorted.length) {
            int j = i;
            while (j < sorted.length && sorted[j] == sorted[i]) j++;
            total *= (j - i + 1);
            i = j;
        }
        return total;
    }
}
