package atlas.dandc;

import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/** Independent checks written by other methods than the solutions: a sort by the library, a count of every pair, a loop, positions of nodes by path, every order of evaluating an expression, every pair of subsequences with every interleaving, and a search over the split with a plain scan. */
public final class DandcOracle {
    private DandcOracle() { }

    public static int[] sorted(int[] a) {
        int[] c = a.clone();
        Arrays.sort(c);
        return c;
    }

    public static long inversionsByPairs(int[] a) {
        long count = 0;
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if (a[i] > a[j]) count++;
        return count;
    }

    public static int maximumByLoop(int[] a) {
        int best = a[0];
        for (int x : a) if (x > best) best = x;
        return best;
    }

    public static int ceilLog2(int n) {
        int k = 0;
        while ((1L << k) < n) k++;
        return k;
    }

    /** The value of each node, keyed by its path from the root, such as LR. */
    public static Map<String, Integer> byPath(TreeNode root) {
        Map<String, Integer> out = new TreeMap<>();
        collect(root, "", out);
        return out;
    }

    private static void collect(TreeNode n, String path, Map<String, Integer> out) {
        if (n == null) return;
        out.put(path, n.val);
        collect(n.left, path + "L", out);
        collect(n.right, path + "R", out);
    }

    /** The merged tree as it should be: every path of either tree, with the sum where both have it. */
    public static Map<String, Integer> expectedMerge(TreeNode a, TreeNode b) {
        Map<String, Integer> out = byPath(a);
        for (Map.Entry<String, Integer> e : byPath(b).entrySet()) out.merge(e.getKey(), e.getValue(), Integer::sum);
        return out;
    }

    /** Every value of an expression over all orders in which its operators can be applied. */
    public static Set<Integer> valuesByOrders(String expression) {
        List<String> tokens = new ArrayList<>();
        int i = 0;
        while (i < expression.length()) {
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*') {
                tokens.add(String.valueOf(c));
                i++;
            } else {
                int j = i;
                while (j < expression.length() && Character.isDigit(expression.charAt(j))) j++;
                tokens.add(expression.substring(i, j));
                i = j;
            }
        }
        Set<Integer> out = new HashSet<>();
        orders(tokens, out);
        return out;
    }

    private static void orders(List<String> t, Set<Integer> out) {
        if (t.size() == 1) {
            out.add(Integer.parseInt(t.get(0)));
            return;
        }
        for (int k = 1; k < t.size(); k += 2) {
            int a = Integer.parseInt(t.get(k - 1)), b = Integer.parseInt(t.get(k + 1));
            String op = t.get(k);
            int v = op.equals("+") ? a + b : op.equals("-") ? a - b : a * b;
            List<String> next = new ArrayList<>(t.subList(0, k - 1));
            next.add(String.valueOf(v));
            next.addAll(t.subList(k + 2, t.size()));
            orders(next, out);
        }
    }

    /** The Catalan number: the number of ways to group k operators. */
    public static long catalan(int k) {
        long c = 1;
        for (int i = 0; i < k; i++) c = c * 2 * (2 * i + 1) / (i + 2);
        return c;
    }

    /** The largest k-digit number by trying every choice of subsequences and every interleaving. Small inputs only. */
    public static int[] bestBySubsets(int[] a, int[] b, int k) {
        int[] best = new int[k];
        for (int ma = 0; ma < (1 << a.length); ma++) {
            int ca = Integer.bitCount(ma), cb = k - ca;
            if (cb < 0 || cb > b.length) continue;
            int[] sa = subsequence(a, ma);
            for (int mb = 0; mb < (1 << b.length); mb++) {
                if (Integer.bitCount(mb) != cb) continue;
                interleave(sa, subsequence(b, mb), 0, 0, new int[k], best);
            }
        }
        return best;
    }

    private static int[] subsequence(int[] a, int mask) {
        int[] out = new int[Integer.bitCount(mask)];
        int p = 0;
        for (int i = 0; i < a.length; i++) if ((mask >> i & 1) == 1) out[p++] = a[i];
        return out;
    }

    private static void interleave(int[] x, int[] y, int i, int j, int[] cur, int[] best) {
        if (i + j == cur.length) {
            if (Arrays.compare(cur, best) > 0) System.arraycopy(cur, 0, best, 0, best.length);
            return;
        }
        if (i < x.length) {
            cur[i + j] = x[i];
            interleave(x, y, i + 1, j, cur, best);
        }
        if (j < y.length) {
            cur[i + j] = y[j];
            interleave(x, y, i, j + 1, cur, best);
        }
    }

    /** The largest k-digit number by trying every split i, taking each subsequence by repeatedly choosing the first largest digit in its window, and merging by comparing the whole rest of both sides. */
    public static int[] bestBySearch(int[] a, int[] b, int k) {
        int[] best = new int[k];
        for (int i = Math.max(0, k - b.length); i <= Math.min(k, a.length); i++) {
            int[] x = windowPick(a, i), y = windowPick(b, k - i);
            int[] cur = new int[k];
            int p = 0, q = 0;
            for (int t = 0; t < k; t++) {
                boolean takeX = q >= y.length || (p < x.length && Arrays.compare(x, p, x.length, y, q, y.length) >= 0);
                cur[t] = takeX ? x[p++] : y[q++];
            }
            if (Arrays.compare(cur, best) > 0) best = cur;
        }
        return best;
    }

    private static int[] windowPick(int[] a, int length) {
        int[] out = new int[length];
        int from = 0;
        for (int t = 0; t < length; t++) {
            int last = a.length - (length - t);
            int at = from;
            for (int p = from; p <= last; p++) if (a[p] > a[at]) at = p;
            out[t] = a[at];
            from = at + 1;
        }
        return out;
    }
}
