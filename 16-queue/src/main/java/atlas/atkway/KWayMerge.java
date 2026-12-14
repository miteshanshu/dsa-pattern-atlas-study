package atlas.atkway;

/** Merges k sorted runs by taking the smallest head each time. */
public final class KWayMerge {

    private KWayMerge() {
    }

    public static int[] merge(SortedRun[] runs, MergeStats stats) {
        if (runs == null) {
            throw new IllegalArgumentException("runs must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int total = 0;
        for (SortedRun run : runs) {
            if (run == null) {
                throw new IllegalArgumentException("a run must not be null");
            }
            total += run.size();
        }
        int[] merged = new int[total];
        int filled = 0;
        RunHeap heap = new RunHeap(runs, stats);
        for (int index = 0; index < runs.length; index++) {
            if (runs[index].hasNext()) {
                heap.offer(index);
            }
        }
        while (!heap.isEmpty()) {
            int run = heap.poll();
            merged[filled++] = runs[run].advance();
            if (runs[run].hasNext()) {
                heap.offer(run);
            }
        }
        return merged;
    }
}
