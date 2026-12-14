package atlas.intervals;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 315 Count of Smaller Numbers After Self: for each value, how many later values are
 * smaller.
 *
 * <p>A Fenwick tree over the ranks of the values is walked from the right, so the count of
 * smaller values seen so far is one prefix query and each value is added in one update.
 */
public final class Q315 {

    private Q315() {
    }

    /** The count of smaller values after each position. */
    public static List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = lowerBound(sorted, nums[i]) + 1;
        }
        int[] tree = new int[sorted.length + 2];
        List<Integer> counts = new ArrayList<>();
        for (int i = n - 1; i >= 0; i--) {
            counts.add(0, query(tree, rank[i] - 1));
            update(tree, rank[i]);
        }
        return counts;
    }

    private static int lowerBound(int[] sorted, int value) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (sorted[mid] < value) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    private static void update(int[] tree, int index) {
        for (int i = index; i < tree.length; i += i & -i) {
            tree[i] += 1;
        }
    }

    private static int query(int[] tree, int index) {
        int total = 0;
        for (int i = index; i > 0; i -= i & -i) {
            total += tree[i];
        }
        return total;
    }
}
