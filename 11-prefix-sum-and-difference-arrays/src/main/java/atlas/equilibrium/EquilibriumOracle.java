package atlas.equilibrium;

/** Direct checks that add each side again for every question, used only by tests and the demo. */
public final class EquilibriumOracle {
    private EquilibriumOracle() { }

    private static long sum(int[] a, int from, int to) {
        long s = 0;
        for (int i = from; i < to; i++) s += a[i];
        return s;
    }

    public static int[] allIndices(int[] a) {
        int[] found = new int[a.length];
        int count = 0;
        for (int i = 0; i < a.length; i++) if (sum(a, 0, i) == sum(a, i + 1, a.length)) found[count++] = i;
        return java.util.Arrays.copyOf(found, count);
    }

    public static long[] leftRightDifferences(int[] a) {
        long[] gap = new long[a.length];
        for (int i = 0; i < a.length; i++) gap[i] = Math.abs(sum(a, 0, i) - sum(a, i + 1, a.length));
        return gap;
    }

    public static int minAverageDifferenceIndex(int[] a) {
        int n = a.length, bestIndex = 0;
        long best = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long front = sum(a, 0, i + 1) / (i + 1);
            long back = i == n - 1 ? 0 : sum(a, i + 1, n) / (n - i - 1);
            if (Math.abs(front - back) < best) {
                best = Math.abs(front - back);
                bestIndex = i;
            }
        }
        return bestIndex;
    }

    /** Tries every pair of cuts and adds each part directly. */
    public static int goodSplits(int[] a) {
        int n = a.length;
        long count = 0;
        for (int i = 1; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long left = sum(a, 0, i), mid = sum(a, i, j), right = sum(a, j, n);
                if (left <= mid && mid <= right) count++;
            }
        }
        return (int) (count % 1_000_000_007L);
    }
}
