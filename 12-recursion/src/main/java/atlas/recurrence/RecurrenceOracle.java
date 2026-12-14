package atlas.recurrence;

import atlas.recurrence.RecurrenceTrees.Shape;
import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Other ways to get the same answers, used only by tests: levels with a list of sizes, closed forms, level lists of a tree, a queue of nodes and a search over every swap. */
public final class RecurrenceOracle {
    private RecurrenceOracle() { }

    private static int[] kids(Shape s, int n) {
        return switch (s) {
            case LINEAR, NESTED -> n == 0 ? new int[0] : new int[] {n - 1};
            case HALVING -> n <= 1 ? new int[0] : new int[] {n / 2};
            case SPLIT -> n <= 1 ? new int[0] : new int[] {n / 2, n - n / 2};
            case FIBONACCI -> n < 2 ? new int[0] : new int[] {n - 1, n - 2};
        };
    }

    private static long own(Shape s, int n) {
        return switch (s) {
            case LINEAR, HALVING, FIBONACCI -> 1;
            case SPLIT -> n <= 1 ? 0 : n;
            case NESTED -> n;
        };
    }

    /** The calls, the height and the work per level found by listing the sizes of each level, with no recursion. */
    public static RecurrenceTrees.Profile byLevels(Shape s, int n) {
        List<Long> levels = new ArrayList<>();
        List<Integer> row = new ArrayList<>();
        row.add(n);
        long calls = 0;
        while (!row.isEmpty()) {
            long w = 0;
            List<Integer> next = new ArrayList<>();
            for (int size : row) {
                calls++;
                w += own(s, size);
                for (int c : kids(s, size)) next.add(c);
            }
            levels.add(w);
            row = next;
        }
        long total = 0;
        for (long w : levels) total += w;
        return new RecurrenceTrees.Profile(calls, levels.size() - 1, total, levels);
    }

    public static long fibonacci(int n) {
        long a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            long t = a + b;
            a = b;
            b = t;
        }
        return a;
    }

    /** Closed form of the calls of FIBONACCI: 2 F(n + 1) - 1. */
    public static long fibonacciCalls(int n) {
        return 2 * fibonacci(n + 1) - 1;
    }

    /** floor(log2 n) by shifting. */
    public static int floorLog2(int n) {
        int k = 0;
        while ((n >> (k + 1)) > 0) k++;
        return k;
    }

    /** The level lists of a tree with null markers, read with a queue and not a recursion. */
    public static List<List<Integer>> levelLists(TreeNode root) {
        List<List<Integer>> out = new ArrayList<>();
        Deque<TreeNode> q = new java.util.LinkedList<>();
        if (root != null) q.add(root);
        while (!q.isEmpty()) {
            List<Integer> row = new ArrayList<>();
            boolean any = false;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode x = q.poll();
                if (x == null) {
                    row.add(null);
                    continue;
                }
                row.add(x.val);
                q.add(x.left);
                q.add(x.right);
                if (x.left != null || x.right != null) any = true;
            }
            out.add(row);
            if (!any) break;
        }
        return out;
    }

    /** Symmetric when every level list reads the same forwards and backwards. */
    public static boolean symmetricByLevels(TreeNode root) {
        for (List<Integer> row : levelLists(root)) {
            for (int i = 0, j = row.size() - 1; i < j; i++, j--) {
                if (!java.util.Objects.equals(row.get(i), row.get(j))) return false;
            }
        }
        return true;
    }

    /** The number of nodes by a queue. */
    public static int countByQueue(TreeNode root) {
        int count = 0;
        Deque<TreeNode> q = new ArrayDeque<>();
        if (root != null) q.add(root);
        while (!q.isEmpty()) {
            TreeNode x = q.poll();
            count++;
            if (x.left != null) q.add(x.left);
            if (x.right != null) q.add(x.right);
        }
        return count;
    }

    private static boolean special(String s) {
        int bal = 0;
        for (int i = 0; i < s.length(); i++) {
            bal += s.charAt(i) == '1' ? 1 : -1;
            if (bal < 0) return false;
        }
        return bal == 0 && !s.isEmpty();
    }

    /** The largest string reachable by swapping two consecutive special substrings, found by searching every reachable string. Only for short strings. */
    public static String largestBySwapSearch(String start) {
        Set<String> seen = new HashSet<>();
        Deque<String> q = new ArrayDeque<>();
        seen.add(start);
        q.add(start);
        String best = start;
        while (!q.isEmpty()) {
            String s = q.poll();
            if (s.compareTo(best) > 0) best = s;
            int n = s.length();
            for (int i = 0; i < n; i++) {
                for (int j = i + 2; j < n; j += 2) {
                    if (!special(s.substring(i, j))) continue;
                    for (int k = j + 2; k <= n; k += 2) {
                        if (!special(s.substring(j, k))) continue;
                        String t = s.substring(0, i) + s.substring(j, k) + s.substring(i, j) + s.substring(k);
                        if (seen.add(t)) q.add(t);
                    }
                }
            }
        }
        return best;
    }
}
