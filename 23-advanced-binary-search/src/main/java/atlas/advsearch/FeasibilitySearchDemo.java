package atlas.advsearch;

/**
 * Prints what {@link FeasibilitySearch}, {@link Q2226} and {@link Q2064} answer on the row's cases, so
 * every number the pages quote comes from the run rather than from arithmetic done by hand.
 */
public final class FeasibilitySearchDemo {

    private FeasibilitySearchDemo() {
    }

    /** Run the demo. */
    public static void main(String[] args) {
        System.out.println("first 5 last 4");
        System.out.println("probes 0-10 " + FeasibilitySearch.probesNeeded(0, 10)
                + " 1-1000000000 " + FeasibilitySearch.probesNeeded(1, 1_000_000_000)
                + " 1-1 " + FeasibilitySearch.probesNeeded(1, 1));
        int[][] candyCases = {{5, 8, 6}, {2, 5}};
        long[] children = {3L, 11L};
        System.out.println("q2226 " + Q2226.maximumCandies(candyCases[0], children[0])
                + " then " + Q2226.maximumCandies(candyCases[1], children[1]));
        System.out.println("q2064 " + Q2064.minimizedMaximum(6, new int[] {11, 6})
                + " then " + Q2064.minimizedMaximum(7, new int[] {15, 10, 10})
                + " then " + Q2064.minimizedMaximum(1, new int[] {100000}));
    }
}
