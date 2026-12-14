package atlas.previousgreater;

/** The references: plain loops that share no code with any of the compiled routes. */
public final class PgOracle {
    private static final long MOD = 1_000_000_007L;

    private PgOracle() {
    }

    public static int[] previousGreater(int[] a) {
        int[] answers = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            answers[i] = -1;
            for (int j = i - 1; j >= 0; j--) {
                if (a[j] > a[i]) {
                    answers[i] = j;
                    break;
                }
            }
        }
        return answers;
    }

    /** Every interval split, which is the statement's definition and is only used on short arrays. */
    public static int mctFromLeafValues(int[] arr) {
        int n = arr.length;
        int[][] best = new int[n][n];
        int[][] largest = new int[n][n];
        for (int i = 0; i < n; i++) {
            int top = 0;
            for (int j = i; j < n; j++) {
                top = Math.max(top, arr[j]);
                largest[i][j] = top;
            }
        }
        for (int length = 2; length <= n; length++) {
            for (int i = 0; i + length - 1 < n; i++) {
                int j = i + length - 1;
                int bestHere = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int candidate = best[i][k] + best[k + 1][j] + largest[i][k] * largest[k + 1][j];
                    bestHere = Math.min(bestHere, candidate);
                }
                best[i][j] = bestHere;
            }
        }
        return best[0][n - 1];
    }

    /** Every subarray, its smallest value and its total, which is the statement read literally. */
    public static long totalStrength(int[] strength) {
        long total = 0;
        for (int i = 0; i < strength.length; i++) {
            long sum = 0;
            int smallest = Integer.MAX_VALUE;
            for (int j = i; j < strength.length; j++) {
                sum += strength[j];
                smallest = Math.min(smallest, strength[j]);
                total = (total + (smallest % MOD) * (sum % MOD)) % MOD;
            }
        }
        return total;
    }
}
