package atlas.dandc;


/** Standalone solution: the k digits come as i digits from the first array and k - i from the second, so the call splits on i. For each i it solves two smaller problems, the largest subsequence of a given length from each array, and combines them by a merge that compares the rest of both sides when the front digits are equal. The best result over all i is the answer. */
public final class CreateMaximumNumber {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int m = nums1.length, n = nums2.length;
        int[] best = new int[k];
        for (int i = Math.max(0, k - n); i <= Math.min(k, m); i++) {
            int[] candidate = merge(pick(nums1, i), pick(nums2, k - i));
            if (compare(candidate, 0, best, 0) > 0) best = candidate;
        }
        return best;
    }

    private int[] pick(int[] nums, int length) {
        int[] stack = new int[length];
        int top = 0, drop = nums.length - length;
        for (int x : nums) {
            while (drop > 0 && top > 0 && stack[top - 1] < x) {
                top--;
                drop--;
            }
            if (top < length) {
                stack[top++] = x;
            } else {
                drop--;
            }
        }
        return stack;
    }

    private int[] merge(int[] a, int[] b) {
        int[] out = new int[a.length + b.length];
        int i = 0, j = 0;
        for (int k = 0; k < out.length; k++) out[k] = compare(a, i, b, j) >= 0 ? a[i++] : b[j++];
        return out;
    }

    private int compare(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        if (j == b.length) return i < a.length ? 1 : 0;
        if (i == a.length) return -1;
        return Integer.compare(a[i], b[j]);
    }
}
