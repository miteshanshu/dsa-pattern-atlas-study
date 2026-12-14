package atlas.intervals;

/**
 * A segment tree over day positions that adds a value to a range and reads the largest value
 * anywhere.
 *
 * <p>Each node keeps the largest value in its stretch and a pending add for its children, so a
 * range add touches the logarithm of the days rather than every day in the range, and the maximum
 * is read at the root.
 */
public final class RangeAddMaxTree {

    private final int size;
    private final int[] best;
    private final int[] pending;

    /** A tree over the days 0 up to count - 1, all starting at zero. */
    public RangeAddMaxTree(int count) {
        this.size = Math.max(1, count);
        this.best = new int[4 * size];
        this.pending = new int[4 * size];
    }

    /** Add a value to every day from left to right, both included. */
    public void add(int left, int right, int value) {
        add(1, 0, size - 1, left, right, value);
    }

    /** The largest value anywhere in the tree. */
    public int max() {
        return best[1];
    }

    private void add(int node, int low, int high, int left, int right, int value) {
        if (right < low || high < left) {
            return;
        }
        if (left <= low && high <= right) {
            best[node] += value;
            pending[node] += value;
            return;
        }
        int mid = (low + high) >>> 1;
        add(2 * node, low, mid, left, right, value);
        add(2 * node + 1, mid + 1, high, left, right, value);
        best[node] = pending[node] + Math.max(best[2 * node], best[2 * node + 1]);
    }
}
