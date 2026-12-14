package atlas.kthtwo;

/** Kth Smallest Number in Multiplication Table: count the cells at or below a candidate. */
public final class Q668 {

    private Q668() {
    }

    public static int findKthNumber(int m, int n, int k) {
        int low = 1;
        int high = m * n;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (countAtMost(m, n, mid) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    /** How many cells of the table are at or below a value: row i holds min(n, x / i). */
    static int countAtMost(int m, int n, int x) {
        int count = 0;
        for (int i = 1; i <= m; i++) {
            count += Math.min(n, x / i);
        }
        return count;
    }
}
