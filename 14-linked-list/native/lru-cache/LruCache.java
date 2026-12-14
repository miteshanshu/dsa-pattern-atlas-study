import java.util.HashMap;
import java.util.Map;

public final class LruCache {
    private static final class Entry {
        final int key;
        int value;
        Entry prev;
        Entry next;

        Entry(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Entry> index = new HashMap<>();
    private final Entry front = new Entry(0, 0);
    private final Entry back = new Entry(0, 0);

    public LruCache(int capacity) {
        this.capacity = capacity;
        front.next = back;
        back.prev = front;
    }

    public int get(int key) {
        Entry entry = index.get(key);
        if (entry == null) {
            return -1;
        }
        unlink(entry);
        linkAtFront(entry);
        return entry.value;
    }

    public void put(int key, int value) {
        Entry entry = index.get(key);
        if (entry != null) {
            entry.value = value;
            unlink(entry);
            linkAtFront(entry);
            return;
        }
        if (index.size() == capacity) {
            Entry leastRecent = back.prev;
            unlink(leastRecent);
            index.remove(leastRecent.key);
        }
        Entry fresh = new Entry(key, value);
        index.put(key, fresh);
        linkAtFront(fresh);
    }

    private void unlink(Entry entry) {
        entry.prev.next = entry.next;
        entry.next.prev = entry.prev;
    }

    private void linkAtFront(Entry entry) {
        entry.next = front.next;
        entry.prev = front;
        front.next.prev = entry;
        front.next = entry;
    }
}
