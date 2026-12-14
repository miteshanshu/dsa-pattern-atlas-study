package atlas.twopointers;

public final class PairDifferenceDemo {
    private PairDifferenceDemo() { }

    public static void main(String[] args) {
        int[] values = {3, 1, 1, 2, 2, 3};
        System.out.println("value pairs=" + PairDifferences.distinctPairs(values, 1));
        System.out.println("index pairs=" + PairDifferences.indexPairCount(values, 1));
        System.out.println("zero-gap index pairs=" + PairDifferences.indexPairCount(values, 0));
        System.out.println("at most one=" + PairDifferences.atMostCount(values, 1));
        System.out.println("rank four=" + PairDifferences.kthDistance(values, 4));
        for (var step : PairDifferences.traceDistinct(values, 1)) System.out.println(step);
    }
}
