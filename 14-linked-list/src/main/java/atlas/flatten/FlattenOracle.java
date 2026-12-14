package atlas.flatten;

import java.util.ArrayList;
import java.util.List;

/** The expected depth first order, read from the chain without touching a link. */
public final class FlattenOracle {
    private FlattenOracle() {
    }

    public static List<Integer> order(FlatNode head) {
        List<Integer> out = new ArrayList<>();
        collect(head, out);
        return out;
    }

    private static void collect(FlatNode head, List<Integer> out) {
        for (FlatNode walk = head; walk != null; walk = walk.next) {
            out.add(walk.value);
            if (walk.child != null) {
                collect(walk.child, out);
            }
        }
    }

    public static int[] array(FlatNode head) {
        List<Integer> out = order(head);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }
}
