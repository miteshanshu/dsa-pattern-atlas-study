package atlas.atbtrie;

/** A trie of bits: one level per bit position, and a walk that decides a bit at a time. */
public final class BitTrieWalk {

    private static final int TOP = 30;

    private int[][] child;
    private int[] through;
    private int nodes;
    private int steps;
    private long inserted;

    public BitTrieWalk() {
        this(1 << 10);
    }

    public BitTrieWalk(int capacity) {
        if (capacity < 2) {
            throw new IllegalArgumentException("capacity below two " + capacity);
        }
        child = new int[2][capacity];
        through = new int[capacity];
        java.util.Arrays.fill(child[0], -1);
        java.util.Arrays.fill(child[1], -1);
        nodes = 1;
    }

    public void insert(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("negative value " + value);
        }
        int node = 0;
        for (int bit = TOP; bit >= 0; bit--) {
            int digit = (value >>> bit) & 1;
            steps++;
            if (child[digit][node] < 0) {
                grow();
                child[digit][node] = nodes++;
            }
            node = child[digit][node];
            through[node]++;
        }
        inserted++;
    }

    /** How many inserted values x have (x xor value) below the limit. */
    public long countBelow(int value, long limit) {
        if (value < 0) {
            throw new IllegalArgumentException("negative value " + value);
        }
        if (limit <= 0) {
            return 0;
        }
        if (limit >= (1L << (TOP + 1))) {
            return inserted;
        }
        int node = 0;
        long counted = 0;
        for (int bit = TOP; bit >= 0; bit--) {
            if (node < 0) {
                return counted;
            }
            int digit = (value >>> bit) & 1;
            int limitBit = (int) ((limit >>> bit) & 1);
            steps++;
            if (limitBit == 1) {
                int same = child[digit][node];
                if (same >= 0) {
                    counted += through[same];
                }
                node = child[1 - digit][node];
            } else {
                node = child[digit][node];
            }
        }
        return counted;
    }

    public int nodes() {
        return nodes;
    }

    public int steps() {
        return steps;
    }

    private void grow() {
        if (nodes < through.length) {
            return;
        }
        int capacity = through.length * 2;
        int[] first = java.util.Arrays.copyOf(child[0], capacity);
        int[] second = java.util.Arrays.copyOf(child[1], capacity);
        java.util.Arrays.fill(first, nodes, capacity, -1);
        java.util.Arrays.fill(second, nodes, capacity, -1);
        child = new int[][] {first, second};
        through = java.util.Arrays.copyOf(through, capacity);
    }
}
