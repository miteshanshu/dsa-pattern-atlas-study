package atlas.optsearch;

/**
 * Two references for the same question, both written without a bound. The table reference fills a table over the
 * capacity. The enumeration reference tries every subset of the items for a list short enough to allow it.
 */
public final class KnapsackOracle {
    private KnapsackOracle() { }

    public static int table(int[] weights, int[] values, int limit) {
        if (weights == null || values == null || weights.length != values.length || limit < 0) {
            return 0;
        }
        int[] best = new int[limit + 1];
        for (int i = 0; i < weights.length; i++) {
            for (int room = limit; room >= weights[i]; room--) {
                best[room] = Math.max(best[room], best[room - weights[i]] + values[i]);
            }
        }
        return best[limit];
    }

    public static int enumerate(int[] weights, int[] values, int limit) {
        if (weights == null || values == null || weights.length != values.length || limit < 0) {
            return 0;
        }
        int best = 0;
        for (int mask = 0; mask < (1 << weights.length); mask++) {
            int used = 0;
            int carried = 0;
            for (int i = 0; i < weights.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    used += weights[i];
                    carried += values[i];
                }
            }
            if (used <= limit) {
                best = Math.max(best, carried);
            }
        }
        return best;
    }
}
