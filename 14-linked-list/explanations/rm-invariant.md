[Linked List](../README.md) | [Repository root](../../README.md)

# Why one write is enough

## The claim

A chain has at most one loop reachable from its head, because every node has at most one next reference. That loop is closed by exactly one reference, the one that belongs to the loop's last node and points back at its first. Cutting that reference removes the loop, and no other write is needed, because the rest of the chain was never part of the problem.

![Diagram: The invariant](../diagrams/rm-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One loop, one closing link"]
 A --> B["The closing link is inside the loop"]
 B --> C["It is the only link to cut"]
 C --> D["One write ends the loop"]
 D --> E["Every node is kept"]
```

</details>

## Why the cut is not at the entry

The entry is the loop's first node, and the chain reaches it from the tail. Cutting the reference that leads into the entry would cut the tail off, not the loop. On the sample chain with the loop at the second node, that cut leaves one node and throws away three, which is why the row spends its walk finding the closing link rather than stopping at the entry.

## What the cut assumes

- The loop was found, so there is a closing link to cut. A chain with no loop has nothing to remove and the call answers nothing.
- The walk round the loop reaches the closing link, which it must, because a loop is finite.
- Every node is kept. The write changes one reference and nothing else, so the chain after removal holds the same values in the same order as the chain would have held if the loop had never been closed.

## Why the order survives

Before the cut the chain reads tail, then the loop once, then repeats. After the cut it reads the same nodes in the same order and stops at the loop's last node. Nothing moves and nothing is copied, which is why the demo's after line prints the original values in the original order at every loop position.
