/** Template: the combine step. Two sorted arrays are merged into one. On equal values the left one goes first, so the merge is stable. The count of cross inversions is the number of pairs where a left value is larger than a right value. */
public final class CombineTemplate {
    private CombineTemplate() { }

    /** The merged array, the comparisons made, and the cross inversions. */
    public record Merged(int[] values, long comparisons, long crossInversions) { }

    public static Merged merge(int[] left, int[] right) {
        if (left == null || right == null) throw new IllegalArgumentException("both arrays are required");
        int[] out = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        long comparisons = 0, cross = 0;
        while (i < left.length && j < right.length) {
            comparisons++;
            if (left[i] <= right[j]) {
                out[k++] = left[i++];
            } else {
                cross += left.length - i;
                out[k++] = right[j++];
            }
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return new Merged(out, comparisons, cross);
    }
}
