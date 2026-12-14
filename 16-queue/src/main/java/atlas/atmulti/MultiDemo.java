package atlas.atmulti;

/** The lesson's walk, the oracle beside it and both practice problems. */
public final class MultiDemo {

    private MultiDemo() {
    }

    public static void main(String[] args) {
        Grid lesson = new Grid(new int[][] {
            {2, 1, 1, 1, 0},
            {1, 1, 0, 1, 0},
            {1, 1, 1, 2, 0},
        });
        RottingStats stats = new RottingStats();
        System.out.println("lesson: nine fresh, two rotten");
        System.out.println("minutes " + Rotting.minutes(lesson, stats));
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + (Rotting.minutes(lesson, new RottingStats()) == RottingOracle.minutes(lesson)));
        Grid cut = new Grid(new int[][] {
            {2, 1, 0},
            {0, 0, 1},
        });
        RottingStats cutStats = new RottingStats();
        System.out.println("cut off " + Rotting.minutes(cut, cutStats));
        System.out.println("counters " + cutStats);
        RottingStats none = new RottingStats();
        System.out.println("no fresh " + Rotting.minutes(new Grid(new int[][] {{2, 2}, {2, 2}}), none));
        System.out.println("counters " + none);
        RottingStats noRotten = new RottingStats();
        System.out.println("no rotten " + Rotting.minutes(new Grid(new int[][] {{1, 1}, {1, 1}}), noRotten));
        System.out.println("counters " + noRotten);
        System.out.println("1162 first -> " + Q1162.maxDistance(new int[][] {{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}));
        System.out.println("1162 second -> " + Q1162.maxDistance(new int[][] {{1, 0, 0}, {0, 0, 0}, {0, 0, 0}}));
        System.out.println("1162 all land -> " + Q1162.maxDistance(new int[][] {{1, 1}, {1, 1}}));
        System.out.println("934 first -> " + Q934.shortestBridge(new int[][] {{0, 1}, {1, 0}}));
        System.out.println("934 second -> " + Q934.shortestBridge(new int[][] {{0, 1, 0}, {0, 0, 0}, {0, 0, 1}}));
        System.out.println("934 third -> " + Q934.shortestBridge(new int[][] {
            {1, 1, 1, 1, 1},
            {1, 0, 0, 0, 1},
            {1, 0, 1, 0, 1},
            {1, 0, 0, 0, 1},
            {1, 1, 1, 1, 1},
        }));
    }
}
