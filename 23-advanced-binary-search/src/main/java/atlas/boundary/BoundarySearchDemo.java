package atlas.boundary;

/** Prints the row's lesson, the two array boundaries and both practice answers. */
public final class BoundarySearchDemo {
    private BoundarySearchDemo() { }

    public static void main(String[] args) {
        int first = BoundarySearch.firstTrue(0, 7, x -> x >= 3);
        int last = BoundarySearch.lastFalse(0, 7, x -> x >= 3);
        System.out.println("first " + first + " last " + last);

        int[] values = {1, 2, 2, 2, 5};
        System.out.println("atleast " + BoundarySearch.firstAtLeast(values, 2)
                + " below " + BoundarySearch.lastBelow(values, 2)
                + " equal " + BoundarySearch.countEqual(values, 2));

        System.out.println("q2529 " + Q2529.maximumCount(new int[] {-2, -1, -1, 1, 2, 3})
                + " then " + Q2529.maximumCount(new int[] {-3, -2, -1, 0, 0, 1, 2})
                + " then " + Q2529.maximumCount(new int[] {5, 20, 66, 1314}));

        System.out.println("q275 " + Q275.hIndex(new int[] {0, 1, 3, 5, 6})
                + " then " + Q275.hIndex(new int[] {1, 2, 100}));
    }
}
