package atlas.atlevel;

/** A ring queue of tree nodes that doubles when it fills, so one level can always be held. */
public final class NodeQueue {

    private TreeNode[] cells = new TreeNode[4];
    private int head;
    private int size;
    private int offers;
    private int polls;
    private int peak;

    public void offer(TreeNode node) {
        if (node == null) {
            throw new IllegalArgumentException("a node must not be null");
        }
        if (size == cells.length) {
            grow();
        }
        cells[(head + size) % cells.length] = node;
        size++;
        offers++;
        peak = Math.max(peak, size);
    }

    public TreeNode poll() {
        if (size == 0) {
            throw new IllegalStateException("the queue is empty");
        }
        TreeNode node = cells[head];
        cells[head] = null;
        head = (head + 1) % cells.length;
        size--;
        polls++;
        return node;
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

    public int peak() {
        return peak;
    }

    private void grow() {
        TreeNode[] bigger = new TreeNode[cells.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = cells[(head + i) % cells.length];
        }
        cells = bigger;
        head = 0;
    }
}
