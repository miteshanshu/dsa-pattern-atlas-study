# AllOne: direct node lookup with count buckets

[Repository](../../README.md) | [Main note](../notes/01-hashmap-basics.md) | [Practice route](../problem-sets/hashmap-basics-practice.md)

## Contract and why a count map is not enough

[Official problem](https://leetcode.com/problems/all-oone-data-structure/), Hard 432. Increment a key, decrement an existing key, and return any minimum-count or maximum-count key. Empty extrema return an empty string. Each function must run in O(1) average time.

A plain map from key to count handles updates but scans all keys for extrema. That baseline has linear min/max queries. A tree of counts adds order but logarithmic updates. The required unit changes allow a more specific structure: nonempty count buckets in increasing linked order and a direct key-to-node map.

## Representation and invariant

Head and tail are sentinel buckets. Real buckets have positive counts in strict increasing order. Each owns a doubly linked list of key nodes. Each key node knows its bucket, previous key and next key. The HashMap points straight to that owned key node.

No bucket is empty, no key appears twice, and every mapped node belongs to the bucket matching its current count. The first real bucket contains minimum keys; the last contains maximum keys. Returning a bucket's first key node is constant pointer work, not iteration over a sparse hash set.

## Move only to a neighboring count

A new key joins count 1, creating that bucket immediately after head if missing. Incrementing count c needs c+1. If the next bucket has that count, use it. Otherwise create one immediately after the old bucket. No other count can lie strictly between consecutive integers, so this insertion preserves order.

A decrement from c>1 needs c-1 and symmetrically uses or creates the previous bucket. At c=1, remove the key from the map and its bucket. Every move detaches the key in constant pointer work, removes an emptied old bucket, and attaches the key to the target. Target creation occurs before detaching the old node, so its links remain available when the old bucket is removed.

## Dry run

Increment hello twice: the only real bucket has count 2 and owns hello. Its former empty count 1 bucket was removed. Increment leet: create count 1 before count 2. Minimum returns leet; maximum returns hello. Decrement hello: move it into count 1 and remove empty count 2. Both keys now tie, and either may be returned. Remove both by decrementing once more; head points to tail and both extrema are empty strings.

A nonexistent decrement is invalid by the official contract. The class rejects it. Counts use int with an explicit overflow check before an increment from Integer.MAX_VALUE. That extension exceeds the official operation bound but avoids silent overflow. Null keys are rejected. The class is not thread-safe and makes no claim of transactional recovery from allocation failure.

![Diagram: map-count-432](../diagrams/map-count-432.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["hello count two<br/>Only bucket two exists"] --> B["Increment new leet<br/>Create bucket one before two"]
 B --> C["Min leet, max hello<br/>Decrement hello next"]
 C --> D["Move hello into bucket one<br/>Remove empty bucket two"]
 D --> E["Both keys tie at count one<br/>Either key is a valid extremum"]
```

</details>

## Original native Java 17

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class AllOne {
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

    public AllOne() { head.next = tail; tail.previous = head; }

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
```

## Costs and checks

Each update performs a constant number of HashMap operations and pointer changes. Under the hash-distribution assumption and bounded key costs, the whole update is average/amortized expected O(1), with possible HashMap resizing. Extrema use endpoint pointers in O(1) without hashing. With n live keys, there are at most n nonempty buckets, so auxiliary structure is O(n), excluding key text storage.

The average qualification does not disappear merely because the linked part is worst-case constant. Independent native checks compare 600000 seeded transitions and full drains against a scanning count map. JUnit adds 80000 random endpoint checks, official examples, ties, empty transitions and invalid decrements. No online acceptance claim.
