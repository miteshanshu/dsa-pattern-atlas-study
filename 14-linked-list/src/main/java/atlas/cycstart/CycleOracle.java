package atlas.cycstart;

public final class CycleOracle {
    private CycleOracle() {
    }

    public static boolean hasCycle(int[] values, int position) {
        return position >= 0 && position < values.length;
    }

    public static int entryValue(int[] values, int position) {
        if (!hasCycle(values, position)) return -1;
        return values[position];
    }

    public static int tailLength(int[] values, int position) {
        if (!hasCycle(values, position)) return 0;
        return position;
    }

    public static int cycleLength(int[] values, int position) {
        if (!hasCycle(values, position)) return 0;
        return values.length - position;
    }
}
