package atlas.atgas;

/** One pass over the ring: the tank decides where the next candidate start is. */
public final class GreedyTour {

    private GreedyTour() {
    }

    public static TourResult from(Tour tour, TourStats stats) {
        if (tour == null) {
            throw new IllegalArgumentException("tour must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int stops = tour.stops();
        int total = 0;
        for (int stop = 0; stop < stops; stop++) {
            total += tour.net(stop);
        }
        if (total < 0) {
            return new TourResult(-1, stops);
        }
        int tank = 0;
        int start = 0;
        stats.recordStart();
        for (int stop = 0; stop < stops; stop++) {
            tank += tour.net(stop);
            stats.recordStep();
            if (tank < 0) {
                start = stop + 1;
                tank = 0;
                stats.recordReset();
                stats.recordStart();
            }
        }
        return new TourResult(start % stops, stops);
    }
}
