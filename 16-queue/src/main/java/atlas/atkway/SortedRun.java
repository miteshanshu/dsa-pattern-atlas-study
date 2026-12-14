package atlas.atkway;

/** One sorted run of numbers with a cursor that only moves forward. */
public final class SortedRun {

    private final int[] values;
    private int cursor;

    public SortedRun(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("a run must not be null");
        }
        for (int i = 1; i < values.length; i++) {
            if (values[i - 1] > values[i]) {
                throw new IllegalArgumentException("a run is sorted from small to large");
            }
        }
        this.values = values.clone();
    }

    public int size() {
        return values.length;
    }

    public boolean hasNext() {
        return cursor < values.length;
    }

    /** The value the cursor stands on, or the largest int when the run is spent. */
    public int head() {
        return hasNext() ? values[cursor] : Integer.MAX_VALUE;
    }

    public int advance() {
        if (!hasNext()) {
            throw new IllegalStateException("the run is spent");
        }
        return values[cursor++];
    }

    public int read() {
        return cursor;
    }
}
