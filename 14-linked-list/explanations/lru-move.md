[Linked List](../README.md) | [Repository root](../../README.md)

# Moving a node, and throwing one away

## The two writes that make the rest cheap

A doubly linked node holds two references, one to the node before it and one to the node after it. Taking it out of a list is therefore two writes: its predecessor's forward link skips over it, and its successor's backward link does the same.

```
node.prev.next = node.next;
node.next.prev = node.prev;
```

Nothing else has to move. The rest of the list does not shift, no array is rewritten, and the node's own two links are cleared afterwards so a stale node cannot be reached from the list it left.

Putting a node at the front is four writes, because the front is a sentinel node and its two links both have to change along with the node's two.

```
node.prev = head;
node.next = head.next;
head.next.prev = node;
head.next = node;
```

The order of those four matters. The new node's own links are set first, then the sentinel's forward link, then the old first node's backward link. If the sentinel's forward link is written before the new node's forward link is read, the old first node is lost.

## What a read does

A read is one map lookup, and on a hit it is those two groups of writes: unlink in two, attach at the front in four. Six writes, no scan, and the same six whatever the capacity is.

The map is not touched, and that is the point of storing nodes in it rather than values. The node object is the same object before and after the move, so the map's reference is still correct. A route that stores values in the map and keys in a list has to update both structures on every read, which is exactly what the array route in this row does.

## What a write does

A write that hits is the read's six writes plus one assignment to the node's value.

A write that misses with room is the attach group: four writes and one map insert.

A write that misses when the cache is full is an eviction and an insert. The eviction takes the node just before the tail sentinel, unlinks it in two writes, and removes its key from the map with the key the node itself carries. That last detail is why the node stores its key: the map is keyed by the key, so removing an entry by node alone would need a search.

![Diagram: Six writes for a read, and the tail for a full cache](../diagrams/lru-move.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A read hits its node"]
 A --> B["Unlink it in two writes"]
 B --> C["Attach at the front in four"]
 C --> D["Six writes per read"]
 D --> E["No scan at all"]
```

</details>

## Why the sentinels are not decoration

Without sentinels, unlinking the first node and unlinking a middle node are different code, because the first node has no predecessor. Every operation would carry a branch for the ends, and the branch is where the mistakes live: a null check that is right for the front and wrong for the back, or an eviction that assumes there is always a node before the tail.

With a sentinel at each end, every real node has a predecessor and a successor, so there is one unlink and one attach, and the ends are the same code as the middle. The cost is two nodes that never hold a value, which is constant and never counted against the capacity.

The tests check the list's integrity in both directions rather than only counting nodes, because a list can have the right count and still be broken: a backward link that disagrees with the forward one turns an unlink into a corruption that only shows up two operations later.

## The order of operations that matters most

Evicting before inserting is what keeps the cache inside its capacity. Inserting first and evicting afterwards needs a capacity check that allows one extra entry, and a read between the two would see a cache that is over its bound.

Refreshing before evicting matters for the same reason on a write that hits: if the refresh happened after the capacity check, a write of an existing key into a full cache could evict a different entry for no reason.
