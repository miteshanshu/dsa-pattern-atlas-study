package atlas.greedy;

/** LeetCode 941. Valid Mountain Array. */
public final class Q941 {

    private Q941() {
    }

    /**
     * Returns whether the array rises strictly to one peak and then falls strictly to its end.
     *
     * @param arr the array to test
     * @return true when the array is a mountain
     */
    public static boolean validMountainArray(int[] arr) {
        int at = 0;
        while (at + 1 < arr.length && arr[at] < arr[at + 1]) {
            at++;
        }
        if (at == 0 || at == arr.length - 1) {
            return false;
        }
        while (at + 1 < arr.length && arr[at] > arr[at + 1]) {
            at++;
        }
        return at == arr.length - 1;
    }

    /** Tries every peak and checks both slopes in full, for small inputs. */
    public static boolean brute(int[] arr) {
        if (arr.length < 3) {
            return false;
        }
        for (int peak = 1; peak < arr.length - 1; peak++) {
            boolean mountain = true;
            for (int at = 0; at < peak && mountain; at++) {
                mountain = arr[at] < arr[at + 1];
            }
            for (int at = peak; at < arr.length - 1 && mountain; at++) {
                mountain = arr[at] > arr[at + 1];
            }
            if (mountain) {
                return true;
            }
        }
        return false;
    }
}
