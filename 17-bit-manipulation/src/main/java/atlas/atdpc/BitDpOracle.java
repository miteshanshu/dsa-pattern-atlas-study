package atlas.atdpc;

/** Counts each value's set bits from scratch, which is the table both fast routes must match. */
public final class BitDpOracle {

    private BitDpOracle() {
    }

    public static int[] table(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative limit " + n);
        }
        int[] counts = new int[n + 1];
        for (int value = 0; value <= n; value++) {
            counts[value] = count(value);
        }
        return counts;
    }

    public static int count(int value) {
        int remaining = value;
        int bits = 0;
        while (remaining != 0) {
            bits += remaining & 1;
            remaining >>>= 1;
        }
        return bits;
    }

    public static int total(int n) {
        return BitDpWalk.sum(table(n));
    }
}
