package atlas.sorting;

import java.util.Objects;

/** Minimal standalone templates for the two mapped pattern guides. */
public final class RangeMergeTemplates {
    private RangeMergeTemplates() { }
    public static int[] divideAndConquer(int[] input) {
        Objects.requireNonNull(input);
        if (input.length < 2) return input.clone();
        int mid = input.length / 2;
        int[] left = divideAndConquer(java.util.Arrays.copyOfRange(input, 0, mid));
        int[] right = divideAndConquer(java.util.Arrays.copyOfRange(input, mid, input.length));
        return mergeSorted(left, right);
    }
    /** Both arrays must already be sorted in nondecreasing order. */
    public static int[] mergeSorted(int[] left, int[] right) {
        Objects.requireNonNull(left); Objects.requireNonNull(right);
        int[] result = new int[Math.addExact(left.length, right.length)];
        int i = 0, j = 0;
        for (int out = 0; out < result.length; out++) {
            if (i == left.length) result[out] = right[j++];
            else if (j == right.length) result[out] = left[i++];
            else if (left[i] <= right[j]) result[out] = left[i++];
            else result[out] = right[j++];
        }
        return result;
    }
}
