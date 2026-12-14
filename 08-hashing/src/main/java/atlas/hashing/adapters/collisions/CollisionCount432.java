package atlas.hashing.adapters.collisions;

import java.util.HashMap;
import java.util.Map;

public class CollisionCount432 {
    private static final class Key {
        final String text;
        Key previous, next;
        Bucket bucket;
        Key(String text) { this.text = text; }
    }
    private static final class Bucket {
        final int count;
        Bucket previous, next;
        Key first;
        Bucket(int count) { this.count = count; }
    }
    private final Bucket root = new Bucket(0);
    private final Map<String, Key> keys = new HashMap<>();
    public CollisionCount432() { root.previous = root.next = root; }
    private Bucket after(Bucket previous, int count) {
        Bucket added = new Bucket(count);
        added.previous = previous; added.next = previous.next;
        previous.next.previous = added; previous.next = added;
        return added;
    }
    private void attach(Key key, Bucket bucket) {
        key.bucket = bucket; key.previous = null; key.next = bucket.first;
        if (bucket.first != null) bucket.first.previous = key;
        bucket.first = key;
    }
    private void detach(Key key) {
        Bucket bucket = key.bucket;
        if (key.previous == null) bucket.first = key.next;
        else key.previous.next = key.next;
        if (key.next != null) key.next.previous = key.previous;
        key.previous = key.next = null;
        if (bucket.first == null) {
            bucket.previous.next = bucket.next;
            bucket.next.previous = bucket.previous;
        }
    }
    public void inc(String key) {
        Key entry = keys.get(key);
        if (entry == null) {
            entry = new Key(key);
            Bucket target = root.next != root && root.next.count == 1 ? root.next : after(root, 1);
            attach(entry, target); keys.put(key, entry);
            return;
        }
        Bucket old = entry.bucket;
        Bucket target = old.next != root && old.next.count == old.count + 1
                ? old.next : after(old, old.count + 1);
        detach(entry); attach(entry, target);
    }
    public void dec(String key) {
        Key entry = keys.get(key);
        Bucket old = entry.bucket;
        if (old.count == 1) { detach(entry); keys.remove(key); return; }
        Bucket target = old.previous != root && old.previous.count == old.count - 1
                ? old.previous : after(old.previous, old.count - 1);
        detach(entry); attach(entry, target);
    }
    public String getMaxKey() { return root.previous == root ? "" : root.previous.first.text; }
    public String getMinKey() { return root.next == root ? "" : root.next.first.text; }
}
