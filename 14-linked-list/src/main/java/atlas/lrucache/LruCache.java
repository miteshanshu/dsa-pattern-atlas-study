package atlas.lrucache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A least recently used cache in constant time.
 * The map answers which node holds a key, and the recency list answers what to throw away,
 * so a read is one map lookup plus one move and a write that overflows is one eviction plus one insert.
 */
public final class LruCache {
    private final int capacity;
    private final Map<Integer, CacheNode> where = new HashMap<>();
    private final RecencyList order = new RecencyList();

    public LruCache(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        this.capacity = capacity;
    }

    /** The value stored under the key, or minus one when it is absent. A hit makes the entry the most recent. */
    public int get(int key) {
        CacheNode node = where.get(key);
        if (node == null) {
            return -1;
        }
        order.moveToFront(node);
        return node.value;
    }

    /** Stores the value, refreshing an existing key and evicting the least recent entry when the cache is full. */
    public void put(int key, int value) {
        CacheNode node = where.get(key);
        if (node != null) {
            node.value = value;
            order.moveToFront(node);
            return;
        }
        if (where.size() == capacity) {
            CacheNode evicted = order.removeLast();
            where.remove(evicted.key);
        }
        CacheNode fresh = new CacheNode(key, value);
        order.addFirst(fresh);
        where.put(key, fresh);
    }

    /** Runs a script of operations, where a row starting with zero is a read and one starting with one is a write. */
    public int[] answersOf(int[][] ops) {
        List<Integer> answers = new ArrayList<>();
        for (int[] op : ops) {
            if (op[0] == 0) {
                answers.add(get(op[1]));
            } else {
                put(op[1], op[2]);
            }
        }
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }

    /** Runs a script of operations and keeps only its effect on the cache. */
    public void run(int[][] ops) {
        answersOf(ops);
    }

    public int size() {
        return where.size();
    }

    public boolean contains(int key) {
        return where.containsKey(key);
    }

    /** The keys in recency order, most recent first. */
    public List<Integer> keys() {
        return order.keys();
    }

    /** True when the map and the list still agree about every entry. */
    public boolean isSane() {
        if (!order.isSane() || where.size() != order.size() || where.size() > capacity) {
            return false;
        }
        for (CacheNode node : where.values()) {
            if (!order.keys().contains(node.key)) {
                return false;
            }
        }
        return true;
    }

    /** The keys in recency order as one line, for printing. */
    public String orderText() {
        List<Integer> keys = new ArrayList<>(order.keys());
        if (keys.isEmpty()) {
            return "empty";
        }
        StringBuilder out = new StringBuilder();
        for (int key : keys) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(key);
        }
        return out.toString();
    }
}
