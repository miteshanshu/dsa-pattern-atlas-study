[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

- Remove first takes the first node out and answers its value.
- Remove value takes the first node with the value out and answers whether it found one.
- Remove every value takes every node with the value out and answers how many left.
- Remove at takes the node at a position counted from zero out and answers its value.
- Remove duplicates takes out every node whose value equals the node before it and answers how many left.
- To array answers the values in order, and the class builds itself from a list of values.
- Size, head, tail, steps, writes, saves and reset counters answer the state.

## What it refuses

Remove first refuses an empty list, before any write. Remove at refuses a position below zero or at or above the size, before any walk and before any write. Both refusals leave the list exactly as it was. Remove value and remove every value never refuse: a value that is not in the list answers false, or zero, after a walk that read every node.

## What the counters mean

A step is a node visited: the node the walk stops on counts as one, and each move to the next node counts as one more. A write is a next reference written, and the head reference of the list counts as one when the first node leaves. A save is a next reference read and kept before an unlink. A call that removes nothing writes nothing: a walk over three nodes with no match reports 3 steps and 0 writes.

![Diagram: The contract](../diagrams/del-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five removal calls"] --> B["First, value, every value"] --> C["Position and duplicates"] --> D["Two refusals with no write"] --> E["Steps, writes and saves"] --> F["Tail and count kept true"]
```

</details>

## What it does not touch

The list does not copy nodes, so a node handed to it is the same object in it, and a node taken out is still the object the caller gave. It does not clear a removed node's next reference, so a caller holding that node still reaches the suffix behind it. It does not check whether a value appears twice before the first match, because remove value stops at the first one.

## What the answer does not depend on

The values can be anything an integer can be, including duplicates and negatives. Remove duplicates compares each node with the node before it, so it removes a run of equal values and leaves equal values that are not neighbours. Remove every value keeps walking after a removal, which is the shape that needs the saved successor.

## What it does not promise

It does not promise a constant time removal, a sorted list, or that two lists sharing a node behave. It does not promise an online verdict for any practice problem, and it says nothing about a removal given only the node itself, which the chapter took in an earlier row.
