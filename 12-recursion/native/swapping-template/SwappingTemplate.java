import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Template: generate permutations by swapping. A call fixes one position by swapping each later item into it, calls for the next position, and swaps back. The distinct form swaps a value into a position only once. */
public final class SwappingTemplate {
    /** The most items accepted, so the n! permutations stay small. */
    public static final int MAX_ITEMS = 8;

    private SwappingTemplate() { }

    /** Every permutation, in the order the calls reach them. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        plain(items.clone(), 0, found);
        return found;
    }

    private static void plain(int[] a, int index, List<List<Integer>> found) {
        if (index == a.length) {
            found.add(toList(a));
            return;
        }
        for (int j = index; j < a.length; j++) {
            swap(a, index, j);
            plain(a, index + 1, found);
            swap(a, index, j);
        }
    }

    /** Every distinct permutation of items that may repeat. */
    public static List<List<Integer>> distinct(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        distinctFrom(items.clone(), 0, found);
        return found;
    }

    private static void distinctFrom(int[] a, int index, List<List<Integer>> found) {
        if (index == a.length) {
            found.add(toList(a));
            return;
        }
        Set<Integer> seen = new HashSet<>();
        for (int j = index; j < a.length; j++) {
            if (!seen.add(a[j])) continue;
            swap(a, index, j);
            distinctFrom(a, index + 1, found);
            swap(a, index, j);
        }
    }

    private static List<Integer> toList(int[] a) {
        List<Integer> list = new ArrayList<>(a.length);
        for (int v : a) list.add(v);
        return list;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items is null");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("too many items: " + items.length);
    }
}
