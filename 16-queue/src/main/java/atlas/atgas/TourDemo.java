package atlas.atgas;

/** The lesson's ring in both forms and the official examples of both problems. */
public final class TourDemo {

    private TourDemo() {
    }

    public static void main(String[] args) {
        Tour tour = new Tour(new int[] {4, 6, 7, 4}, new int[] {6, 5, 3, 5});
        System.out.println("lesson: four stops, petrol 4 6 7 4, cost 6 5 3 5");
        TourStats greedyStats = new TourStats();
        TourResult greedy = GreedyTour.from(tour, greedyStats);
        System.out.println("greedy " + greedy + " " + greedyStats);
        TourStats simulatedStats = new TourStats();
        TourResult simulated = SimulatedTour.from(tour, simulatedStats);
        System.out.println("simulated " + simulated + " " + simulatedStats);
        Tour blocked = new Tour(new int[] {2, 3, 4}, new int[] {3, 4, 3});
        System.out.println("blocked " + GreedyTour.from(blocked, new TourStats()) + " / "
                + SimulatedTour.from(blocked, new TourStats()));
        System.out.println("1184 first -> " + Q1184.distanceBetweenBusStops(new int[] {1, 2, 3, 4}, 0, 1));
        System.out.println("1184 second -> " + Q1184.distanceBetweenBusStops(new int[] {1, 2, 3, 4}, 0, 2));
        System.out.println("1184 third -> " + Q1184.distanceBetweenBusStops(new int[] {1, 2, 3, 4}, 0, 3));
        System.out.println("1326 first -> " + Q1326.minTaps(5, new int[] {3, 4, 1, 1, 0, 0}));
        System.out.println("1326 second -> " + Q1326.minTaps(3, new int[] {0, 0, 0, 0}));
    }
}
