import java.util.ArrayList;
import java.util.List;

/** Exact judge adapter for LeetCode 77. */
class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> out = new ArrayList<>();
        walk(n, k, 1, new ArrayList<>(), out);
        return out;
    }

    private void walk(int n, int k, int start, List<Integer> current, List<List<Integer>> out) {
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
