/** Non-null, nondecreasing int input. Fresh output, no mutation, all int squares fit long. */
public final class SortedMagnitudeTemplate {
    private SortedMagnitudeTemplate() {}
    public static long[] squares(int[] values) {
        long[] out = new long[values.length];
        int left = 0, right = values.length - 1;
        for (int write = out.length - 1; write >= 0; write--) {
            long a = Math.abs((long) values[left]);
            long b = Math.abs((long) values[right]);
            long chosen = a > b ? values[left++] : values[right--];
            out[write] = chosen * chosen;
        }
        return out;
    }
}
