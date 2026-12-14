package atlas.sorting.adapters.nearlystones;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int stone : stones) heap.offer(stone);
        while (heap.size() > 1) {
            int heavier = heap.remove(), lighter = heap.remove();
            if (heavier != lighter) heap.offer(heavier - lighter);
        }
        return heap.isEmpty() ? 0 : heap.remove();
    }
}
