package atlas.suffix;

/** Direct checks with no suffix array, used only by tests and the demo. */
public final class SuffixSumOracle {
    private SuffixSumOracle() { }

    public static long inclusive(int[] a, int l, int r) {
        long s = 0;
        for (int i = l; i <= r; i++) s += a[i];
        return s;
    }

    public static int maxSplitScore(String s) {
        int best = 0;
        for (int cut = 1; cut < s.length(); cut++) {
            int score = 0;
            for (int i = 0; i < cut; i++) if (s.charAt(i) == '0') score++;
            for (int i = cut; i < s.length(); i++) if (s.charAt(i) == '1') score++;
            best = Math.max(best, score);
        }
        return best;
    }

    public static int bestClosingHour(String customers) {
        int bestPenalty = Integer.MAX_VALUE, bestHour = 0;
        for (int hour = 0; hour <= customers.length(); hour++) {
            int penalty = 0;
            for (int i = 0; i < hour; i++) if (customers.charAt(i) == 'N') penalty++;
            for (int i = hour; i < customers.length(); i++) if (customers.charAt(i) == 'Y') penalty++;
            if (penalty < bestPenalty) {
                bestPenalty = penalty;
                bestHour = hour;
            }
        }
        return bestHour;
    }

    /** Tries no trade, one trade, and every pair of non-overlapping trades. */
    public static int maxProfitTwoTrades(int[] p) {
        int n = p.length, best = 0;
        for (int b1 = 0; b1 < n; b1++) {
            for (int s1 = b1 + 1; s1 < n; s1++) {
                best = Math.max(best, p[s1] - p[b1]);
                for (int b2 = s1 + 1; b2 < n; b2++) {
                    for (int s2 = b2 + 1; s2 < n; s2++) best = Math.max(best, p[s1] - p[b1] + p[s2] - p[b2]);
                }
            }
        }
        return best;
    }
}
