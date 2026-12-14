import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Template: include or exclude: a call looks at one item and either includes it, which the include side may refuse, or excludes it. The plain form has 2^(n + 1) - 1 calls. This template has the plain form, a form for repeated values that makes each distinct subset once, and a guarded form where the include side refuses an item that would pass a sum. */
public final class IncludeExcludeTemplate {
    /** The most items accepted, so the 2^n subsets stay small. */
    public static final int MAX_ITEMS = 16;

    private IncludeExcludeTemplate() { }

    /** Every subset by the plain form, the include side first, recorded at the end of the items. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        plain(items, 0, new ArrayList<>(), found);
        return found;
    }

    private static void plain(int[] items, int index, List<Integer> path, List<List<Integer>> found) {
        if (index == items.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        path.add(items[index]);
        plain(items, index + 1, path, found);
        path.remove(path.size() - 1);
        plain(items, index + 1, path, found);
    }

    /** Every distinct subset of items that may repeat, as sorted lists. Including an item goes on to the next item, and excluding it skips every copy of that value. */
    public static List<List<Integer>> distinct(int[] items) {
        check(items);
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        List<List<Integer>> found = new ArrayList<>();
        distinctFrom(sorted, 0, new ArrayList<>(), found);
        return found;
    }

    private static void distinctFrom(int[] sorted, int index, List<Integer> path, List<List<Integer>> found) {
        if (index == sorted.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        path.add(sorted[index]);
        distinctFrom(sorted, index + 1, path, found);
        path.remove(path.size() - 1);
        int next = index + 1;
        while (next < sorted.length && sorted[next] == sorted[index]) next++;
        distinctFrom(sorted, next, path, found);
    }

    /** Every subset of positive items whose sum is exactly target. The include side refuses an item that would pass the target, and a call that reaches the target records at once. */
    public static List<List<Integer>> withSum(int[] items, int target) {
        check(items);
        if (target < 0) throw new IllegalArgumentException("target out of range: " + target);
        for (int v : items) if (v < 1) throw new IllegalArgumentException("items must be positive: " + v);
        List<List<Integer>> found = new ArrayList<>();
        guarded(items, target, 0, 0, new ArrayList<>(), found);
        return found;
    }

    private static void guarded(int[] items, int target, int index, int sum, List<Integer> path, List<List<Integer>> found) {
        if (sum == target) {
            found.add(new ArrayList<>(path));
            return;
        }
        if (index == items.length) return;
        if (sum + items[index] <= target) {
            path.add(items[index]);
            guarded(items, target, index + 1, sum + items[index], path, found);
            path.remove(path.size() - 1);
        }
        guarded(items, target, index + 1, sum, path, found);
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items are missing");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("item count out of range: " + items.length);
    }
}
