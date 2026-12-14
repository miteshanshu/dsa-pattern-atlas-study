package atlas.intervals;

/**
 * Prints what {@link WeightedIntervalScheduling} answers on the row's cases, so every number the
 * pages quote comes from the run rather than from arithmetic done by hand.
 */
public final class WeightedIntervalSchedulingDemo {

    private WeightedIntervalSchedulingDemo() {
    }

    private static void show(String name, int[][] jobs) {
        System.out.println(name + " profit " + WeightedIntervalScheduling.bestProfit(jobs)
                + " count " + WeightedIntervalScheduling.bestCount(jobs)
                + " sorted " + WeightedIntervalScheduling.sortByEnd(jobs).length);
    }

    /** Run the demo. */
    public static void main(String[] args) {
        show("lesson", new int[][] {{1, 3, 50}, {2, 5, 20}, {4, 6, 70}, {6, 7, 60}});
        show("single", new int[][] {{1, 5, 10}});
        show("touching", new int[][] {{1, 3, 40}, {3, 5, 50}});
        show("apart", new int[][] {{1, 2, 5}, {5, 6, 7}});
        show("nested", new int[][] {{1, 10, 100}, {2, 3, 50}, {4, 5, 60}});
        show("empty", new int[][] {});
        int[][] lesson = {{1, 3, 50}, {2, 5, 20}, {4, 6, 70}, {6, 7, 60}};
        int[][] sorted = WeightedIntervalScheduling.sortByEnd(lesson);
        StringBuilder last = new StringBuilder();
        for (int i = 0; i < sorted.length; i++) {
            last.append(sorted[i][0]).append('-').append(sorted[i][1]).append(':')
                    .append(WeightedIntervalScheduling.lastCompatible(sorted, i)).append(' ');
        }
        System.out.println("lastCompatible " + last.toString().trim());
        System.out.println("q354 " + Q354.maxEnvelopes(new int[][] {{5, 4}, {6, 4}, {6, 7}, {2, 3}})
                + " then " + Q354.maxEnvelopes(new int[][] {{1, 1}, {1, 1}, {1, 1}}));
        System.out.println("q33 " + Q33.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0)
                + " then " + Q33.search(new int[] {4, 5, 6, 7, 0, 1, 2}, 3));
    }
}
