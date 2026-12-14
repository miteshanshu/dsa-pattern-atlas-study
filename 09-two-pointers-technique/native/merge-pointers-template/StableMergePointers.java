/** Java 17. Inputs are nonnull, nondecreasing arrays; both are read-only. */
public final class StableMergePointers {
    private StableMergePointers() {}

    public static int[] merge(int[] left, int[] right) {
        int[] out = new int[Math.addExact(left.length, right.length)];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) out[k++] = left[i++];
            else out[k++] = right[j++];
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return out;
    }
}
