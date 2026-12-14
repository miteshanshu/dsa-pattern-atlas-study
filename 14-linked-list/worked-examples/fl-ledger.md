[Linked List](../README.md) | [Repository root](../../README.md)

# One Flatten, Node by Node

## The chain

Twelve nodes in three levels. The top level is one to six. A child run of seven to ten hangs under the two. A child run of eleven and twelve hangs under the eight.

The depth first order is one two seven eight eleven twelve nine ten three four five six, and that is the answer the row wants.

![Diagram: Twelve nodes, two splices, ten writes](../diagrams/fl-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Twelve nodes"]
 A --> B["Two child runs"]
 B --> C["Depth first order"]
 C --> D["Eleven twelve before nine ten"]
 D --> E["Ten writes on the lesson chain"]
```

</details>

## The walk, step by step

1. Start at the one. No child, so nothing to splice; move to the two.
2. The two holds a child. Clear the child link (one write). Flatten the seven to ten run, which finds the eight's child in the same way: clear that link (one write), and the eleven and twelve run needs nothing because neither node has a child.
3. The seven to ten run's tail is the ten. Join the ten's next to the two's saved next, which is the three, and the three's prev back to the ten (two writes). Join the two's next to the seven and the seven's prev back to the two (two writes).
4. Continue at the three. Nothing hangs under the three, the four, the five or the six, so the walk ends there.

## The writes, counted

- Two child clears: two writes.
- Two tail joins: four writes.
- Two node joins: four writes.
- Total: ten writes for twelve nodes.

Nothing else changes a link, which is why the recursive route is the cheapest of the three on this chain.

## The checks

- The flat order is one two seven eight eleven twelve nine ten three four five six.
- The prev links hold from the head to the tail.
- No child link is left.
- The count is twelve before and twelve after.

The stack route does the same work with twenty five writes and the collect route with twenty six, and both reach the same order, which the comparison page sets out.
