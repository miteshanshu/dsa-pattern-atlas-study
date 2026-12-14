[Linked List](../README.md) | [Repository root](../../README.md)

# The lesson cache, call by call

## The script

A cache of two entries and nine calls: write one under one, write two under two, read one, write three, read two, write four, read one, read three, read four. The order is written most recent first.

## The calls

- Write one under one. The cache holds one. Order: one.
- Write two under two. The cache holds one and two. Order: two, one.
- Read one. It hits, so one becomes the most recent. Order: one, two.
- Write three. The cache is full, so two, the least recent, is evicted. Order: three, one.
- Read two. It misses, and a miss changes nothing. Order: three, one.
- Write four. One is the least recent now, so it is evicted. Order: four, three.
- Read one. It misses.
- Read three. It hits and moves to the front. Order: three, four.
- Read four. It hits and moves to the front. Order: four, three.

The answers, in the order they were asked for, are one, minus one, minus one, three and four. That is the official example of problem 146.

![Diagram: Nine calls at three prices](../diagrams/lru-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Nine calls, capacity two"]
 A --> B["Two way 38 writes, no scan"]
 B --> C["Array 6 comparisons"]
 C --> D["One way 10 comparisons"]
 D --> E["All three agree"]
```

</details>

## The writes, one at a time

Each read that hits is two writes to unlink and four to attach. There are three hits, so eighteen writes. Each write that misses with room is four writes, and there are two of those, so eight. Each write that evicts is two writes for the tail, then four for the new node, and there are two of those, so twelve. Eighteen and eight and twelve is thirty eight, which is the two way route's count on this script.

The map is touched more often than the script has calls. Nine calls are nine lookups; each of the four writes adds one map insert, and each of the two evictions adds one map removal, which makes fifteen. The count is not round because the route does the work the count describes.

## What the other two routes pay

The array route moves its keys by shifting. On this script the shifts total twelve array writes and the scans total six comparisons, and the array itself is two references beyond the map. It looks cheap here, and it is, because the capacity is two.

The one way route walks to find the node before the one it moves. On this script that is ten comparisons, and the writes are nineteen: two for each of the three hits, two for each of the two inserts, and one for each of the two evictions after the walk had already found the predecessor.

## Why the lesson uses a small capacity

A capacity of two makes every call in the script either a hit, a miss with room or an eviction, and it makes the order short enough to write down. What it cannot show is growth, because there is nothing to grow over.

That is what the two hundred call script is for. On it, the two way route compares nothing at any capacity, the array route's comparisons go from sixty one to four hundred and seventy to one thousand six hundred and eighty one as the capacity goes from four to eight to sixteen, and the one way route's go from two hundred and forty five to seven hundred and forty two to one thousand six hundred and eighty one.

## What the numbers say

- Thirty eight writes and no comparisons is the two way route, and the absence of comparisons is the property worth remembering.
- Twelve array writes and six comparisons is the array route at capacity two, which is fast and does not stay fast.
- Nineteen writes and ten comparisons is the one way route, which has both structures and still walks.
- Every route holds the same entries in the same order, so the only thing that separates them is what they pay to keep it.
