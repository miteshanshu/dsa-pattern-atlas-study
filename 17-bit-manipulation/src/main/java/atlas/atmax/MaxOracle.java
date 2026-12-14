package atlas.atmax;

/** Compares every pair, which is the answer both fast routes must reach. */
public final class MaxOracle {

    private MaxOracle() {
    }

    public static int best(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int best = 0;
        for (int i = 0; i < values.length; i++) {
            for (int j = i; j < values.length; j++) {
                best = Math.max(best, values[i] ^ values[j]);
            }
        }
        return best;
    }
}
