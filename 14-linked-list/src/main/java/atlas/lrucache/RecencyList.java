package atlas.lrucache;

import java.util.ArrayList;
import java.util.List;

/**
 * A doubly linked list of cache nodes ordered by recency, most recent first.
 * Two sentinel nodes stand at the ends, so every real node has a neighbour on both sides
 * and no operation has to special case the first or the last one.
 */
public final class RecencyList {
    private final CacheNode head = new CacheNode(-1, -1);
    private final CacheNode tail = new CacheNode(-1, -1);
    private int size;

    public RecencyList() {
        head.next = tail;
        tail.prev = head;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** Puts the node at the most recent end. */
    public void addFirst(CacheNode node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        size++;
    }

    /** Takes the node out of the list wherever it is. */
    public void unlink(CacheNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
        size--;
    }

    /** Moves an attached node to the most recent end, which is what a read does. */
    public void moveToFront(CacheNode node) {
        unlink(node);
        addFirst(node);
    }

    /** Removes and returns the least recent node. */
    public CacheNode removeLast() {
        if (isEmpty()) {
            return null;
        }
        CacheNode last = tail.prev;
        unlink(last);
        return last;
    }

    /** The keys in recency order, most recent first. */
    public List<Integer> keys() {
        List<Integer> out = new ArrayList<>();
        for (CacheNode walk = head.next; walk != tail; walk = walk.next) {
            out.add(walk.key);
        }
        return out;
    }

    /** True when every link agrees with its neighbour in both directions and the count matches. */
    public boolean isSane() {
        int seen = 0;
        CacheNode walk = head;
        while (walk != tail) {
            if (walk.next == null || walk.next.prev != walk) {
                return false;
            }
            walk = walk.next;
            seen++;
        }
        return walk == tail && seen - 1 == size;
    }
}
