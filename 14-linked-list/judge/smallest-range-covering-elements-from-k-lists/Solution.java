import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<int[]> frontier = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int maximum = Integer.MIN_VALUE;
        for (int list = 0; list < nums.size(); list++) {
            List<Integer> values = nums.get(list);
            frontier.add(new int[]{values.get(0), list, 0});
            maximum = Math.max(maximum, values.get(0));
        }
        int bestLow = frontier.peek()[0];
        int bestHigh = maximum;
        while (true) {
            int[] smallest = frontier.poll();
            List<Integer> values = nums.get(smallest[1]);
            int next = smallest[2] + 1;
            if (next == values.size()) {
                break;
            }
            frontier.add(new int[]{values.get(next), smallest[1], next});
            maximum = Math.max(maximum, values.get(next));
            int low = frontier.peek()[0];
            if (maximum - low < bestHigh - bestLow) {
                bestLow = low;
                bestHigh = maximum;
            }
        }
        return new int[]{bestLow, bestHigh};
    }
}
