package atlas.sorting.nativeadapters;

import java.util.ArrayList;
import java.util.List;
public class Smaller315 {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] order = new int[n], buffer = new int[n], counts = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;
        sort(nums, order, buffer, counts, 0, n);
        List<Integer> answer = new ArrayList<>(n);
        for (int count : counts) answer.add(count);
        return answer;
    }
    private void sort(int[] values, int[] order, int[] buffer, int[] counts, int lo, int hi) {
        if (hi - lo < 2) return;
        int mid = lo + (hi - lo) / 2;
        sort(values, order, buffer, counts, lo, mid);
        sort(values, order, buffer, counts, mid, hi);
        int left = lo, right = mid, out = lo, movedFromRight = 0;
        while (left < mid || right < hi) {
            if (right == hi || (left < mid && values[order[left]] <= values[order[right]])) {
                counts[order[left]] += movedFromRight;
                buffer[out++] = order[left++];
            } else {
                buffer[out++] = order[right++];
                movedFromRight++;
            }
        }
        System.arraycopy(buffer, lo, order, lo, hi - lo);
    }
}
