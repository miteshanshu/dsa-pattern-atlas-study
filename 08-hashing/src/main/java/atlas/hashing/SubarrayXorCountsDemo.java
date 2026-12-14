package atlas.hashing;

public final class SubarrayXorCountsDemo {
    private SubarrayXorCountsDemo() {}
    public static void main(String[] args) {
        int[] values = {4, 2, 2, 6, 4};
        System.out.println("XOR 6, extend starts: " + SubarrayXorCounts.byExtendingStarts(values, 6));
        System.out.println("XOR 6, prefix pairs: " + SubarrayXorCounts.byPrefixPairs(values, 6));
        System.out.println("XOR 6, earlier frequencies: " + SubarrayXorCounts.byEarlierFrequencies(values, 6));
        System.out.println("Three zero words, XOR 0: " + SubarrayXorCounts.byEarlierFrequencies(new int[3], 0));
        System.out.println("Two negative words, XOR 0: " + SubarrayXorCounts.byEarlierFrequencies(new int[]{-1, -1}, 0));
    }
}
