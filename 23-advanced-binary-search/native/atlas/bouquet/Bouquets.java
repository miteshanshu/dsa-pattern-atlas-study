package atlas.bouquet;

/**
 * Minimum days to make bouquets: a day is feasible when the flowers that have opened by then hold
 * enough runs of consecutive open flowers, and a run of length r gives r / k bouquets.
 */
public final class Bouquets {

    private Bouquets() {
    }

    /** Bouquets that can be made on this day, counting each run of open flowers in order. */
    public static int bouquetsAt(int[] bloomDay, int day, int k) {
        if (bloomDay == null || k < 1) {
            return -1;
        }
        int bouquets = 0;
        int run = 0;
        for (int bloom : bloomDay) {
            if (bloom <= day) {
                run++;
                if (run == k) {
                    bouquets++;
                    run = 0;
                }
            } else {
                run = 0;
            }
        }
        return bouquets;
    }

    /** Lengths of the runs of flowers open on this day, in order. */
    public static int[] runsAt(int[] bloomDay, int day) {
        if (bloomDay == null) {
            return null;
        }
        int[] runs = new int[bloomDay.length];
        int count = 0;
        int run = 0;
        for (int bloom : bloomDay) {
            if (bloom <= day) {
                run++;
            } else if (run > 0) {
                runs[count++] = run;
                run = 0;
            }
        }
        if (run > 0) {
            runs[count++] = run;
        }
        int[] trimmed = new int[count];
        System.arraycopy(runs, 0, trimmed, 0, count);
        return trimmed;
    }

    /** True when this many bouquets of this size can be made on this day. */
    public static boolean feasible(int[] bloomDay, int bouquets, int k, int day) {
        return bouquetsAt(bloomDay, day, k) >= bouquets;
    }

    /** Fewest days to make this many bouquets of this size, or -1 when the garden is too small. */
    public static int minimumDays(int[] bloomDay, int bouquets, int k) {
        if (bloomDay == null || bloomDay.length == 0 || bouquets < 1 || k < 1) {
            return -1;
        }
        if ((long) bouquets * k > bloomDay.length) {
            return -1;
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int bloom : bloomDay) {
            if (bloom < low) {
                low = bloom;
            }
            if (bloom > high) {
                high = bloom;
            }
        }
        int answer = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (feasible(bloomDay, bouquets, k, mid)) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }
}
