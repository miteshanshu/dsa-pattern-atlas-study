/** Exact judge adapter: keep the largest values[i] + i seen so far and pair it with each later spot. */
class Solution {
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
