package atlas.atgas;

/** The same tour driven by a queue: the window of stops that is still being travelled. */
public final class SimulatedTour {

    private SimulatedTour() {
    }

    public static TourResult from(Tour tour, TourStats stats) {
        if (tour == null) {
            throw new IllegalArgumentException("tour must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int stops = tour.stops();
        TourQueue window = new TourQueue();
        int tank = 0;
        int next = 0;
        while (next < 2 * stops) {
            int stop = next % stops;
            window.offer(stop);
            stats.recordOffer(window.size());
            tank += tour.net(stop);
            next++;
            while (tank < 0 && !window.isEmpty()) {
                int dropped = window.poll();
                stats.recordPoll();
                tank -= tour.net(dropped);
                stats.recordReset();
            }
            if (window.size() == stops) {
                stats.recordStart();
                stats.recordStep();
                return new TourResult(window.peek(), stops);
            }
        }
        stats.recordStart();
        return new TourResult(-1, stops);
    }
}
