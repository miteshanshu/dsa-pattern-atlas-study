package atlas.optsearch;

/** Prints the lesson's counters and the official examples of problems 1981, 2397 and 2065. */
public final class OptSearchDemo {
    public static void main(String[] args) {
        show("3 items cap 50", new int[]{10, 20, 30}, new int[]{60, 100, 120}, 50);
        show("9 items cap 25", new int[]{2, 3, 4, 5, 6, 7, 8, 9, 10}, new int[]{6, 5, 8, 7, 12, 9, 14, 11, 16}, 25);
        show("10 items cap 30", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, new int[]{2, 3, 4, 5, 6, 7, 8, 9, 10, 11}, 30);
        show("6 items cap 60", new int[]{12, 7, 11, 8, 9, 15}, new int[]{24, 13, 23, 15, 16, 28}, 60);

        TargetDiff1981 diff = new TargetDiff1981();
        System.out.println("1981 -> " + diff.minimizeTheDifference(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, 13)
                + " " + diff.minimizeTheDifference(new int[][]{{1}, {2}, {3}}, 100)
                + " " + diff.minimizeTheDifference(new int[][]{{1, 2, 9, 8, 7}}, 6));
        RowsCovered2397 rows = new RowsCovered2397();
        System.out.println("2397 -> " + rows.maximumRows(new int[][]{{0, 0, 0}, {1, 0, 1}, {0, 1, 1}, {0, 0, 1}}, 2)
                + " " + rows.maximumRows(new int[][]{{1}, {0}}, 1));
        PathQuality2065 path = new PathQuality2065();
        System.out.println("2065 -> " + path.maximalPathQuality(new int[]{0, 32, 10, 43}, new int[][]{{0, 1, 10}, {1, 2, 15}, {0, 3, 10}}, 49)
                + " " + path.maximalPathQuality(new int[]{5, 10, 15, 20}, new int[][]{{0, 1, 10}, {1, 2, 10}, {0, 3, 10}}, 30)
                + " " + path.maximalPathQuality(new int[]{1, 2, 3, 4}, new int[][]{{0, 1, 10}, {1, 2, 11}, {2, 3, 12}, {1, 3, 13}}, 50));
    }

    private static void show(String label, int[] weights, int[] values, int limit) {
        Knapsack plain = new Knapsack();
        int a = plain.plain(weights, values, limit);
        System.out.println(label + " plain=" + a + " calls=" + plain.calls() + " takes=" + plain.takes() + " depth=" + plain.deepest());
        Knapsack bounded = new Knapsack();
        int b = bounded.bounded(weights, values, limit);
        System.out.println(label + " bounded=" + b + " calls=" + bounded.calls() + " takes=" + bounded.takes() + " pruned=" + bounded.pruned() + " depth=" + bounded.deepest());
        Knapsack ordered = new Knapsack();
        int c = ordered.ordered(weights, values, limit);
        System.out.println(label + " ordered=" + c + " calls=" + ordered.calls() + " takes=" + ordered.takes() + " pruned=" + ordered.pruned() + " depth=" + ordered.deepest());
    }
}
