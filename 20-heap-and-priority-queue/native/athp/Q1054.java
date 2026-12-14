package atlas.athp;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** LeetCode 1054. Distant Barcodes. */
public final class Q1054 {

    private Q1054() {
    }

    /**
     * A rearrangement of the barcodes in which no two neighbours are equal.
     *
     * <p>The barcode with the most copies left is the one most likely to collide with itself, so the
     * counts are put in a max heap. Two of the most frequent are taken at a time and written next to
     * each other, which guarantees they differ, and both go back with one fewer copy.</p>
     */
    public static int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int code : barcodes) {
            counts.merge(code, 1, Integer::sum);
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((x, y) -> y[1] - x[1]);
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            heap.add(new int[] {entry.getKey(), entry.getValue()});
        }
        int[] out = new int[barcodes.length];
        int at = 0;
        while (!heap.isEmpty()) {
            int[] first = heap.poll();
            out[at++] = first[0];
            first[1]--;
            if (heap.isEmpty()) {
                break;
            }
            int[] second = heap.poll();
            out[at++] = second[0];
            second[1]--;
            if (first[1] > 0) {
                heap.add(first);
            }
            if (second[1] > 0) {
                heap.add(second);
            }
        }
        return out;
    }
}
