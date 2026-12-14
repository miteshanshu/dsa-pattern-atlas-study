package atlas.reversal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Loop and search oracles for the two-pointer lesson: the same answers without the recursion of the solutions. */
public final class TwoPointerOracle {
    private TwoPointerOracle() { }

    /** A reversed copy by reading from the last cell to the first. */
    public static int[] reversedByLoop(int[] values) {
        int[] out = new int[values.length];
        for (int i = 0; i < values.length; i++) out[i] = values[values.length - 1 - i];
        return out;
    }

    /** The image flipped and inverted cell by cell into a new matrix. */
    public static int[][] flipByCells(int[][] image) {
        int n = image.length;
        int[][] out = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) out[i][j] = 1 - image[i][n - 1 - j];
        return out;
    }

    /** The bracket text by a stack of partial strings, reversing at each closing bracket. */
    public static String parenthesesByStack(String s) {
        List<StringBuilder> stack = new ArrayList<>();
        stack.add(new StringBuilder());
        for (char c : s.toCharArray()) {
            if (c == '(') stack.add(new StringBuilder());
            else if (c == ')') {
                StringBuilder inner = stack.remove(stack.size() - 1).reverse();
                stack.get(stack.size() - 1).append(inner);
            } else stack.get(stack.size() - 1).append(c);
        }
        return stack.get(0).toString();
    }

    /** The best score by trying every removal of a block of equal neighbors, with a table keyed by the remaining boxes. Only for short lists. */
    public static int removeBoxesBySearch(int[] boxes) {
        List<Integer> list = new ArrayList<>();
        for (int b : boxes) list.add(b);
        return search(list, new HashMap<>());
    }

    private static int search(List<Integer> list, Map<List<Integer>, Integer> seen) {
        if (list.isEmpty()) return 0;
        Integer known = seen.get(list);
        if (known != null) return known;
        int best = 0;
        for (int i = 0; i < list.size(); i++) {
            for (int j = i; j < list.size() && list.get(j).equals(list.get(i)); j++) {
                List<Integer> rest = new ArrayList<>(list.subList(0, i));
                rest.addAll(list.subList(j + 1, list.size()));
                best = Math.max(best, (j - i + 1) * (j - i + 1) + search(rest, seen));
            }
        }
        seen.put(list, best);
        return best;
    }
}
