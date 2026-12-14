[Linked List](../README.md) | [Repository root](../../README.md)

# Why the two rates must meet

## The claim

Before every round, the hare has taken twice as many steps as the tortoise, and both started at the head. If the chain ends, the hare reaches the end first and the walk stops with no meeting. If the chain loops, both references eventually stand on nodes inside the loop, and after that the hare closes on the tortoise by one node per round.

![Diagram: The invariant](../diagrams/cyc-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Hare covers twice as far"]
 A --> B["Gap grows by one each round"]
 B --> C["A cycle has finite nodes"]
 C --> D["Hare laps the tortoise"]
 D --> E["They stand on one node"]
```

</details>

## Why the gap must close

Suppose the loop holds m nodes and the hare is d nodes ahead of the tortoise when both are inside it, counting forward round the loop. One round moves the tortoise one node and the hare two, so the hare's lead becomes d plus one, read modulo m. Because m is fixed and the step is exactly one, the lead takes every value from zero to m minus one before repeating, so it reaches zero. That is the meeting. A cycle of one node reaches it immediately, which is why the demo reports a length of one when the last node points at itself.

The same argument explains the counts. On the five node chain with the loop starting at the second node, the loop holds four nodes and the tortoise takes four steps before the meeting, which is one full turn of the loop from where it entered.

## What the walk assumes

- The chain is finite in the sense that every node has at most one next reference. A meeting means the walk never leaves the chain, so a cycle exists.
- The hare's next reference is tested before it is followed. Following a missing reference would throw instead of answering, and a chain of one node would fail before making any step.
- The two references start on the same node. Starting them apart changes the meeting node but not whether a meeting happens.
- Equality is reference equality on nodes, not equality of values. Two different nodes that hold the same number are not a cycle, and the checked implementation compares nodes.
