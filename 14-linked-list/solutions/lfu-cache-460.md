[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 460. LFU Cache

Hard. A cache of a fixed capacity answers a lookup and stores a value. When it is full it drops the entry with the smallest use count, and a tie is broken by the least recent use. A new entry starts at a count of one, and both calls raise the count of the entry they touch. Both calls have to run in constant average time.

## The examples

- A cache of capacity two, storing one and two, reading one, storing three, reading two answers minus one, reading three answers three, storing four, then reading one answers minus one, and reading three and four answers three and four.

## The solution

Every frequency owns a bucket, and each bucket is itself a doubly linked list of the keys at that frequency, with the most recent at the front. Two maps hold the two lookups: one from a key to its node, and one from a frequency to its bucket.

A use removes the node from its bucket, raises its frequency by one and puts it at the front of the next bucket, making that bucket when it does not exist. A bucket that empties is dropped. The smallest frequency in use is kept as a number: it starts at one on an insertion and only ever rises by one when the bucket it named empties, so it never has to be searched for.

When the cache is full, the entry to drop is the node behind the last node of the smallest bucket, which is the least recently used of the least frequently used.

## What it costs

Every call is constant: two map lookups, one removal of two writes and one insertion of two writes. Memory is one node per entry, one bucket per frequency in use, and the two maps.

## How it relates to the row

This is the row's structure used twice over: a list of buckets, and a list inside every bucket. Both directions are needed in both, because a use removes a node from one bucket and inserts it into another, and the bucket that empties has to be found and dropped.

![Diagram: The frequency cache](../diagrams/list-links-solution-460.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One bucket per frequency"] --> B["Most recent at the front"] --> C["A use moves the key up"] --> D["Evict behind the lowest bucket"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

A single list ordered by use answers the least recent question and not the least frequent one. Ask what a second list per count would give you, and what has to move when a key is used.

</details>

<details>
<summary>Hint 2</summary>

Keep a map from a key to its node and a map from a frequency to a bucket of nodes. On a use, take the node out of its bucket and put it at the front of the bucket for one more.

</details>

<details>
<summary>Hint 3</summary>

Track the smallest frequency in use as a number. It is one when you insert, and it rises by one only when the bucket it names becomes empty, so a use never needs to search for the new smallest.

</details>

## The accepted source

The class is kept in the chapter at native/lfu-cache/LfuCache.java, and the judge adapter is judge/lfu-cache/Solution.java.

```java
import java.util.HashMap;
import java.util.Map;

class LFUCache {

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

    public LFUCache(int capacity) {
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
}
```
