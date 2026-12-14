[Linked List](../README.md) | [Repository root](../../README.md)

# Why a map alone cannot answer this

## The question a cache is asked

Two calls have to be constant time. One asks what is stored under a key. The other stores a value and, when the cache is full, decides which entry to drop. The first call is a lookup. The second is a lookup plus a decision about order, and the decision is where the trouble is.

A hash map answers the first call in constant time and says nothing useful about the second. It knows which keys exist and where their entries are, and it has no notion of which entry was used last. Asking a map for the oldest entry is asking a structure that was built to forget order.

## What it would cost to find the oldest anyway

The obvious repair is to keep a timestamp with every entry and, when the cache is full, look at every entry to find the smallest one. That works, and it turns every evicting write into a walk over the whole cache.

The second repair is to keep the keys in an array in recency order. A read has to find its key in that array, which is a scan, and then move it to the front, which is a shift of everything before it. Both costs grow with the capacity.

The third repair is to keep the keys in a singly linked list. Finding a key still costs a walk, and worse, taking a node out of a singly linked list costs a walk to its predecessor, because the only link the node has points forward.

Each of those repairs is a real route and the row measures all three. None of them is constant time per call, and the reason is the same in each: the structure that can find a key cannot say what order the keys are in, and the structure that knows the order cannot find a key.

## The pair that answers both

The map's value is the node, not the cached value. The node is a link in a doubly linked list, and the list is ordered by recency with the most recent entry at the front. Now each structure does the one thing it is good at.

- The map answers which node holds this key, in constant time.
- The list answers which node is the least recent, in constant time, because it is always the one just before the tail sentinel.
- A node in a doubly linked list knows both of its neighbours, so taking it out costs two writes wherever it sits, and putting it at the front costs two more.

That last point is what makes the pair work rather than merely exist. A singly linked node cannot leave its place without a walk to find the node before it, which is why the one way route in this row pays comparisons on every read while the two way route pays none.

![Diagram: The map finds, the list orders](../diagrams/lru-map.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map answers which entry"]
 A --> B["It cannot say which is oldest"]
 B --> C["Order needs a second structure"]
 C --> D["Recency is a linked list"]
 D --> E["The map points into it"]
```

</details>

## What the pair costs to keep

Two structures over the same objects means two places to change. An insert adds a node to the map and a node to the front of the list. An eviction takes the tail out of the list and removes its key from the map. A read only moves a node inside the list, and the map is untouched, because the map points at the node and the node has not moved in memory.

The invariants are small enough to check on every call: the map and the list hold the same nodes, the list holds no more nodes than the capacity, and every forward link has a matching backward one. The tests in this row check exactly those three after every one of two hundred random scripts.

## When the pair is the wrong answer

If the capacity is one, a map is overhead and a single slot answers both calls. If the order never has to change, a plain array is enough and cheaper. If the keys are dense small integers and the capacity is fixed, an array of slots indexed by key can replace the map and drop hashing altogether.

The pair earns its place when both calls are frequent, the capacity is large, and the order has to be exact. That is the shape of a cache, and it is why the technique has its own label in the source.
