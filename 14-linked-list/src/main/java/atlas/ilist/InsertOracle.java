package atlas.ilist;

public final class InsertOracle {
    private int[] data = new int[0];

    public int size() { return data.length; }

    public void addFirst(int value) { insertAt(0, value); }

    public void addLast(int value) { insertAt(data.length, value); }

    public void insertAt(int index, int value) {
        if (index < 0 || index > data.length) throw new IllegalArgumentException("index " + index);
        int[] next = new int[data.length + 1];
        for (int i = 0; i < index; i++) next[i] = data[i];
        next[index] = value;
        for (int i = index; i < data.length; i++) next[i + 1] = data[i];
        data = next;
    }

    public void insertAfterValue(int target, int value) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                insertAt(i + 1, value);
                return;
            }
        }
        throw new IllegalStateException("no node " + target);
    }

    public void insertSorted(int value) {
        int index = 0;
        while (index < data.length && data[index] < value) index++;
        insertAt(index, value);
    }

    public int[] toArray() { return data.clone(); }
}
