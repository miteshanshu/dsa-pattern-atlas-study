import java.util.ArrayList;
import java.util.List;

/** Template: pick or not pick: one call decides one item, and the two calls that follow either keep it or leave it out. A call for item i with n items has two children until i reaches n, so n items give 2^n subsequences and 2^(n + 1) - 1 calls. */
public final class PickNotPickTemplate {
    /** The most items accepted, so the 2^n subsequences stay small. */
    public static final int MAX_ITEMS = 16;

    private PickNotPickTemplate() { }

    /** Every subsequence of the items, the picked item first, in the order the calls reach them. */
    public static List<List<Integer>> all(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        decide(items, 0, new ArrayList<>(), found);
        return found;
    }

    private static void decide(int[] items, int index, List<Integer> path, List<List<Integer>> found) {
        if (index == items.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        path.add(items[index]);
        decide(items, index + 1, path, found);
        path.remove(path.size() - 1);
        decide(items, index + 1, path, found);
    }

    /** Every subsequence with exactly k items, stopping a call when too few items are left to reach k. */
    public static List<List<Integer>> pickExactly(int[] items, int k) {
        check(items);
        if (k < 0) throw new IllegalArgumentException("k out of range: " + k);
        List<List<Integer>> found = new ArrayList<>();
        exactly(items, k, 0, new ArrayList<>(), found, new int[1]);
        return found;
    }

    private static void exactly(int[] items, int k, int index, List<Integer> path, List<List<Integer>> found, int[] calls) {
        calls[0]++;
        if (path.size() == k) {
            found.add(new ArrayList<>(path));
            return;
        }
        if (index == items.length || path.size() + items.length - index < k) return;
        path.add(items[index]);
        exactly(items, k, index + 1, path, found, calls);
        path.remove(path.size() - 1);
        exactly(items, k, index + 1, path, found, calls);
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items are missing");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("item count out of range: " + items.length);
    }
}
