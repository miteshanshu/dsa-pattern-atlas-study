package atlas.ilist;

public final class Skiplist1206 {
    private static final int MAX_LEVEL = 16;

    private static final class Node {
        final int value;
        Node right;
        Node down;

        Node(int value) { this.value = value; }
    }

    private final Node[] levels = new Node[MAX_LEVEL];
    private int level = 1;
    private long seed = 0x9E3779B97F4A7C15L;
    private int size;

    public Skiplist1206() {
        levels[0] = new Node(Integer.MIN_VALUE);
    }

    public int size() { return size; }

    public boolean search(int target) {
        Node current = levels[level - 1];
        while (current != null) {
            if (current.right != null && current.right.value < target) {
                current = current.right;
                continue;
            }
            if (current.right != null && current.right.value == target) return true;
            current = current.down;
        }
        return false;
    }

    public void add(int num) {
        int height = search(num) ? 1 : nextLevel();
        if (height > level) {
            for (int i = level; i < height; i++) {
                levels[i] = new Node(Integer.MIN_VALUE);
                levels[i].down = levels[i - 1];
            }
            level = height;
        }
        Node[] before = new Node[height];
        Node current = levels[level - 1];
        for (int i = level - 1; i >= 0; i--) {
            while (current.right != null && current.right.value < num) current = current.right;
            if (i < height) before[i] = current;
            current = current.down;
        }
        Node down = null;
        for (int i = 0; i < height; i++) {
            Node node = new Node(num);
            node.right = before[i].right;
            before[i].right = node;
            node.down = down;
            down = node;
        }
        size++;
    }

    public boolean erase(int num) {
        Node[] before = new Node[level];
        Node current = levels[level - 1];
        for (int i = level - 1; i >= 0; i--) {
            while (current.right != null && current.right.value < num) current = current.right;
            before[i] = current;
            current = current.down;
        }
        Node top = null;
        int topLevel = -1;
        for (int i = level - 1; i >= 0; i--) {
            if (top == null && before[i].right != null && before[i].right.value == num) {
                top = before[i].right;
                topLevel = i;
            }
        }
        if (top == null) return false;
        Node node = top;
        for (int i = topLevel; i >= 0; i--) {
            Node behind = before[i];
            while (behind.right != null && behind.right != node && behind.right.value <= num) behind = behind.right;
            if (behind.right != node) return false;
            behind.right = node.right;
            node = node.down;
        }
        size--;
        return true;
    }

    private int nextLevel() {
        int height = 1;
        while (height < MAX_LEVEL && (nextRandom() & 1) == 1) height++;
        return height;
    }

    private long nextRandom() {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        return seed >>> 33;
    }
}
