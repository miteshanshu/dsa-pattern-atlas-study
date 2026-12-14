package atlas.lrucache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Three ways to keep a least recently used cache, measured.
 * A hash lookup is one call to the map, a pointer write is one assignment to a link or to an array
 * slot that holds a reference, and a comparison is one equality test during a walk or a scan.
 * Assigning a stored value is one write per put in all three routes, so it is not counted.
 */
public final class LruRoutes {
    private int hashLookups;
    private int pointerWrites;
    private int comparisons;
    private int remembered;

    public int hashLookups() {
        return hashLookups;
    }

    public int pointerWrites() {
        return pointerWrites;
    }

    public int comparisons() {
        return comparisons;
    }

    public int remembered() {
        return remembered;
    }

    public void reset() {
        hashLookups = 0;
        pointerWrites = 0;
        comparisons = 0;
        remembered = 0;
    }

    /** Route one: a map from key to node plus a doubly linked list with two sentinels, so both ends are constant time. */
    public int[] twoWay(int capacity, int[][] ops) {
        reset();
        Map<Integer, CacheNode> where = new HashMap<>();
        CacheNode head = new CacheNode(-1, -1);
        CacheNode tail = new CacheNode(-1, -1);
        head.next = tail;
        tail.prev = head;
        List<Integer> answers = new ArrayList<>();
        for (int[] op : ops) {
            hashLookups++;
            CacheNode node = where.get(op[1]);
            if (op[0] == 0) {
                if (node == null) {
                    answers.add(-1);
                    continue;
                }
                detach(node);
                attach(head, node);
                answers.add(node.value);
            } else if (node != null) {
                node.value = op[2];
                detach(node);
                attach(head, node);
            } else {
                if (where.size() == capacity) {
                    CacheNode last = tail.prev;
                    detach(last);
                    hashLookups++;
                    where.remove(last.key);
                }
                CacheNode fresh = new CacheNode(op[1], op[2]);
                attach(head, fresh);
                hashLookups++;
                where.put(op[1], fresh);
            }
        }
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }

    private void detach(CacheNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
        pointerWrites += 2;
    }

    private void attach(CacheNode head, CacheNode node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        pointerWrites += 4;
    }

    /** Route two: a map from key to value plus an array of keys in recency order, moved by shifting. */
    public int[] scanArray(int capacity, int[][] ops) {
        reset();
        Map<Integer, Integer> values = new HashMap<>();
        List<Integer> recency = new ArrayList<>();
        remembered += capacity;
        List<Integer> answers = new ArrayList<>();
        for (int[] op : ops) {
            hashLookups++;
            Integer key = op[1];
            if (op[0] == 0) {
                Integer value = values.get(key);
                if (value == null) {
                    answers.add(-1);
                    continue;
                }
                int at = indexOf(recency, key);
                for (int i = at; i > 0; i--) {
                    recency.set(i, recency.get(i - 1));
                    pointerWrites++;
                }
                recency.set(0, key);
                pointerWrites++;
                answers.add(value);
            } else if (values.containsKey(key)) {
                values.put(key, op[2]);
                int at = indexOf(recency, key);
                for (int i = at; i > 0; i--) {
                    recency.set(i, recency.get(i - 1));
                    pointerWrites++;
                }
                recency.set(0, key);
                pointerWrites++;
            } else {
                if (values.size() == capacity) {
                    int last = recency.remove(recency.size() - 1);
                    pointerWrites++;
                    hashLookups++;
                    values.remove(last);
                }
                values.put(key, op[2]);
                hashLookups++;
                recency.add(0, key);
                pointerWrites++;
            }
        }
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }

    private int indexOf(List<Integer> keys, int key) {
        for (int i = 0; i < keys.size(); i++) {
            comparisons++;
            if (keys.get(i) == key) {
                return i;
            }
        }
        return -1;
    }

    /** Route three: a map from key to node plus a singly linked list, so finding the neighbour costs a walk. */
    public int[] oneWay(int capacity, int[][] ops) {
        reset();
        Map<Integer, CacheNode> where = new HashMap<>();
        CacheNode head = new CacheNode(-1, -1);
        int size = 0;
        List<Integer> answers = new ArrayList<>();
        for (int[] op : ops) {
            hashLookups++;
            CacheNode node = where.get(op[1]);
            if (op[0] == 0) {
                if (node == null) {
                    answers.add(-1);
                    continue;
                }
                CacheNode before = before(head, node);
                before.next = node.next;
                pointerWrites++;
                node.next = head.next;
                head.next = node;
                pointerWrites += 2;
                answers.add(node.value);
            } else if (node != null) {
                node.value = op[2];
                CacheNode before = before(head, node);
                before.next = node.next;
                pointerWrites++;
                node.next = head.next;
                head.next = node;
                pointerWrites += 2;
            } else {
                if (size == capacity) {
                    CacheNode before = head;
                    while (before.next.next != null) {
                        comparisons++;
                        before = before.next;
                    }
                    comparisons++;
                    CacheNode last = before.next;
                    before.next = last.next;
                    pointerWrites++;
                    hashLookups++;
                    where.remove(last.key);
                    size--;
                }
                CacheNode fresh = new CacheNode(op[1], op[2]);
                fresh.next = head.next;
                head.next = fresh;
                pointerWrites += 2;
                hashLookups++;
                where.put(op[1], fresh);
                size++;
            }
        }
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }

    private CacheNode before(CacheNode head, CacheNode node) {
        CacheNode walk = head;
        while (walk.next != node) {
            comparisons++;
            walk = walk.next;
        }
        comparisons++;
        return walk;
    }
}
