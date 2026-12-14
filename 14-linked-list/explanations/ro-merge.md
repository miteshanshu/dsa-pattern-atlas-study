[Linked List](../README.md) | [Repository root](../../README.md)

# The merge that cannot lose a node

## Two references saved before any is written

The merge interleaves two chains by pointing the front node at the back node and the back node at what came after the front node. Both of those writes destroy a reference, so both references have to be saved first.

- Save the front node's next reference.
- Save the back node's next reference.
- Point the front node at the back node.
- Point the back node at the saved front reference.
- Move both pointers on.

That is two writes and two moves per pair, and it is the whole merge.

![Diagram: Saving before writing](../diagrams/ro-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Save both next references"]
 A --> B["Point the front at the back"]
 B --> C["Point the back at the saved front"]
 C --> D["Close the last node"]
 D --> E["The count must not change"]
```

</details>

## The loop that ends on its own

The loop runs while the back half has a node left, so it ends when the back half runs out. No trailing write is needed, and the reason is the cut: cutting the chain after the middle puts nothing into the last front node's next reference, so the front half already ends in nothing.

That is also the failure to guard against. Merge without cutting first and the last front node still points into the back half, so the merge writes a reference back into a node that is already in the chain and the chain becomes a loop. The cut is what makes the last write safe, not a cleanup afterwards.

The route checks the result by counting: after the reorder the chain must have as many nodes as it started with, which the tests assert on a hundred random chains. A loop shows up as a count that never finishes, so the count is bounded by the length the chain started with.

## Why the order of the halves matters

The front node goes first and the back node second, because the answer reads first, last, second, second last. Swapping the two writes produces last, first, second last, second, which is the same chain read from the other end, and it is not the answer.

On an odd length the last node of the answer is the middle node, which belongs to the front half. That is the leftover the loop leaves alone.

## What the merge costs

Two writes and two moves per pair, so a chain of n nodes costs about n writes and n moves in the merge alone, on top of the middle walk and the reversal. The merge is the most expensive of the three steps in writes, which is why the in place route does not win the write count.
