package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MappingCount432 {
    private static final class Bucket {
        final int count;
        Bucket previous, next;
        Key first;
        Bucket(int count) { this.count = count; }
    }
    private static final class Key {
        final String text;
        Key previous, next;
        Bucket bucket;
        Key(String text) { this.text = text; }
    }
    private final Bucket head = new Bucket(0);
    private final Bucket tail = new Bucket(0);
    private final Map<String, Key> keys = new HashMap<>();

    public MappingCount432() { head.next = tail; tail.previous = head; }

    private static Bucket insertAfter(Bucket left, int count) {
        Bucket created = new Bucket(count);
        created.previous = left;
        created.next = left.next;
        left.next.previous = created;
        left.next = created;
        return created;
    }
    private static void attach(Key key, Bucket target) {
        key.bucket = target;
        key.previous = null;
        key.next = target.first;
        if (target.first != null) target.first.previous = key;
        target.first = key;
    }
    private static void detach(Key key) {
        Bucket old = key.bucket;
        if (key.previous == null) old.first = key.next;
        else key.previous.next = key.next;
        if (key.next != null) key.next.previous = key.previous;
        key.previous = key.next = null;
        key.bucket = null;
        if (old.first == null) {
            old.previous.next = old.next;
            old.next.previous = old.previous;
            old.previous = old.next = null;
        }
    }
    public void inc(String key) {
        Objects.requireNonNull(key, "key");
        Key item = keys.get(key);
        if (item == null) {
            Bucket target = head.next;
            if (target == tail || target.count != 1) target = insertAfter(head, 1);
            item = new Key(key);
            keys.put(key, item);
            attach(item, target);
            return;
        }
        Bucket old = item.bucket;
        if (old.count == Integer.MAX_VALUE) throw new IllegalStateException("count exhausted");
        Bucket target = old.next;
        if (target == tail || target.count != old.count + 1) target = insertAfter(old, old.count + 1);
        detach(item);
        attach(item, target);
    }
    public void dec(String key) {
        Objects.requireNonNull(key, "key");
        Key item = keys.get(key);
        if (item == null) throw new IllegalArgumentException("key must exist before decrement");
        Bucket old = item.bucket;
        if (old.count == 1) {
            keys.remove(key);
            detach(item);
            return;
        }
        Bucket target = old.previous;
        if (target == head || target.count != old.count - 1) target = insertAfter(old.previous, old.count - 1);
        detach(item);
        attach(item, target);
    }
    public String getMaxKey() { return tail.previous == head ? "" : tail.previous.first.text; }
    public String getMinKey() { return head.next == tail ? "" : head.next.first.text; }
}
