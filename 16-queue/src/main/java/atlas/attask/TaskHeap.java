package atlas.attask;

/** A priority queue of job indexes, ordered by priority, then label, kept in a block as a binary heap. */
public final class TaskHeap {

    private final Job[] jobs;
    private int[] cells = new int[4];
    private int size;
    private int offers;
    private int polls;

    public TaskHeap(Job[] jobs) {
        if (jobs == null) {
            throw new IllegalArgumentException("jobs must not be null");
        }
        this.jobs = jobs;
    }

    public void offer(int index) {
        if (index < 0 || index >= jobs.length) {
            throw new IllegalArgumentException("job index out of range");
        }
        if (size == cells.length) {
            grow();
        }
        cells[size] = index;
        siftUp(size);
        size++;
        offers++;
    }

    public int poll() {
        if (size == 0) {
            throw new IllegalStateException("the priority queue is empty");
        }
        int top = cells[0];
        cells[0] = cells[size - 1];
        size--;
        if (size > 0) {
            siftDown(0);
        }
        polls++;
        return top;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int offers() {
        return offers;
    }

    public int polls() {
        return polls;
    }

    /** The job that would come out next, without removing it. */
    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("the priority queue is empty");
        }
        return cells[0];
    }

    private void siftUp(int at) {
        while (at > 0) {
            int parent = (at - 1) / 2;
            if (!before(cells[at], cells[parent])) {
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
            int right = left + 1;
            int best = at;
            if (left < size && before(cells[left], cells[best])) {
                best = left;
            }
            if (right < size && before(cells[right], cells[best])) {
                best = right;
            }
            if (best == at) {
                return;
            }
            int swap = cells[at];
            cells[at] = cells[best];
            cells[best] = swap;
            at = best;
        }
    }

    private boolean before(int a, int b) {
        if (jobs[a].priority() != jobs[b].priority()) {
            return jobs[a].priority() < jobs[b].priority();
        }
        return jobs[a].id() < jobs[b].id();
    }

    private void grow() {
        int[] bigger = new int[cells.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = cells[i];
        }
        cells = bigger;
    }
}
