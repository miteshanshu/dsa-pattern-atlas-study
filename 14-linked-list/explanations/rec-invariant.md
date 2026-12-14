[Linked List](../README.md) | [Repository root](../../README.md)

# What each frame promises

## The claim

A recursive reversal is correct exactly when each frame can assume that the chain after its node has already been reversed, and when the two writes it makes leave that reversed chain attached to its own node. The frame does not need to know how long the chain is or where the head ends up.

## What each call assumes

- The plain recursion assumes that the call on the next node answers the new head of the reversed rest, and that the node it was called on is now the last node of that rest.
- The accumulator form assumes that the argument it carries is the chain already reversed, and that putting the current node in front of it is one write.
- The first k form assumes that the count tells it how many frames to rewire and that the node after those frames is the one the last of them must point at.
- Every form assumes the chain is finite and has no cycle, because a recursion that walks a cycle never reaches its base case.

## Why this is the invariant

Call the invariant this: when a frame is about to make its writes, the chain from its node's next reference onward is already reversed, and that reversed chain ends on nothing. Two things can break it. Writing the two references in the wrong order loses the reversed rest, exactly as the loop does when it saves the next reference late. Forgetting to clear the node's own next reference leaves the chain circular, because the node that was after it now points back at it.

## The mistake this row is about

The mistake is a cycle rather than a lost tail. During this row's build, the first k form ran past the end of the chain when k was larger than the chain, and the frame that tried to rewire a node with nothing after it threw an error instead of answering. The lesson now stops on a node with nothing after it, so a count larger than the chain reverses the whole chain, which is what a caller means. The tests check that case directly.

The second mistake is the one the invariant names: a frame that repoints the node after it but does not clear its own next reference leaves a two node cycle, and a walk over the answer never ends.

![Diagram: What each frame promises](../diagrams/rec-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each frame holds one node"]
 A --> B["The rest is already reversed"]
 B --> C["The next node points back"]
 C --> D["The old next is cleared"]
 D --> E["Every node is visited once"]
```

</details>

## What the invariant does not say

It does not say the stack is small, and it says nothing about a chain that another reference still points into, which sees the reversed order after the call. It does not cover a circular chain, and it does not say the answer is a copy: every node in the answer is a node of the input.

## Where it is checked

The tests check the calls, the writes and the deepest stack for every form, that a reversed chain ends on nothing, that a reversal of a reversal is the chain it started as, and that a count larger than the chain reverses the whole chain. The ledger page walks one chain by hand, and the comparison page puts the three forms side by side.
