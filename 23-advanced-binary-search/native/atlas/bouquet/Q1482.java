package atlas.bouquet;

/** 1482. Minimum Number of Days to Make m Bouquets. */
public final class Q1482 {

    private Q1482() {
    }

    public static int minDays(int[] bloomDay, int m, int k) {
        if (bloomDay == null || bloomDay.length == 0 || m < 1 || k < 1) {
            return -1;
        }
        if ((long) m * k > bloomDay.length) {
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
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (bouquetsAt(bloomDay, mid, k) >= m) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    static int bouquetsAt(int[] bloomDay, int day, int k) {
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
}
