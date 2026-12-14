import java.util.ArrayList;
import java.util.List;

/** Template: the include or exclude loop. Every call keeps the current list as one subset and then tries every later index as the next item, so a call is one subset and n items make 2^n calls. */
public final class IncludeExcludeTemplate {
    private IncludeExcludeTemplate() { }

    /** Every subset of the items, one subset per call. */
    public static List<List<Integer>> all(int[] items) {
        return ofSize(items, -1);
    }

    /** The subsets of exactly k items, or every subset when k is negative. */
    public static List<List<Integer>> ofSize(int[] items, int k) {
        if (items == null || items.length > 20) throw new IllegalArgumentException("items missing or too many");
        if (k > items.length) throw new IllegalArgumentException("size above the number of items");
        List<List<Integer>> out = new ArrayList<>();
        walk(items, 0, new ArrayList<>(), k, out);
        return out;
    }

    private static void walk(int[] items, int start, List<Integer> current, int k, List<List<Integer>> out) {
        if (k < 0 || current.size() == k) out.add(List.copyOf(current));
        if (k >= 0 && current.size() == k) return;
        for (int i = start; i < items.length; i++) {
            current.add(items[i]);
            walk(items, i + 1, current, k, out);
            current.remove(current.size() - 1);
        }
    }

    /** The calls made for n items with no fixed size, which is 2^n. */
    public static long calls(int n) {
        if (n < 0 || n > 30) throw new IllegalArgumentException("size outside 0 to 30");
        return 1L << n;
    }
}
