package atlas.prefixextreme;

/** Standalone solution: keep the largest values[i] + i seen so far and pair it with each later spot. */
public final class BestSightseeingPair {
    public int maxScoreSightseeingPair(int[] values) {
        int bestLeft = values[0];
        int best = Integer.MIN_VALUE;
        for (int j = 1; j < values.length; j++) {
            best = Math.max(best, bestLeft + values[j] - j);
            bestLeft = Math.max(bestLeft, values[j] + j);
        }
        return best;
    }
}
