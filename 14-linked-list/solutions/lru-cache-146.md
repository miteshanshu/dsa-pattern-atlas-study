[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 146. LRU Cache

Medium. A cache of a fixed capacity answers a lookup by key and stores a value by key. When it is full, the entry that was used least recently is dropped. Both calls have to run in constant average time. The official limits are a capacity from one to three thousand, keys up to ten thousand, values up to a hundred thousand, and at most two hundred thousand calls.

## The examples

- A cache of capacity two, storing one then two, reading one, storing three, reading two answers minus one, then storing four and reading one answers minus one, and reading three and four answers three and four.

## The solution

Two structures share one set of nodes. A map from a key to its node makes a lookup constant, and a doubly linked list keeps the nodes in the order they were used, most recent at the front. Two sentinel nodes stand in front of the first entry and behind the last, so that an insertion at the front and a removal at the back are the same writes as anywhere else.

A lookup that finds the key moves its node to the front and answers the value. A store of an existing key updates the value and moves the node to the front. A store of a new key first drops the entry behind the tail sentinel when the cache is full, which is the least recently used one, then makes a node, puts it in the map and links it at the front.

The move is the technique of the row: the node is detached with two writes and attached with two more, and because both of its neighbours are reachable from the node itself, neither step needs a walk.

## What it costs

Every call is constant: one map lookup, one detach of two writes and one attach of two writes. Memory is one node per entry plus the two sentinels, and the map.

## How it relates to the row

This is the row's structure used for its own sake. The removal of a node in hand and the attach at the front are the two calls of the lesson, and the sentinels are the way the ends stop being special cases.

![Diagram: The cache](../diagrams/list-links-solution-146.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map finds the entry"] --> B["List keeps the order of use"] --> C["A use moves it to the front"] --> D["Evict behind the tail sentinel"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

A hash map alone cannot tell you which entry is the least recently used without looking at all of them. Ask what order you need to keep, and how cheaply a node in that order can be moved.

</details>

<details>
<summary>Hint 2</summary>

Keep the entries in a doubly linked list, most recent at the front, and keep a map from the key to the node. A lookup that finds the key has to change the order as well as answer.

</details>

<details>
<summary>Hint 3</summary>

Put a dummy node in front and behind. Then linking at the front and dropping at the back never have to test for an empty list, and the node behind the back dummy is exactly the entry to evict.

</details>

## The accepted source

The class is kept in the chapter at native/lru-cache/LruCache.java, and the judge adapter is judge/lru-cache/Solution.java.

```java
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
```
