package atlas.diffarray2d;

/** Standalone solution: every op covers the corner rectangle [0, min a) x [0, min b), so the maximum count is the product of the minima. */
public final class MaxCountAfterAddition {
    public int maxCount(int m, int n, int[][] ops) {
        long a = m, b = n;
        for (int[] op : ops) {
            a = Math.min(a, op[0]);
            b = Math.min(b, op[1]);
        }
        return (int) (a * b);
    }
}
