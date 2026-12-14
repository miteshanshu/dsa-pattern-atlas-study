[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

- Reverse answers the new head after turning the whole chain round.
- Reverse with an accumulator answers the same head through a form that carries the reversed part into each call.
- Reverse the first k answers the head after turning the first k nodes round and leaving the rest attached where it was.
- To array, size, head, calls, writes, the deepest stack and the reset answer the state.

## What it refuses

Reverse the first k refuses a negative count. Every other count is accepted: a count of zero or one changes nothing and makes one call, and a count larger than the chain reverses the whole chain. Every call accepts the empty chain, which answers nothing after one call.

## What the counters mean

A call is one frame of the recursion, including the frame that is handed nothing and answers nothing. A write is a next reference assigned, so the plain form writes twice per node for every node that has a node after it, and the accumulator form writes once per node. The deepest stack is the largest number of frames alive at once, which is the chain length for the plain form and one more for the accumulator form.

![Diagram: The contract](../diagrams/rec-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["reverse answers the new head"]
 A --> B["The empty chain answers nothing"]
 B --> C["First k keeps the rest attached"]
 C --> D["A negative count is refused"]
 D --> E["No node is created"]
```

</details>

## What it does not touch

No call creates a node, changes a value, or keeps a second chain: the reversal is made of the nodes it was given. The first k form leaves the nodes after the kth exactly where they were, and a caller that holds the node at position k plus one still holds the same node.

## What the answer does not depend on

The values can be anything an integer can be, including duplicates and negatives. The calls do not depend on the chain being sorted, on its length, or on the head being the smallest or the largest value. They do depend on the chain ending, because a recursion over a cycle never stops.

## What it does not promise

It does not promise constant space, a cheaper reversal than the loop, or an online verdict for any practice problem.
