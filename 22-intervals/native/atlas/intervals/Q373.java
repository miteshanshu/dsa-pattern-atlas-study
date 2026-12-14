package atlas.intervals;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

/** LeetCode 373 Find K Pairs with Smallest Sums: the smallest sums first, read off a min heap. */
public final class Q373 {

    private Q373() {
    }

    /** The k pairs with the smallest sums, ties broken by the first index and then the second. */
    public static List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> pairs = new ArrayList<>();
        if (nums1.length == 0 || nums2.length == 0 || k <= 0) {
            return pairs;
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0])
                : a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[2], b[2]));
        Set<Long> seen = new HashSet<>();
        heap.add(new int[] {nums1[0] + nums2[0], 0, 0});
        seen.add(0L);
        while (!heap.isEmpty() && pairs.size() < k) {
            int[] top = heap.poll();
            pairs.add(List.of(nums1[top[1]], nums2[top[2]]));
            if (top[1] + 1 < nums1.length && seen.add(((long) (top[1] + 1) << 32) | top[2])) {
                heap.add(new int[] {nums1[top[1] + 1] + nums2[top[2]], top[1] + 1, top[2]});
            }
            if (top[2] + 1 < nums2.length && seen.add(((long) top[1] << 32) | (top[2] + 1))) {
                heap.add(new int[] {nums1[top[1]] + nums2[top[2] + 1], top[1], top[2] + 1});
            }
        }
        return pairs;
    }
}
