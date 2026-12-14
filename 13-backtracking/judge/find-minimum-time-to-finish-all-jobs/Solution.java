import java.util.Arrays;

/** Exact judge adapter for LeetCode 1723. */
class Solution {
    public int minimumTimeRequired(int[] jobs, int k) {
        int[] sorted = jobs.clone();
        Arrays.sort(sorted);
        for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
            int swap = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = swap;
        }
        return walk(sorted, 0, new int[k], Integer.MAX_VALUE);
    }

    private int walk(int[] jobs, int index, int[] loads, int best) {
        if (index == jobs.length) {
            int worst = 0;
            for (int load : loads) {
                worst = Math.max(worst, load);
            }
            return Math.min(best, worst);
        }
        for (int worker = 0; worker < loads.length; worker++) {
            if (worker > 0 && loads[worker] == loads[worker - 1]) {
                continue;
            }
            if (loads[worker] + jobs[index] >= best) {
                continue;
            }
            loads[worker] += jobs[index];
            best = walk(jobs, index + 1, loads, best);
            loads[worker] -= jobs[index];
            if (loads[worker] == 0) {
                break;
            }
        }
        return best;
    }
}
