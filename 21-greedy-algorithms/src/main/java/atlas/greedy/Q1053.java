package atlas.greedy;

/**
 * Finds the largest array smaller than the given one that exactly one swap can reach.
 *
 * <p>Scan from the right for the first place where a smaller value sits to the left, then swap in the largest
 * value that is still smaller, taking the leftmost occurrence of it so the result stays as large as possible.</p>
 *
 * <p>Trying every single swap is the check.</p>
 */
public final class Q1053 {

    private Q1053() {
    }

    /** The largest array below the input reachable with exactly one swap. */
    public static int[] prevPermOpt1(int[] arr) {
        int n = arr.length;
        for (int i = n - 2; i >= 0; i--) {
            int best = -1;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[i] && (best < 0 || arr[j] > arr[best])) {
                    best = j;
                }
            }
            if (best >= 0) {
                int j = best;
                while (j - 1 > i && arr[j - 1] == arr[best]) {
                    j--;
                }
                int[] out = arr.clone();
                int swap = out[i];
                out[i] = out[j];
                out[j] = swap;
                return out;
            }
        }
        return arr.clone();
    }

    /** The same answer by trying every single swap. */
    public static int[] brute(int[] arr) {
        int[] best = null;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int[] tried = arr.clone();
                int swap = tried[i];
                tried[i] = tried[j];
                tried[j] = swap;
                if (compare(tried, arr) < 0 && (best == null || compare(tried, best) > 0)) {
                    best = tried;
                }
            }
        }
        return best == null ? arr.clone() : best;
    }

    private static int compare(int[] one, int[] other) {
        for (int i = 0; i < one.length; i++) {
            if (one[i] != other[i]) {
                return Integer.compare(one[i], other[i]);
            }
        }
        return 0;
    }
}
