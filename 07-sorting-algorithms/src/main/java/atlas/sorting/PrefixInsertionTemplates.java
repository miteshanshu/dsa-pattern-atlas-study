package atlas.sorting;

/** Minimal loop templates used by the two pattern guides. */
public final class PrefixInsertionTemplates {
    private PrefixInsertionTemplates() { }
public static void insertConsumedValues(int[] values) {
    for (int i = 1; i < values.length; i++) {
        int key = values[i];
        int hole = i;
        while (hole > 0 && values[hole - 1] > key) {
            values[hole] = values[hole - 1];
            hole--;
        }
        if (hole != i) values[hole] = key;
    }
}

public static int insertNext(int[] values, int nextIndex) {
    int key = values[nextIndex];
    int hole = nextIndex;
    while (hole > 0 && values[hole - 1] > key) {
        values[hole] = values[hole - 1];
        hole--;
    }
    if (hole != nextIndex) values[hole] = key;
    return hole;
}
}
