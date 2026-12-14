package atlas.subsets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Include or exclude: a call looks at one item and either includes it, which the include side may refuse, or excludes it. The plain form has 2^(n + 1) - 1 calls. This class also has the loop form that records at every call, a form for repeated values that makes each distinct subset once, and a guarded form where the include side refuses an item that would pass a sum. */
public final class IncludeExclude {
    /** The most items accepted, so the 2^n subsets stay small. */
    public static final int MAX_ITEMS = 16;

    private IncludeExclude() { }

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

    /** Every subset by the loop form: a call records the subset it holds, then includes each later item in turn. */
    public static List<List<Integer>> recordEveryCall(int[] items) {
        check(items);
        List<List<Integer>> found = new ArrayList<>();
        loop(items, 0, new ArrayList<>(), found);
        return found;
    }

    private static void loop(int[] items, int start, List<Integer> path, List<List<Integer>> found) {
        found.add(new ArrayList<>(path));
        for (int i = start; i < items.length; i++) {
            path.add(items[i]);
            loop(items, i + 1, path, found);
            path.remove(path.size() - 1);
        }
    }

    /** The calls of the loop form for n items, counted by running it. */
    public static int loopCalls(int n) {
        if (n < 0 || n > MAX_ITEMS) throw new IllegalArgumentException("item count out of range: " + n);
        int[] counter = new int[1];
        loopCounting(n, 0, counter);
        return counter[0];
    }

    private static void loopCounting(int n, int start, int[] counter) {
        counter[0]++;
        for (int i = start; i < n; i++) loopCounting(n, i + 1, counter);
    }

    /** Every distinct subset of items that may repeat, as sorted lists. Including an item goes on to the next item, and excluding it skips every copy of that value. */
    public static List<List<Integer>> distinct(int[] items) {
        check(items);
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        List<List<Integer>> found = new ArrayList<>();
        distinctCalls(sorted, 0, new ArrayList<>(), found, new int[1]);
        return found;
    }

    /** The calls that distinct makes, counted by running it. */
    public static int distinctCallCount(int[] items) {
        check(items);
        int[] sorted = items.clone();
        Arrays.sort(sorted);
        int[] counter = new int[1];
        distinctCalls(sorted, 0, new ArrayList<>(), new ArrayList<>(), counter);
        return counter[0];
    }

    private static void distinctCalls(int[] sorted, int index, List<Integer> path, List<List<Integer>> found, int[] calls) {
        calls[0]++;
        if (index == sorted.length) {
            found.add(new ArrayList<>(path));
            return;
        }
        path.add(sorted[index]);
        distinctCalls(sorted, index + 1, path, found, calls);
        path.remove(path.size() - 1);
        int next = index + 1;
        while (next < sorted.length && sorted[next] == sorted[index]) next++;
        distinctCalls(sorted, next, path, found, calls);
    }

    /** Every subset of positive items whose sum is exactly target. The include side refuses an item that would pass the target, and a call that reaches the target records at once. */
    public static List<List<Integer>> withSum(int[] items, int target) {
        checkSum(items, target);
        List<List<Integer>> found = new ArrayList<>();
        guarded(items, target, 0, 0, new ArrayList<>(), found, new int[1]);
        return found;
    }

    /** The calls that withSum makes, counted by running it. */
    public static int withSumCalls(int[] items, int target) {
        checkSum(items, target);
        int[] counter = new int[1];
        guarded(items, target, 0, 0, new ArrayList<>(), new ArrayList<>(), counter);
        return counter[0];
    }

    private static void guarded(int[] items, int target, int index, int sum, List<Integer> path, List<List<Integer>> found, int[] calls) {
        calls[0]++;
        if (sum == target) {
            found.add(new ArrayList<>(path));
            return;
        }
        if (index == items.length) return;
        if (sum + items[index] <= target) {
            path.add(items[index]);
            guarded(items, target, index + 1, sum + items[index], path, found, calls);
            path.remove(path.size() - 1);
        }
        guarded(items, target, index + 1, sum, path, found, calls);
    }

    /** The subsets as text in the order given, such as "1 2" and the empty one as "-". */
    public static List<String> text(List<List<Integer>> subsets) {
        List<String> lines = new ArrayList<>();
        for (List<Integer> s : subsets) {
            StringBuilder b = new StringBuilder();
            for (int v : s) b.append(b.length() == 0 ? "" : " ").append(v);
            lines.add(b.length() == 0 ? "-" : b.toString());
        }
        return lines;
    }

    private static void check(int[] items) {
        if (items == null) throw new IllegalArgumentException("items are missing");
        if (items.length > MAX_ITEMS) throw new IllegalArgumentException("item count out of range: " + items.length);
    }

    private static void checkSum(int[] items, int target) {
        check(items);
        if (target < 0) throw new IllegalArgumentException("target out of range: " + target);
        for (int v : items) if (v < 1) throw new IllegalArgumentException("items must be positive: " + v);
    }

    static {
        if (text(distinct(new int[] {2, 1, 2})).size() != 6 || !text(recordEveryCall(new int[] {1, 2})).equals(List.of("-", "1", "1 2", "2")) || loopCalls(3) != 8 || withSum(new int[] {1, 2, 3, 4}, 5).size() != 2) throw new AssertionError("lesson drift");
    }
}
