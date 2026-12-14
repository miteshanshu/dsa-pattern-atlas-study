/** Template: batch every inclusive range update into two cells, then rebuild every value with one prefix walk. */
public final class RangeUpdateTemplate {
    private RangeUpdateTemplate() { }

    /** The array of length n after each update [l, r, delta], applied in O(1) per update and O(n) once. */
    public static long[] applyUpdates(int n, int[][] updates) {
        long[] diff = new long[n + 1];
        for (int[] u : updates) {
            diff[u[0]] += u[2];
            diff[u[1] + 1] -= u[2];
        }
        long[] result = new long[n];
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            result[i] = run;
        }
        return result;
    }
}
