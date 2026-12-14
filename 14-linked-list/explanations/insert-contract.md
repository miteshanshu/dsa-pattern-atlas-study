[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

- Add first joins a node at the head.
- Add last joins a node at the tail using the tail reference.
- Add last by walking joins a node at the tail after walking to it.
- Insert at joins a node at a position counted from zero.
- Insert after value joins a node after the first node with that value.
- Insert sorted joins a node into a sorted list so that the order is kept.
- To array returns the values in order.
- Size, head, tail, steps, writes and reset counters answer the state.

## What it refuses

Insert at refuses an index below zero or above the size, before any write. Insert after value refuses a target that is not in the list, after the walk and before any write. Both refusals leave the list exactly as it was, and the counters show the walk that happened, if any.

## What the counters mean

A step is a node visited: the first node read counts as one, and each move to the next node counts as one more. A write is a next reference written. A call that joins the first node of an empty list writes the list's own head and tail references and reports zero writes, because no node field changed.

![Diagram: The contract](../diagrams/insert-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six calls"] --> B["Head and tail joins"] --> C["Position and value joins"] --> D["A sorted join"] --> E["Two refusals with no write"] --> F["Counters count steps and writes"]
```

</details>
## What it does not touch

The list does not sort itself, does not check whether a value is already present, and reaches the place only by walking. It does not copy nodes, so a node handed to the list is the same object in it.

## What the answer does not depend on

The values can be anything an integer can be, including duplicates. Insert sorted puts a duplicate before the equal node it meets, which keeps the order sorted and is the only ordering decision the row makes. The counters depend only on the place and the length, except in insert after value and insert sorted, where the walk stops on a value.

## What it does not promise

It does not promise that a list built by these calls shares nothing with another list, that a removed node is cleared, or that a list shared between two heads behaves. It does not promise an online verdict for any practice problem.
