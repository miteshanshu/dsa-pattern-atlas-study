package atlas.atkway;

/** A heap of run indexes, ordered by the value each run's cursor stands on, then by the run's own index. */
public final class RunHeap {

    private final SortedRun[] runs;
    private final MergeStats stats;
    private int[] cells = new int[8];
    private int size;

    public RunHeap(SortedRun[] runs, MergeStats stats) {
        if (runs == null) {
            throw new IllegalArgumentException("runs must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        this.runs = runs;
        this.stats = stats;
    }

    public void offer(int run) {
        if (run < 0 || run >= runs.length) {
            throw new IllegalArgumentException("run out of range");
        }
        if (size == cells.length) {
            grow();
        }
        cells[size] = run;
        siftUp(size);
        size++;
        stats.recordOffer(size);
    }

    public int poll() {
        if (size == 0) {
            throw new IllegalStateException("the heap is empty");
        }
        int top = cells[0];
        size--;
        cells[0] = cells[size];
        siftDown(0);
        stats.recordPoll();
        return top;
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("the heap is empty");
        }
        return cells[0];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private boolean smaller(int left, int right) {
        stats.recordComparison();
        int a = runs[left].head();
        int b = runs[right].head();
        return a != b ? a < b : left < right;
    }

    private void siftUp(int at) {
        while (at > 0) {
            int parent = (at - 1) / 2;
            if (!smaller(cells[at], cells[parent])) {
                return;
            }
            int swap = cells[at];
            cells[at] = cells[parent];
            cells[parent] = swap;
            at = parent;
        }
    }

    private void siftDown(int at) {
        while (true) {
            int left = 2 * at + 1;
            if (left >= size) {
                return;
            }
            int smallest = left;
            int right = left + 1;
            if (right < size && smaller(cells[right], cells[left])) {
                smallest = right;
            }
            if (!smaller(cells[smallest], cells[at])) {
                return;
            }
            int swap = cells[at];
            cells[at] = cells[smallest];
            cells[smallest] = swap;
            at = smallest;
        }
    }

    private void grow() {
        int[] bigger = new int[cells.length * 2];
        System.arraycopy(cells, 0, bigger, 0, size);
        cells = bigger;
    }
}
