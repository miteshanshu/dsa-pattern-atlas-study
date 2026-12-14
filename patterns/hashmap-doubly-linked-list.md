# HashMap + Doubly Linked List

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/27-lru-cache.md) | [Root](../README.md)

## Central idea and why it works

One structure finds an entry and the other says what order the entries are in. A hash map finds a key in constant time and cannot say which entry is oldest. A doubly linked list keeps an order and, given a node, can take it out or put it at either end in constant time, but it cannot find a key without a walk.

Put together, each covers the other's blind spot, and the whole thing is constant time per call. The trick that makes them work as a pair is what the map stores: not the value, but the node. The node is the same object in the list and in the map, so moving it inside the list never invalidates the map, and removing it from the map never requires a search in the list.

![Diagram: One finds, one orders](diagrams/hashmap-doubly-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The map gives the node"]
 A --> B["The list gives the order"]
 B --> C["Sentinels remove the edge cases"]
 C --> D["Unlink and attach are constant"]
 D --> E["Keep the two in step"]
```

</details>

## Recognition and preconditions

Use this when two questions have to be answered about the same set of objects, one about a key and one about an order, and both have to be fast.

- The map's value has to be a reference to the node, not a copy of the data, or the two structures drift apart.
- The order has to change on the calls that matter, which means a read is a write to the list even though nothing new is stored.
- A node in the middle of the list has to be removable without a walk, which means two links per node and a sentinel at each end.
- Every insert and every removal has to touch both structures in the same call, or the invariants break silently.
- The capacity or the eviction rule has to be enforced before the insert, not after.

## Template implementation

The template is the cache's write from the linked-list chapter: a hit refreshes and moves, a miss evicts from the tail and inserts at the front.

```java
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
```

## Complexity and when to choose it

Both calls are constant time: one map operation, a fixed number of link writes, and no scan. The space is one node per entry, one map entry per node and two sentinels, so it is linear in the capacity.

Choose it whenever a fixed size collection has to answer by key and also evict by age or by use. The same shape answers a least recently used cache, a least frequently used cache with a second order inside each frequency, an ordered set of items that have to be found by name, and a session store that expires the oldest entry first.

Do not choose it when the order never changes, when the collection has no capacity, or when the keys are dense small integers and an array of slots is simpler.

## Where it goes wrong

- Storing values in the map instead of nodes, which forces the list to be searched on every read.
- Forgetting the sentinels, so the first and last nodes need their own branch in every operation.
- Removing a node from the list and forgetting its map entry, which leaves a key that can never be found and never be evicted.
- Adding to the map before the eviction, which lets the collection exceed its capacity for one call.
- Comparing with the wrong side of a boundary, as an expiry does, which is a whole class of off-by-one bugs in time-based versions of this structure.
- Trusting the node count instead of checking both directions, which lets a broken backward link pass unnoticed.
