[Linked List](../README.md) | [Repository root](../../README.md)

# Three ways to keep the order

## The one thing all three share

Every route here answers the same calls with the same values and the same order. What separates them is the structure that holds the order, and the cost of that structure is what the row is about. A hash lookup is one call to the map, a pointer write is one assignment to a link or to an array slot that holds a reference, and a comparison is one equality test during a scan.

## The map and a doubly linked list

The map's value is the node, and the node is in a doubly linked list ordered by recency. The front sentinel's successor is the most recent entry and the tail sentinel's predecessor is the least recent one.

A read is one lookup, two writes to unlink and four to attach, which is six writes and no comparisons. A write that hits is the same six writes and one value assignment. A write that misses with room is four writes and one map insert. A write that misses when full adds an eviction: two writes, one map removal, then the insert.

This is the route the row teaches, and it is the only one of the three whose work per call does not depend on the capacity.

## The map and an array of keys

The map holds the values, and an array holds the keys in recency order with the most recent at index zero. A read finds its value in the map and then finds its key in the array, which is a scan, and moves it to the front by shifting everything before it right.

The scan is the cost. Its length is the position of the key in the recency order, so it averages half the capacity on a uniform script and reaches the full capacity when the key is the least recent one. The shift is the same length. Both grow with the capacity, and the array itself is one reference per slot beyond what the map holds.

The route is worth knowing because it is the one people write first: it is simple, it is obviously correct, and it is fine for a cache of four.

## The map and a singly linked list

The map's value is the node, and the nodes are in a singly linked list ordered by recency. A read is one lookup and then a walk to find the node before the one it is about to move, because a singly linked node has no backward link.

The walk is the cost, and it is the same walk the array route pays as a scan. Eviction pays it twice: once to find the node before the tail, and the tail itself is then unlinked with one write.

This route is the instructive failure. It has the map and it has a list, and it is still linear per call, because the list it chose cannot unlink a node it has been handed.

![Diagram: Only the first route stays constant](../diagrams/lru-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["Map and two way list"]
 B --> C["Map and array of keys"]
 C --> D["Map and one way list"]
 D --> E["Only the first stays constant"]
```

</details>

## The three side by side on the lesson

The lesson is nine calls against a cache of two, and all three routes give one, minus one, minus one, three and four.

- The two way route makes fifteen hash lookups and thirty eight pointer writes and no comparisons.
- The array route makes fifteen lookups, twelve array writes and six comparisons, and holds two extra references.
- The one way route makes fifteen lookups, nineteen pointer writes and ten comparisons.

Read that again before drawing a conclusion: on nine calls the two way route writes the most. Its six writes per move are more than an array shift over two entries, and its eviction writes more than a single unlink of a tail it had already walked to. A route that is constant per call is not automatically cheaper on a tiny input.

## Where the difference shows

On a fixed script of two hundred calls over sixteen keys, the picture inverts as the capacity grows.

- At capacity four the two way route makes two hundred and ninety six lookups and four hundred and sixty writes, the array route one hundred and fifty seven writes and sixty one comparisons, and the one way route two hundred and thirty writes and two hundred and forty five comparisons.
- At capacity eight the two way route makes two hundred and seventy six lookups and seven hundred and twenty two writes, the array route five hundred and forty six writes and four hundred and seventy comparisons, and the one way route three hundred and sixty one writes and seven hundred and forty two comparisons.
- At capacity sixteen the two way route makes two hundred and sixteen lookups and one thousand and twenty four writes, the array route one thousand six hundred and ninety seven writes and one thousand six hundred and eighty one comparisons, and the one way route five hundred and twelve writes and one thousand six hundred and eighty one comparisons.

The two way route's comparisons stay at zero at every capacity, and its writes rise only because a bigger cache has more hits and every hit moves a node. The scanning routes' comparisons rise with the capacity, which is the growth the row is about.

## How to choose

Choose the two way route whenever both calls have to be constant time, which is what a cache means. Choose the array route when the capacity is small and fixed, or when the recency order has to be read out often and an array reads better than a list. Choose the one way route only when the list is never asked to remove a node it was handed, which is a different problem from this one.

There is a fourth option the language offers: a library map that keeps its own access order, which is the reference the tests use. It is the right answer in production and the wrong answer in an interview that asks what is inside it.
