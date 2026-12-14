package atlas.real;

/**
 * Binary search over a real-valued answer: the interval is halved a fixed number of times instead of
 * being run to equality, because a real answer is never hit exactly.
 */
public final class RealAnswerSearch {

    /** Enough halvings to take any starting width in this chapter below one part in a billion. */
    private static final int HALVINGS = 100;

    private RealAnswerSearch() {
    }

    /**
     * The smallest largest gap that can be reached by adding at most {@code k} stations between the given
     * sorted positions.
     */
    public static double minMaxGap(int[] stations, int k) {
        if (stations == null || stations.length < 2) {
            throw new IllegalArgumentException("at least two stations are needed");
        }
        if (k < 0) {
            throw new IllegalArgumentException("the station budget must not be negative");
        }
        for (int i = 1; i < stations.length; i++) {
            if (stations[i] < stations[i - 1]) {
                throw new IllegalArgumentException("the stations must be sorted");
            }
        }
        double low = 0.0;
        double high = stations[stations.length - 1] - stations[0];
        for (int step = 0; step < HALVINGS; step++) {
            double middle = (low + high) / 2.0;
            if (stationsNeeded(stations, middle) > k) {
                low = middle;
            } else {
                high = middle;
            }
        }
        return high;
    }

    /** How many new stations are needed so that no gap is wider than the given width. */
    static int stationsNeeded(int[] stations, double width) {
        if (width <= 0.0) {
            return Integer.MAX_VALUE;
        }
        int needed = 0;
        for (int i = 1; i < stations.length; i++) {
            double gap = stations[i] - stations[i - 1];
            needed += (int) Math.ceil(gap / width) - 1;
            if (needed > 1_000_000) {
                return Integer.MAX_VALUE;
            }
        }
        return needed;
    }
}
