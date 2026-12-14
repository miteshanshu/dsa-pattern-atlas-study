package atlas.atkway;

import java.util.Arrays;

/** The same merge done with no heap: every value collected and sorted. */
public final class MergeOracle {

    private MergeOracle() {
    }

    public static int[] merge(SortedRun[] runs) {
        if (runs == null) {
            throw new IllegalArgumentException("runs must not be null");
        }
        int total = 0;
        for (SortedRun run : runs) {
            if (run == null) {
                throw new IllegalArgumentException("a run must not be null");
            }
            total += run.size();
        }
        int[] all = new int[total];
        int filled = 0;
        for (SortedRun run : runs) {
            while (run.hasNext()) {
                all[filled++] = run.advance();
            }
        }
        Arrays.sort(all);
        return all;
    }
}
