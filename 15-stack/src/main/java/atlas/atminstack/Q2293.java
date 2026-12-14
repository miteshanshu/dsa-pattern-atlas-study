package atlas.atminstack;

/** 2293. Min Max Game: halve the array, taking the minimum of each even pair and the maximum of each odd pair. */
public final class Q2293 {
    private Q2293() {}

    public static int minMaxGame(int[] nums) {
        int[] current = nums.clone();
        while (current.length > 1) {
            int[] next = new int[current.length / 2];
            for (int i = 0; i < next.length; i++) {
                int a = current[2 * i];
                int b = current[2 * i + 1];
                next[i] = i % 2 == 0 ? Math.min(a, b) : Math.max(a, b);
            }
            current = next;
        }
        return current[0];
    }
}
