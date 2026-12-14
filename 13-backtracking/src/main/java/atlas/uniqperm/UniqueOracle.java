package atlas.uniqperm;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * A second way to write down every different order, used only by the tests: write every order of
 * the values as if they were all different, then keep the distinct ones in a sorted set.
 */
public final class UniqueOracle {
    private UniqueOracle() { }

    /** The different orders of the values, sorted as text, built without any skip rule. */
    public static List<String> sortedDistinct(int[] values) {
        int[] work = values.clone();
        TreeSet<String> seen = new TreeSet<>();
        allOrders(work, 0, seen);
        return new ArrayList<>(seen);
    }

    private static void allOrders(int[] work, int index, TreeSet<String> seen) {
        if (index == work.length) {
            seen.add(render(work));
            return;
        }
        for (int pick = index; pick < work.length; pick++) {
            swap(work, index, pick);
            allOrders(work, index + 1, seen);
            swap(work, index, pick);
        }
    }

    /** The orders as sorted text, so two runs can be compared whatever order they used. */
    public static List<String> sortedText(List<List<Integer>> permutations) {
        List<String> out = new ArrayList<>();
        for (List<Integer> one : permutations) {
            out.add(one.toString());
        }
        out.sort(null);
        return out;
    }

    private static String render(int[] values) {
        StringBuilder text = new StringBuilder("[");
        for (int index = 0; index < values.length; index++) {
            if (index > 0) {
                text.append(", ");
            }
            text.append(values[index]);
        }
        return text.append(']').toString();
    }

    private static void swap(int[] values, int one, int other) {
        int held = values[one];
        values[one] = values[other];
        values[other] = held;
    }
}
