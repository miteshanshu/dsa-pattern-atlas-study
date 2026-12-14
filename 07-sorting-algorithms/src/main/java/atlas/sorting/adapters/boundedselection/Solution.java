package atlas.sorting.adapters.boundedselection;

public class Solution {
    public int findKthLargest(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums);
        if (k < 1 || k > nums.length) throw new IllegalArgumentException("invalid rank");
        java.util.PriorityQueue<Integer> kept = new java.util.PriorityQueue<>();
        for (int x : nums) {
            if (kept.size() < k) kept.offer(x);
            else if (x > kept.element()) { kept.remove(); kept.offer(x); }
        }
        return kept.element();
    }
}
