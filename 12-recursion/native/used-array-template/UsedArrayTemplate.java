import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Template: generate permutations with a used array. A call extends the path by each unused item, marks it used while the path holds it, and clears the mark when the call returns. The distinct form sorts the items and skips an item that equals the one before it when that one is not used. */
public final class UsedArrayTemplate {
    /** The most items accepted, so the n! permutations stay small. */
    public static final int MAX_ITEMS = 8;

    private UsedArrayTemplate() { }

    /** Every permutation, in the order of the positions of the items. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        extend(items, new boolean[items.length], new ArrayList<>(), found, false);
        return found;
    }

    /** Every distinct permutation of items that may repeat, in sorted order. */
    public static List<List<Integer>> distinct(int[] items) {
        check(items);
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        List<List<Integer>> found = new ArrayList<>();
        extend(sorted, new boolean[sorted.length], new ArrayList<>(), found, true);
        return found;
    }

    private static void extend(int[] items, boolean[] used, List<Integer> path, List<List<Integer>> found, boolean skipCopies) {
        if (path.size() == items.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < items.length; i++) {
            if (used[i]) continue;
            if (skipCopies && i > 0 && items[i] == items[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.add(items[i]);
            extend(items, used, path, found, skipCopies);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items is null");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("too many items: " + items.length);
    }
}
