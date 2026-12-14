import java.util.ArrayList;
import java.util.List;

/** Template: the pick or not pick decision. At every index the recursion makes two calls, one that leaves the item out and one that takes it, and a leaf keeps a copy of the current list. The tree has 2^n leaves and 2^(n+1) - 1 calls. */
public final class PickNotPickTemplate {
    private PickNotPickTemplate() { }

    /** Every subset of the items, in the order of the recursion. */
    public static List<List<Integer>> all(int[] items) {
        if (items == null || items.length > 20) throw new IllegalArgumentException("items missing or too many");
        List<List<Integer>> out = new ArrayList<>();
        decide(items, 0, new ArrayList<>(), out);
        return out;
    }

    private static void decide(int[] items, int i, List<Integer> current, List<List<Integer>> out) {
        if (i == items.length) {
            out.add(List.copyOf(current));
            return;
        }
        decide(items, i + 1, current, out);
        current.add(items[i]);
        decide(items, i + 1, current, out);
        current.remove(current.size() - 1);
    }

    /** The calls made for n items, which is 2^(n+1) - 1. */
    public static long calls(int n) {
        if (n < 0 || n > 30) throw new IllegalArgumentException("size outside 0 to 30");
        return (1L << (n + 1)) - 1;
    }
}
