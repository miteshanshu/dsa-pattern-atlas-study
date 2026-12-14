package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1235. Maximum Profit in Job Scheduling. */
public final class Q1235 {

    private Q1235() {
    }

    /**
     * Returns the largest profit from a set of jobs no two of which overlap, where a job that ends at
     * a time may be followed by one that starts at that time.
     *
     * <p>The reading is the row's weighted one: the jobs are sorted by their end time and a table
     * holds the best total up to every end, so the job under consideration is either taken with the
     * best total that finishes by its start or left out, whichever is larger.</p>
     */
    public static int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(endTime[one], endTime[other]));
        int[] ends = new int[n];
        int[] best = new int[n];
        for (int place = 0; place < n; place++) {
            int index = order[place];
            ends[place] = endTime[index];
            int previous = lastFinished(ends, place, startTime[index]);
            int withIt = profit[index] + (previous < 0 ? 0 : best[previous]);
            best[place] = place == 0 ? withIt : Math.max(best[place - 1], withIt);
        }
        return n == 0 ? 0 : best[n - 1];
    }

    /** The last place whose end is at or before the given start, or minus one. */
    private static int lastFinished(int[] ends, int place, int start) {
        int low = 0;
        int high = place - 1;
        int found = -1;
        while (low <= high) {
            int middle = (low + high) >>> 1;
            if (ends[middle] <= start) {
                found = middle;
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return found;
    }
}
