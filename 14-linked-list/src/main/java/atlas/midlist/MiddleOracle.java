package atlas.midlist;

public final class MiddleOracle {
    private MiddleOracle() {
    }

    public static int middle(int[] values) {
        if (values.length == 0) return -1;
        return values[(values.length - 1) / 2 + ((values.length % 2 == 0) ? 1 : 0)];
    }

    public static int firstMiddle(int[] values) {
        if (values.length == 0) return -1;
        return values[(values.length - 1) / 2];
    }

    public static boolean isEven(int[] values) {
        return values.length % 2 == 0;
    }
}
