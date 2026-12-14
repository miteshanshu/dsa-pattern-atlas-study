import java.util.ArrayList;
import java.util.List;

/** Standalone native for problem 77: every choice of k numbers from 1 to n, kept in increasing order. */
public final class CombinationChoices {
    private CombinationChoices() { }

    public static List<List<Integer>> combine(int n, int k) {
        if (n < 1 || k < 1 || k > n) {
            throw new IllegalArgumentException("need 1 <= k <= n");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(n, k, 1, new ArrayList<>(), out);
        return out;
    }

    private static void walk(int n, int k, int start, List<Integer> current, List<List<Integer>> out) {
        if (current.size() == k) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int value = start; value <= n; value++) {
            current.add(value);
            walk(n, k, value + 1, current, out);
            current.remove(current.size() - 1);
        }
    }
}
