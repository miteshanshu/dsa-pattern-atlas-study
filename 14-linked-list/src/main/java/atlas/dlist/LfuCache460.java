package atlas.dlist;

import java.util.HashMap;
import java.util.Map;

/**
 * Least frequently used cache. Every frequency owns one bucket, each bucket is a doubly linked
 * list of its entries with the most recent at the front, and a key moves to the next bucket on
 * every use. The least frequent non-empty bucket is found through the tracked minimum.
 */
public final class LfuCache460 {
    private static final class Node {
        final int key;
        int value;
        int freq;
        Node prev;
        Node next;

        Node(int key, int value, int freq) {
            this.key = key;
            this.value = value;
            this.freq = freq;
        }
    }

    private static final class Bucket {
        final int freq;
        final Node front = new Node(0, 0, 0);
        final Node back = new Node(0, 0, 0);

        Bucket(int freq) {
            this.freq = freq;
            front.next = back;
            back.prev = front;
        }

        boolean isEmpty() {
            return front.next == back;
        }

        void addFirst(Node node) {
            node.next = front.next;
            node.prev = front;
            front.next.prev = node;
            front.next = node;
        }

        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        Node last() {
            return back.prev;
        }
    }

    private final int capacity;
    private int size;
    private int minFreq;
    private final Map<Integer, Node> nodes = new HashMap<>();
    private final Map<Integer, Bucket> buckets = new HashMap<>();

    public LfuCache460(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        Node node = nodes.get(key);
        if (node == null) {
            return -1;
        }
        touch(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }
        Node node = nodes.get(key);
        if (node != null) {
            node.value = value;
            touch(node);
            return;
        }
        if (size == capacity) {
            Bucket bucket = buckets.get(minFreq);
            Node victim = bucket.last();
            bucket.remove(victim);
            nodes.remove(victim.key);
            if (bucket.isEmpty()) {
                buckets.remove(minFreq);
            }
            size--;
        }
        Node fresh = new Node(key, value, 1);
        nodes.put(key, fresh);
        bucketOf(1).addFirst(fresh);
        minFreq = 1;
        size++;
    }

    private void touch(Node node) {
        Bucket bucket = buckets.get(node.freq);
        bucket.remove(node);
        if (bucket.isEmpty()) {
            buckets.remove(node.freq);
            if (minFreq == node.freq) {
                minFreq = node.freq + 1;
            }
        }
        node.freq++;
        bucketOf(node.freq).addFirst(node);
    }

    private Bucket bucketOf(int freq) {
        return buckets.computeIfAbsent(freq, Bucket::new);
    }

    public static String demo() {
        LfuCache460 cache = new LfuCache460(2);
        cache.put(1, 1);
        cache.put(2, 2);
        StringBuilder out = new StringBuilder().append(cache.get(1));
        cache.put(3, 3);
        out.append(' ').append(cache.get(2));
        out.append(' ').append(cache.get(3));
        cache.put(4, 4);
        out.append(' ').append(cache.get(1));
        out.append(' ').append(cache.get(3));
        out.append(' ').append(cache.get(4));
        return out.toString();
    }
}
