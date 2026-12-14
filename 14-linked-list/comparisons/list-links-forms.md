[Linked List](../README.md) | [Repository root](../../README.md)

# Five readings of one chain

## One question, five answers

The question is what a chain of nodes can be made to do, and this row answers it five ways: a forward walk, a backward walk, a list with sentinels at both ends, a list of buckets keyed by frequency, and a list that carries a map beside it. The first two only read. The last three are the shapes the practice problems use.

## The forward walk

Size and sum follow next from the head until it is nothing. On the five node list that is five steps, no save and no write. It is the cheapest thing the structure does, and it is identical to the walk of the singly linked list, because the extra reference is never touched.

## The backward walk

Sum backward follows previous from the tail and adds the same values in the other order. Five steps again, no save and no write. This is the reading a singly linked list cannot do at all, and the reason a list that only ever moves forward does not need the second reference.

## The sentinels

A list with a dummy node in front and behind turns the front and the back into ordinary positions. The least recently used cache of this row uses exactly that: two sentinel nodes that are never values, so that an insertion at the front and a removal at the back are the same four writes and two writes as anywhere else. The cost is two nodes and the discipline of never reading their values.

## The buckets

The least frequently used cache keeps one bucket per frequency, and every bucket is itself a doubly linked list of the keys at that frequency. A use removes a key from its bucket and puts it at the front of the next one, which is one removal and one insertion, and the bucket that empties is dropped. The minimum frequency is tracked as a number rather than searched for.

## The map beside the list

Both caches carry a map from a key to its node. The map is what makes the list useful: without it, finding the node for a key is a walk, and the constant time of the list's writes would be hidden behind that walk. The lesson list has no map, which is why its remove by value walks and its remove node does not.

## What the five share

All five keep the same invariant, and all five are checked against references that do not use the lesson code: an array for the list itself, a map with access order for the cache, an array of pages for the history, and a map with a clock for the frequency cache. What separates them is where the work sits: the walks pay in steps, the sentinels pay in two nodes, the buckets pay in one removal and one insertion per use, and the map pays in memory.

![Diagram: Five readings](../diagrams/list-links-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Forward walk"] --> B["Backward walk"] --> C["Sentinels at both ends"] --> D["One bucket per frequency"] --> E["A map beside the list"]
```

</details>

## When to reach for which

Reach for a forward walk when the question is about values and the list does not change. Reach for the backward walk when the answer is about the end of the list, such as the last node or the sum from the other side. Reach for sentinels when the change may happen at the front or the back. Reach for buckets when the order of use is not enough and a count decides. Carry a map whenever a key has to find its node without a walk.
