package atlas.atpref;

/** ANDs every value in the range, which is the answer both fast routes must reach. */
public final class PrefOracle {

    private PrefOracle() {
    }

    public static int andRange(int left, int right) {
        if (left < 0 || right < 0 || left > right) {
            throw new IllegalArgumentException("bad range " + left + " " + right);
        }
        int value = left;
        for (int next = left + 1; next <= right; next++) {
            value &= next;
        }
        return value;
    }
}
