package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Standalone solution: x-sum of every window by counting, sorting the distinct values and adding the top x. */
public final class XSumWindow {
    public int[] findXSum(int[] nums, int k, int x) {
        int[] answer = new int[nums.length - k + 1];
        for (int start = 0; start < answer.length; start++) {
            Map<Integer, Integer> count = new HashMap<>();
            for (int i = start; i < start + k; i++) count.merge(nums[i], 1, Integer::sum);
            List<int[]> entries = new ArrayList<>();
            for (Map.Entry<Integer, Integer> e : count.entrySet()) entries.add(new int[] {e.getValue(), e.getKey()});
            entries.sort((a, b) -> a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(b[1], a[1]));
            int sum = 0;
            for (int i = 0; i < Math.min(x, entries.size()); i++) sum += entries.get(i)[0] * entries.get(i)[1];
            answer[start] = sum;
        }
        return answer;
    }
}
