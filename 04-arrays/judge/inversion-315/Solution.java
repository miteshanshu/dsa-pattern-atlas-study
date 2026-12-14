import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.io.*;



/** LeetCode 315 output shape, backed by the strict suffix-count routine. */
class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int[] counts = InversionCounts.smallerToRight(nums);
        List<Integer> result = new ArrayList<>(counts.length);
        for (int count : counts) result.add(count);
        return result;
    }
}



/** Strict inversions. Input stays unchanged; counts use long. */
final class InversionCounts {
    private InversionCounts() { }

    public static long byMergeSort(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] values = input.clone();
        return sortAndCount(values, new int[values.length], 0, values.length);
    }

    private static long sortAndCount(int[] a, int[] work, int lo, int hi) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = sortAndCount(a, work, lo, mid)
                + sortAndCount(a, work, mid, hi);
        int left = lo;
        int right = mid;
        int out = lo;
        while (left < mid && right < hi) {
            if (a[left] <= a[right]) {
                // Equal values do not form strict inversions.
                work[out++] = a[left++];
            } else {
                work[out++] = a[right++];
                count += mid - left;
            }
        }
        while (left < mid) work[out++] = a[left++];
        while (right < hi) work[out++] = a[right++];
        System.arraycopy(work, lo, a, lo, hi - lo);
        return count;
    }

    public static long byFenwick(int[] input) {
        int[] smaller = smallerToRight(input);
        long count = 0;
        for (int value : smaller) count += value;
        return count;
    }

    /** Each result[i] counts indices j > i with input[j] < input[i]. */
    public static int[] smallerToRight(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] ranks = input.clone();
        sortAndCount(ranks, new int[ranks.length], 0, ranks.length);
        int distinct = 0;
        for (int value : ranks) {
            if (distinct == 0 || value != ranks[distinct - 1]) {
                ranks[distinct++] = value;
            }
        }
        // Zero-based Fenwick storage needs no length+1 allocation.
        int[] tree = new int[distinct];
        int[] answer = new int[input.length];
        for (int i = input.length - 1; i >= 0; i--) {
            int rank = lowerBound(ranks, distinct, input[i]);
            int total = 0;
            for (int p = rank - 1; p >= 0; p = (p & (p + 1)) - 1) {
                total += tree[p];
            }
            answer[i] = total;
            // Query first: the tree represents exactly the suffix after i.
            for (int p = rank; p < tree.length; ) {
                tree[p]++;
                int next = p | (p + 1);
                if (next <= p) break;
                p = next;
            }
        }
        return answer;
    }

    private static int lowerBound(int[] sorted, int size, int target) {
        int lo = 0;
        int hi = size;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (sorted[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
