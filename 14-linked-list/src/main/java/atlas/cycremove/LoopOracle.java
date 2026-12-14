package atlas.cycremove;

public final class LoopOracle {
    private LoopOracle() {
    }

    public static int entryValue(int[] values, int position) {
        if (position < 0 || position >= values.length) return -1;
        return values[position];
    }

    public static int[] afterRemoval(int[] values, int position) {
        return values.clone();
    }
}
