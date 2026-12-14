public final class TwoWayTemplate {
    // Non-null input, valid half-open bounds; no stability guarantee.
    public static int partition(int[] values, int from, int to, int threshold) {
        int left = from, right = to;
        while (left < right) {
            if (values[left] < threshold) left++;
            else {
                int saved = values[left];
                values[left] = values[--right];
                values[right] = saved;
            }
        }
        return left;
    }
}
