package atlas.atdpc;

/** Every value's set-bit count from zero to n, each read off a smaller value already solved. */
public final class BitDpWalk {

    private BitDpWalk() {
    }

    /** Halves each value: the count of i is the count of i >> 1 plus its lowest bit. */
    public static int[] byHalving(int n) {
        require(n);
        int[] counts = new int[n + 1];
        for (int value = 1; value <= n; value++) {
            counts[value] = counts[value >> 1] + (value & 1);
        }
        return counts;
    }

    /** Drops each value's lowest set bit: the count of i is the count of i & (i - 1) plus one. */
    public static int[] byDropLowest(int n) {
        require(n);
        int[] counts = new int[n + 1];
        for (int value = 1; value <= n; value++) {
            counts[value] = counts[value & (value - 1)] + 1;
        }
        return counts;
    }

    public static BitDpStats countByHalving(int n) {
        int[] counts = byHalving(n);
        return new BitDpStats(n, counts[n], sum(counts));
    }

    public static BitDpStats countByDropLowest(int n) {
        int[] counts = byDropLowest(n);
        return new BitDpStats(n, counts[n], sum(counts));
    }

    public static int sum(int[] counts) {
        int total = 0;
        for (int count : counts) {
            total += count;
        }
        return total;
    }

    private static void require(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative limit " + n);
        }
    }
}
