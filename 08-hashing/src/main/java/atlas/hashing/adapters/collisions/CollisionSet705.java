package atlas.hashing.adapters.collisions;

public class CollisionSet705 {
    private static final class Node {
        final int key;
        Node next;
        Node(int key, Node next) { this.key = key; this.next = next; }
    }
    private final Node[] buckets = new Node[1024];
    public CollisionSet705() { }
    private int index(int key) { return key & (buckets.length - 1); }
    public void add(int key) {
        if (!contains(key)) buckets[index(key)] = new Node(key, buckets[index(key)]);
    }
    public void remove(int key) {
        int bucket = index(key);
        Node previous = null;
        for (Node node = buckets[bucket]; node != null; node = node.next) {
            if (node.key == key) {
                if (previous == null) buckets[bucket] = node.next;
                else previous.next = node.next;
                return;
            }
            previous = node;
        }
    }
    public boolean contains(int key) {
        for (Node node = buckets[index(key)]; node != null; node = node.next)
            if (node.key == key) return true;
        return false;
    }
}
