package atlas.clone;

import java.util.ArrayList;
import java.util.List;

/** The shape a copy must have, read from the original without touching a link. */
public final class CloneOracle {
    private CloneOracle() {
    }

    public static String expected(RandomNode head) {
        return RandomList.shape(head);
    }

    public static int[] values(RandomNode head) {
        List<Integer> out = new ArrayList<>();
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            out.add(walk.value);
        }
        return out.stream().mapToInt(Integer::intValue).toArray();
    }
}
