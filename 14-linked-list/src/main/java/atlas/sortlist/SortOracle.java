package atlas.sortlist;

import java.util.Arrays;

/** The reference: sorts a copy of the values with the library sort. */
public final class SortOracle {
    private SortOracle() {
    }

    public static int[] sorted(int[] values) {
        int[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        return copy;
    }
}
