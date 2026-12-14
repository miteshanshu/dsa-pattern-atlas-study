package atlas.atpair;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** Two ways to find the two values that appear once: partition on a set bit, or count. */
public final class PairWalk {

    private PairWalk() {
    }

    /** The XOR of the whole array is the XOR of the two singles, and any set bit of it splits them apart. */
    public static PairStats split(int[] values) {
        require(values);
        int both = 0;
        for (int value : values) {
            both ^= value;
        }
        if (both == 0) {
            throw new IllegalArgumentException("no two values appear once");
        }
        int bit = both & -both;
        int first = 0;
        int second = 0;
        for (int value : values) {
            if ((value & bit) == 0) {
                first ^= value;
            } else {
                second ^= value;
            }
        }
        return new PairStats(values.length, bit, Math.min(first, second), Math.max(first, second));
    }

    /** Counting names both values without needing a bit to split them. */
    public static PairStats byCounting(int[] values) {
        require(values);
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : values) {
            counts.merge(value, 1, Integer::sum);
        }
        int[] singles = new int[2];
        int found = 0;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                if (found == 2) {
                    throw new IllegalArgumentException("more than two values appear once");
                }
                singles[found++] = entry.getKey();
            }
        }
        if (found != 2) {
            throw new IllegalArgumentException("fewer than two values appear once");
        }
        Arrays.sort(singles);
        int bit = (singles[0] ^ singles[1]) & -(singles[0] ^ singles[1]);
        return new PairStats(values.length, bit, singles[0], singles[1]);
    }

    private static void require(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
    }
}
