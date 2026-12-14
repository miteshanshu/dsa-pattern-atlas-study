[Linked List](../README.md) | [Repository root](../../README.md)

# LRU Cache

## The row and what it asks

This row is the twenty seventh of the chapter, the last one, and the only one about a structure rather than a reordering. The source maps it to one technique label, HashMap + Doubly Linked List, and the label names both halves of the answer: a map that finds an entry by key, and a list that keeps the entries in the order they were last used.

The problem is a cache of fixed capacity that answers two calls in constant time. A read returns the value stored under a key, or minus one when the key is absent. A write stores a value under a key, and when the cache is already full it drops the entry that has gone unused the longest. Both calls also move the entry they touch to the most recent end, because the whole point of the order is to say what to throw away next.

A hash map alone cannot answer that second question. It knows which entries exist and it can find any of them in constant time, but it has no idea which one is oldest, and finding the oldest by looking at every entry costs a walk per write. A linked list alone can keep the order, but finding a key in it costs a walk per call. The row's technique is the pair: the map points straight at the node, the list orders the nodes, and each structure covers what the other cannot.

The row's own problem, 146 LRU Cache, is already held in this chapter's solution set, so the practice slots go to two problems that keep a map and an ordered structure in step without being caches.

![Diagram: A map for finding, a list for ordering](../diagrams/27-lru-cache.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Cache of two entries"]
 A --> B["Map finds the node"]
 B --> C["List keeps recency"]
 C --> D["Read moves to front"]
 D --> E["Write evicts the tail"]
 E --> F["Both constant time"]
```

</details>

## Why the two structures have to agree

The map's values are not the cached values on their own: they are the nodes, and each node carries the key, the value and its two neighbours in the recency list. That is what lets a read do its whole job with one map lookup and a few link writes, without ever walking the list.

Keeping the two in step is the work. A node that is in the map but not in the list is invisible to eviction. A node that is in the list but not in the map is unreachable by key and will never leave. Every insert adds to both, every eviction removes from both, and a read changes only the list.

Two sentinel nodes stand at the ends of the list, one before the most recent entry and one after the least recent. They mean that every real node has a neighbour on both sides, so unlinking the first entry and unlinking a middle one are the same four writes, and no operation has to ask whether it is at an end.

## The lesson sequence

A cache of two entries and nine calls: write one under one, write two under two, read one, write three, read two, write four, read one, read three, read four.

- After the two writes the order is two, one.
- The read of one makes it the most recent, so the order is one, two.
- The write of three evicts two, the least recent, and the order is three, one.
- The read of two misses and changes nothing, so the order is still three, one.
- The write of four evicts one, and the order is four, three.
- The read of one misses. The read of three answers three and moves it to the front, and the read of four answers four and does the same.

The answers are one, minus one, minus one, three and four, which is the official example of problem 146 read as a script.

## Three routes and what they cost

A hash lookup is one call to the map, a pointer write is one assignment to a link or to an array slot that holds a reference, and a comparison is one equality test during a scan. Assigning a stored value is one write per write call in all three routes, so it is not counted.

- The two way route is the map plus a doubly linked list with two sentinels. On the lesson it makes fifteen hash lookups and thirty eight pointer writes and never compares anything, because nothing is ever scanned.
- The array route is the map plus an array of keys in recency order, moved by shifting. On the lesson it makes the same fifteen lookups, twelve array writes and six comparisons, and it holds two references beyond the map.
- The one way route is the map plus a singly linked list, so finding the node before the one being moved costs a walk. On the lesson it makes fifteen lookups, nineteen pointer writes and ten comparisons.

On nine calls the two way route is not the cheapest in writes, and that is worth seeing rather than hiding: six writes for a move and six for an evicting write is more than an array shift over two entries. What separates them is what grows. On a fixed script of two hundred calls, the two way route makes no comparisons at any capacity, while the array route compares sixty one times at capacity four, four hundred and seventy times at capacity eight and one thousand six hundred and eighty one times at capacity sixteen, and the one way route compares two hundred and forty five, seven hundred and forty two and one thousand six hundred and eighty one times at the same capacities. The work per call is constant only in the two way route.

## What the answer has to keep true

- The answers agree with a reference cache built from a library map that keeps its own access order, on the lesson and on two hundred random scripts.
- The order agrees with the reference too, most recent first, after every script.
- The cache never holds more than its capacity, and every key in the map is reachable in the list.
- The list agrees with itself in both directions: every forward link is matched by a backward one, and the count matches the number of nodes.
- Writing an existing key refreshes it and evicts nothing, and the evicted entry is the least recent one rather than the smallest key.
- A read of a missing key changes nothing, and a cache of one entry keeps only the newest.

## The shape of the work

- A cache of one entry: every write evicts the entry before it, and every read of the old key misses.
- A read that hits: two writes to unlink and four to attach at the front, and the answer is the stored value.
- A write that hits: the value is replaced and the node moves to the front, and nothing is evicted.
- A write that misses with room: the node is attached at the front and added to the map.
- A write that misses when full: the tail is unlinked, its key is dropped from the map, and the new node is attached at the front.
- Repeated keys: the map holds one node per key, so a second write of the same key is the hit case and never a duplicate.

## Where this goes next

The last row of the chapter is also the bridge out of it. Nothing here walks a chain; the list exists so that the map's entries have an order, and the work is keeping two structures agreeing about the same objects. The two practice problems do the same thing in different clothes: a token manager whose map holds expiries and whose heap holds the order to drop them, and a rating system whose map holds each dish's cuisine and whose per-cuisine set holds the ranking.
