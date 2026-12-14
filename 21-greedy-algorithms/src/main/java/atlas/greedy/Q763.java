package atlas.greedy;

import java.util.List;

/**
 * Splits a string into the most parts so that no character appears in two of them.
 *
 * <p>The last index of every character fixes how far a part must reach, and a part ends exactly where the
 * furthest last index of its characters is met. Both readings in the row's own class answer it.</p>
 */
public final class Q763 {

    private Q763() {
    }

    /** The part sizes. */
    public static List<Integer> partitionLabels(String s) {
        return PartitionLabels.partition(s);
    }

    /** The same sizes from the closure reading. */
    public static List<Integer> partitionByClosure(String s) {
        return PartitionLabels.partitionByClosure(s);
    }

    /** The same sizes by trying every set of cuts. */
    public static List<Integer> brute(String s) {
        return PartitionLabels.brute(s);
    }
}
