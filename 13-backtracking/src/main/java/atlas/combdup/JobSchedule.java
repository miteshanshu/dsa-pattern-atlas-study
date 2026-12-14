package atlas.combdup;

import java.util.Arrays;

/**
 * Standalone solution for problem 1723: the same search as the cookie bags, with the jobs sorted
 * largest first and the branches of equal worker load skipped, plus a prune when a worker already
 * carries at least the best answer found so far.
 */
public final class JobSchedule {
    private JobSchedule() { }

    public static int minimumTimeRequired(int[] jobs, int k) {
        if (jobs == null || k < 1 || k > jobs.length) {
            throw new IllegalArgumentException("jobs are required and k must be between 1 and the number of jobs");
        }
        int[] sorted = jobs.clone();
        Arrays.sort(sorted);
        for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
            int swap = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = swap;
        }
        int[] loads = new int[k];
        return walk(sorted, 0, loads, Integer.MAX_VALUE);
    }

    private static int walk(int[] jobs, int index, int[] loads, int best) {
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
