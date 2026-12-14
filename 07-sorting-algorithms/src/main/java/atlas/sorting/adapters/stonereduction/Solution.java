package atlas.sorting.adapters.stonereduction;

public class Solution {
    public int lastStoneWeight(int[] stones) {
        java.util.Objects.requireNonNull(stones);
        java.util.PriorityQueue<Integer> q = new java.util.PriorityQueue<>(java.util.Comparator.reverseOrder());
        for (int s : stones) {
            if (s <= 0) throw new IllegalArgumentException("positive stones required");
            q.offer(s);
        }
        while (q.size() > 1) {
            int big = q.remove(), small = q.remove();
            if (big != small) q.offer(big - small);
        }
        return q.isEmpty() ? 0 : q.remove();
    }
}
