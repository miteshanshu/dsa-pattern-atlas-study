package atlas.atgas;

/** Where a tour starts, or -1 when no start finishes it. */
public final class TourResult {

    private final int start;
    private final int stops;

    TourResult(int start, int stops) {
        this.start = start;
        this.stops = stops;
    }

    public int start() {
        return start;
    }

    public boolean found() {
        return start >= 0;
    }

    public int stops() {
        return stops;
    }

    @Override
    public String toString() {
        return found() ? "start " + start + " over " + stops + " stops" : "no start over " + stops + " stops";
    }
}
