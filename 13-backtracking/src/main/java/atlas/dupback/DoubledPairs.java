package atlas.dupback;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Problem 954: whether the array can be split into pairs where one value is twice the other. The values are counted, then visited from the smallest absolute value, and each value consumes as many copies of its double as it has. */
public final class DoubledPairs {
    private DoubledPairs() { }

    /** The largest array accepted by the official constraints. */
    public static final int LIMIT = 30_000;

    public static boolean canReorder(int[] arr) {
        if (arr == null || arr.length < 2 || arr.length > LIMIT || arr.length % 2 != 0) {
            throw new IllegalArgumentException("need an even count of 2 to 30000 items");
        }
        for (int value : arr) {
            if (value < -100_000 || value > 100_000) throw new IllegalArgumentException("value outside -100000 to 100000");
        }
        Map<Integer, Integer> times = new TreeMap<>();
        for (int value : arr) times.merge(value, 1, Integer::sum);
        List<Integer> values = new ArrayList<>(times.keySet());
        values.sort(Comparator.comparingInt(Math::abs));
        for (int value : values) {
            int have = times.get(value);
            if (have == 0) continue;
            if (value == 0) {
                if (have % 2 != 0) return false;
                times.put(0, 0);
                continue;
            }
            Integer partner = times.get(2 * value);
            if (partner == null || partner < have) return false;
            times.put(2 * value, partner - have);
            times.put(value, 0);
        }
        return true;
    }
}
