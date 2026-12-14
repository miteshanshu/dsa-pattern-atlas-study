package atlas.twopointers;

public final class SortedPairQueriesDemo {
    private SortedPairQueriesDemo() {}

    public static void main(String[] args) {
        int[] values = {-4, -1, -1, 0, 2, 2, 5};
        System.out.println("Any witness for 1: " + SortedPairQueries.anyWitness(values, 1));
        System.out.println(
                "First witness for 1: " + SortedPairQueries.firstWitnessByBinarySearch(values, 1));
        System.out.println("Index pairs below 1: " + SortedPairQueries.countBelow(values, 1));
        System.out.println(
                "Index pairs in [1, 1]: " + SortedPairQueries.countInRange(values, 1, 1));
        System.out.println(
                "All index pairs: "
                        + SortedPairQueries.countInRange(values, Long.MIN_VALUE, Long.MAX_VALUE));
    }
}
