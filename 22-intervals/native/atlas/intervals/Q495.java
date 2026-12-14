package atlas.intervals;

/** LeetCode 495 Teemo Attacking: the total time covered by inclusive intervals that merge. */
public final class Q495 {

    private Q495() {
    }

    /** Total poisoned time, counting each second once even when the attacks overlap. */
    public static int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries == null || timeSeries.length == 0 || duration <= 0) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < timeSeries.length; i++) {
            if (i + 1 < timeSeries.length) {
                total += Math.min(duration, timeSeries[i + 1] - timeSeries[i]);
            } else {
                total += duration;
            }
        }
        return total;
    }
}
