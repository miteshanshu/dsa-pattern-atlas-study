package atlas.kthtwo;

/** Kth element of two sorted arrays: one cut decides the other. */
public final class KthTwo {

    private KthTwo() {
    }

    /** The k-th smallest value of both arrays together, counting from one. */
    public static int kthElement(int[] a, int[] b, int k) {
        if (a.length > b.length) {
            return kthElement(b, a, k);
        }
        int n = a.length;
        int m = b.length;
        if (k < 1 || k > n + m) {
            throw new IllegalArgumentException("k is outside the two arrays");
        }
        int low = Math.max(0, k - m);
        int high = Math.min(k, n);
        while (low <= high) {
            int i = low + (high - low) / 2;
            int j = k - i;
            int leftA = (i == 0) ? Integer.MIN_VALUE : a[i - 1];
            int rightA = (i == n) ? Integer.MAX_VALUE : a[i];
            int leftB = (j == 0) ? Integer.MIN_VALUE : b[j - 1];
            int rightB = (j == m) ? Integer.MAX_VALUE : b[j];
            if (leftA <= rightB && leftB <= rightA) {
                return Math.max(leftA, leftB);
            }
            if (leftA > rightB) {
                high = i - 1;
            } else {
                low = i + 1;
            }
        }
        throw new IllegalStateException("no cut was right");
    }
}
