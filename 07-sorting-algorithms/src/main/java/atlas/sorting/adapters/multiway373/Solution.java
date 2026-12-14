package atlas.sorting.adapters.multiway373;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Solution {
    private record Candidate(int row, int column, long sum) { }
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();
        if (k <= 0 || nums1.length == 0 || nums2.length == 0) return result;
        PriorityQueue<Candidate> heads = new PriorityQueue<>(Comparator.comparingLong(Candidate::sum)
                .thenComparingInt(Candidate::row).thenComparingInt(Candidate::column));
        for (int r = 0; r < Math.min(k, nums1.length); r++)
            heads.offer(new Candidate(r, 0, (long) nums1[r] + nums2[0]));
        while (result.size() < k && !heads.isEmpty()) {
            Candidate next = heads.remove(); int r = next.row(), c = next.column();
            result.add(List.of(nums1[r], nums2[c]));
            if (c + 1 < nums2.length)
                heads.offer(new Candidate(r, c + 1, (long) nums1[r] + nums2[c + 1]));
        }
        return result;
    }
}
