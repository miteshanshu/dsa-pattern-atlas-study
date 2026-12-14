package atlas.dellist;

public final class DeleteOracle {
    private int[] data = new int[0];

    public int size() { return data.length; }

    public void addLast(int value) {
        int[] next = new int[data.length + 1];
        for (int i = 0; i < data.length; i++) next[i] = data[i];
        next[data.length] = value;
        data = next;
    }

    public int removeFirst() {
        if (data.length == 0) throw new IllegalStateException("empty list");
        int value = data[0];
        removeAt(0);
        return value;
    }

    public boolean removeValue(int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                removeAt(i);
                return true;
            }
        }
        return false;
    }

    public int removeAll(int target) {
        int removed = 0;
        int[] next = new int[data.length];
        int n = 0;
        for (int value : data) {
            if (value == target) {
                removed++;
            } else {
                next[n++] = value;
            }
        }
        int[] trimmed = new int[n];
        System.arraycopy(next, 0, trimmed, 0, n);
        data = trimmed;
        return removed;
    }

    public int removeAt(int index) {
        if (index < 0 || index >= data.length) throw new IllegalArgumentException("index " + index);
        int value = data[index];
        int[] next = new int[data.length - 1];
        for (int i = 0; i < index; i++) next[i] = data[i];
        for (int i = index + 1; i < data.length; i++) next[i - 1] = data[i];
        data = next;
        return value;
    }

    public int removeDuplicates() {
        int removed = 0;
        int[] next = new int[data.length];
        int n = 0;
        for (int i = 0; i < data.length; i++) {
            if (i > 0 && data[i] == data[i - 1]) {
                removed++;
            } else {
                next[n++] = data[i];
            }
        }
        int[] trimmed = new int[n];
        System.arraycopy(next, 0, trimmed, 0, n);
        data = trimmed;
        return removed;
    }

    public int[] toArray() { return data.clone(); }
}
