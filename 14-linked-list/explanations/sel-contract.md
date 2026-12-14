[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

- Find the first match answers the position of the first node with the value, or minus one.
- Contains answers whether the value is there at all.
- Count answers how many nodes hold the value.
- Find the last match answers the position of the last node with the value, or minus one.
- Find from a start answers the position of the first match at or after a given position.
- Sorted find answers the position of the value in a chain that is in order, or minus one, and stops as soon as the values pass the target.
- Smallest and largest answer the position of the smallest and the largest value, and the first one wins a tie.
- Sentinel find answers the same as the first match, through a walk that needs no emptiness test.
- To array, size, head, tail, steps, compares and the reset answer the state.

## What it refuses

Find from a start refuses a start below zero or above the size, before any visit. Every other call accepts any value: a value that is not in the chain answers minus one, or zero, after a walk. The smallest and the largest answer minus one on the empty chain, and so does the sentinel find, after one visit.

## What the counters mean

A step is a node visited, whether or not its value is compared. A comparison is a value compared with the target, so a node skipped before the start of a find from a start costs a step and no comparison. A walk that visits nothing reports nothing: a search on the empty chain is 0 steps and 0 comparisons, and the sentinel search on the empty chain is 1 step and 1 comparison, because the sentinel itself is the node it stops on.

![Diagram: The contract](../diagrams/sel-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Nine search calls"] --> B["First, any, count, last"] --> C["From a start, and sorted"] --> D["Smallest and largest"] --> E["The sentinel walk"] --> F["Steps and comparisons"]
```

</details>

## What it does not touch

The chain is not changed by any call. The sentinel call appends a node for the length of the walk and takes it off again, so the chain, its size and its tail are the same after the call as before it. No call sorts, indexes, copies or clears anything.

## What the answer does not depend on

The values can be anything an integer can be, including duplicates and negatives. The first and the last match differ on purpose on a chain with a repeated value, and the smallest and the largest answer the first position that holds the extreme. Sorted find depends on the chain really being in order, and nothing in the class checks that it is.

## What it does not promise

It does not promise a search that is faster than a walk, an index, or a promise about a chain shared with another head. It does not promise an online verdict for any practice problem.
