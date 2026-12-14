import java.util.HashMap;
import java.util.Map;

class LRUCache {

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

    public LRUCache(int capacity) {
        this.capacity = capacity;
        front.next = back;
        back.prev = front;
    }

    public int get(int key) {
        Entry entry = index.get(key);
        if (entry == null) {
            return -1;
        }
        detach(entry);
        attachAtFront(entry);
        return entry.value;
    }

    public void put(int key, int value) {
        Entry entry = index.get(key);
        if (entry != null) {
            entry.value = value;
            detach(entry);
            attachAtFront(entry);
            return;
        }
        if (index.size() == capacity) {
            Entry leastRecent = back.prev;
            detach(leastRecent);
            index.remove(leastRecent.key);
        }
        Entry fresh = new Entry(key, value);
        index.put(key, fresh);
        attachAtFront(fresh);
    }

    private void detach(Entry entry) {
        entry.prev.next = entry.next;
        entry.next.prev = entry.prev;
    }

    private void attachAtFront(Entry entry) {
        entry.next = front.next;
        entry.prev = front;
        front.next.prev = entry;
        front.next = entry;
    }
}
