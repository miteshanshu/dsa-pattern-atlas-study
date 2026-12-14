package atlas.intervals;

/** LeetCode 1306 Jump Game III: whether a zero can be reached by jumping by the value at each index. */
public final class Q1306 {

    private Q1306() {
    }

    /** True when some reachable index holds zero. */
    public static boolean canReach(int[] arr, int start) {
        if (arr == null || arr.length == 0 || start < 0 || start >= arr.length) {
            return false;
        }
        boolean[] seen = new boolean[arr.length];
        int[] stack = new int[arr.length];
        int size = 0;
        stack[size++] = start;
        seen[start] = true;
        while (size > 0) {
            int at = stack[--size];
            if (arr[at] == 0) {
                return true;
            }
            int down = at - arr[at];
            int up = at + arr[at];
            if (down >= 0 && !seen[down]) {
                seen[down] = true;
                stack[size++] = down;
            }
            if (up < arr.length && !seen[up]) {
                seen[up] = true;
                stack[size++] = up;
            }
        }
        return false;
    }
}
