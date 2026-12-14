# 432 All O`one Data Structure

[Hashing](../README.md) | [Practice](../problem-sets/collision-practice.md) | [Official statement](https://leetcode.com/problems/all-oone-data-structure/)

Hard. Official statement, difficulty and Java starter checked.

The official AllOne structure stores positive counts and returns any minimum-count or maximum-count key. inc adds 1. dec subtracts 1 and is called only for an existing key; reaching 0 removes it. Empty extrema return the empty string. Keys are lowercase strings of length 1 through 10, and at most 50000 calls occur. Every operation must be average O(1).

## Recognition and baseline

A plain map of counts makes inc/dec easy but needs O(n) scanning for an extreme. A sorted map of count buckets offers O(log n) updates. The average-constant route uses the fact that each update changes a count by exactly 1. A key never jumps past an arbitrary number of existing buckets.

This is a hash-backed composite structure, not a direct collision-policy implementation. The hash map finds a key's record. A doubly linked ring orders nonempty count buckets. Each bucket owns a doubly linked list of keys. The explicit key list makes removing a known key and returning a representative O(1), without assuming that iterating a capacity-heavy hash set is constant time.

## Invariants

The root sentinel has no real keys. Following next traverses strictly increasing positive bucket counts; previous traverses decreasing counts. Every real bucket is nonempty. Each live key has exactly one record in its bucket list, and the map points to that record. Its bucket reference gives its count. First and last real buckets therefore identify minimum and maximum counts.

## Increment and decrement

For a new key, use or create count 1 immediately after root, attach a fresh key record and index it. For an existing key at count c, the target c+1 can only be its next bucket if that count exists. Otherwise create a new bucket immediately after the old one. Detach the key, delete the now-empty old bucket if needed, then attach it to the target.

For dec at count 1, detach and remove the key from the index. Otherwise use the previous bucket if its count is c-1, or create that bucket just before the old one. The target is chosen and linked before detaching the source, so removing an empty source does not invalidate target placement. Attach resets the key's bucket and its key-list links.

## Correctness

An update changes only one key's count. The adjacent-target rule preserves sorted bucket order because no integer count lies between c and c+1 or between c-1 and c. Detach preserves the remaining key-list links and removes empty buckets. Attach creates one occurrence in the selected target. The map either gains a new record, keeps the moved record, or loses a count-zero record. These operations preserve all invariants, which make first/last representative queries correct. Ties may return any key from the extreme bucket.

## Trace

Start empty. inc alpha creates bucket 1 with alpha. inc beta shares bucket 1. inc alpha moves alpha to new bucket 2. The minimum is beta and maximum alpha. dec alpha moves it back to 1 and deletes empty 2. Both extrema may now return either key. dec beta and dec alpha remove all real buckets, restoring root.next==root.previous==root. A later inc must work on that reused object.

## Complexity and boundaries

Each operation uses a constant number of ring/key-list pointer changes and expected-constant map operations. String length is bounded by 10 under the official domain; without that bound, hashing/equality would include key-length cost. Counts cannot exceed the number of calls, so int count arithmetic is safe here. There are at most n real buckets for n live keys and O(n) logical records/index entries, plus retained HashMap capacity. No bucket scan, key scan or ordered-tree lookup is hidden in the extreme getter.

The official dec precondition is deliberate. This implementation does not add behavior for dec of a missing key. Null or arbitrary mutable key objects are not part of the statement. It is not thread-safe.

## Checks and mistakes

The independent count oracle scans a TreeMap after each update and accepts any tied minimum/maximum key. One million operations across 200 streams cover transitions between shared buckets, single-key bucket removal, repeated calls, empty/refill and many ties. Each ordinary native class compiles separately; local checks are not online acceptance.

Do not leave empty buckets, forget a key's new bucket, unlink the wrong neighbor, compare a tied key to one arbitrary expected spelling, or return root's nonexistent first key when empty. A HashSet-backed bucket may look shorter, but iterator().next() is not automatically constant-time for a sparse retained backing table. The explicit key list keeps that operation visible.

## Visual explanation

![Diagram: collision count 432](../diagrams/collision-count-432.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Sentinel ring orders count buckets"] --> B["count 1: key alpha<br/>count 3: key beta, key gamma"]
 B --> C["inc alpha<br/>only adjacent count 2 is eligible"]
 C --> D["Create bucket 2 if absent<br/>move alpha, unlink empty 1"]
 D --> E["Minimum is first bucket's first key<br/>maximum is last bucket's first key"]
```

</details>

[Editable source](../diagrams/collision-count-432.mmd).

## Exact ordinary native class

```java
import java.util.HashMap;
import java.util.Map;

class AllOne {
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
    public AllOne() { root.previous = root.next = root; }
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
```

Read the [main lesson](../notes/16-hash-collisions.md) and [cost comparison](../comparisons/collision-costs-and-assumptions.md) to separate correct collision handling from performance assumptions.
