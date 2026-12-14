package atlas.atmiss;

/** Two ways to find the one value absent from zero up to the length: fold, or subtract. */
public final class MissWalk {

    private MissWalk() {
    }

    /** The indices hold every value once, so folding them against the array leaves the absent one. */
    public static MissStats byXor(int[] values) {
        require(values);
        int fold = 0;
        for (int index = 0; index <= values.length; index++) {
            fold ^= index;
        }
        for (int value : values) {
            fold ^= value;
        }
        return new MissStats(values.length * 2 + 1, fold, fold);
    }

    /** The sum of zero up to the length minus the sum of the array is the absent value. */
    public static MissStats bySum(int[] values) {
        require(values);
        long expected = (long) values.length * (values.length + 1) / 2;
        long actual = 0;
        for (int value : values) {
            actual += value;
        }
        int missing = (int) (expected - actual);
        return new MissStats(values.length * 2 + 1, (int) (expected - actual), missing);
    }

    private static void require(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        for (int value : values) {
            if (value < 0 || value > values.length) {
                throw new IllegalArgumentException("value outside the range: " + value);
            }
        }
    }
}
