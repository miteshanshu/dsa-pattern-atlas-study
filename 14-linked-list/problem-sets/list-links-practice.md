[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one structure

The row's technique is the pair of pointer updates that keeps a chain true in both directions. The three problems below all live on that structure: a cache ordered by use, a history that keeps a page before and after the current one, and a cache ordered by frequency. Each is free and unused in both repositories before this row.

All three are Medium or Hard. The page says so rather than reaching for an Easy that does not carry the structure: the Easy problems on linked lists in both repositories are already used by one of them.

## Medium: 146, LRU Cache

A cache of a fixed capacity answers a lookup by key and stores a value by key, and when it is full it drops the entry that was used least recently. Both calls have to run in constant average time. The official limits are a capacity from one to three thousand, keys up to ten thousand, values up to a hundred thousand, and at most two hundred thousand calls.

It fits the structure closely. A map from a key to its node makes the lookup constant, and a doubly linked list ordered by use makes the eviction constant: a use moves a node to the front, which is the removal and the attach of this row, and the entry to drop is the node behind the tail sentinel. Without the second reference the move would need a walk to the node before it, which is the whole reason the structure is here.

## Medium: 1472, Design Browser History

A browser starts on a home page, visits pages, and moves back and forward a number of steps. A visit clears everything after the current page, and back and forward stop at the ends rather than failing. There is no capacity limit.

It fits the structure closely and it uses only one direction of the walk at a time. Each page is a node with a page before it and a page after it, the current page is one reference, a visit cuts the forward chain with one write, and back and forward follow one reference at a time. The cutting is the case that a singly linked list cannot do without rebuilding, because the pages after the current one have to disappear.

## Hard: 460, LFU Cache

A cache of a fixed capacity answers a lookup and stores a value, and when it is full it drops the entry with the smallest use count, breaking a tie by the least recent use. A new entry starts at a count of one, and both calls raise the count. The official limits are a capacity from zero to a hundred thousand, keys and values up to a hundred thousand, and at most two hundred thousand calls.

It fits the structure closely and it stacks one list inside another. Every frequency owns a bucket, each bucket is a doubly linked list of the keys at that frequency with the most recent at the front, and a use moves a key from one bucket to the next. A bucket that empties is dropped, and the smallest frequency in use is tracked as a number.

## What the three do not do

None of the three is solved by copying the lesson class. The first adds a map beside the list and two sentinels, the second keeps one current reference and never needs a map, and the third keeps a map of buckets as well as a map of keys.

The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which each page describes.

![Diagram: The practice route](../diagrams/list-links-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["146: drop the least recent"] --> B["1472: a visit cuts forward"] --> C["460: drop the least frequent"] --> D["Same links, other rule"]
```

</details>

## How to work through them

Start with 146 and write down what has to happen on a lookup that finds the key, because that is the whole structure in one line. Then do 1472 and note that a visit is one write rather than a rebuild. Leave 460 last, and before reading the solution ask what has to be true for the smallest frequency to be found without a search.
