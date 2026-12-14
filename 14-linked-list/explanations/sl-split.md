[Linked List](../README.md) | [Repository root](../../README.md)

# Finding the Middle of a Chain

## The walk

Two references start at the head. The slow one moves one node per step and the fast one moves two. The loop continues while the fast reference has a node after it, so when the loop ends the fast one has reached the end and the slow one stands at the middle.

On seven nodes the slow reference takes three steps and the fast one six, which is where the row's split cost comes from. The count is one walk of the chain, and it is the only way a chain can be halved, because a chain has no length to divide and no index to read.

![Diagram: Slow and fast, and the cut](../diagrams/sl-split.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Slow one step, fast two"]
 A --> B["Fast reaches the end"]
 B --> C["Slow stands at the middle"]
 C --> D["Cut after the slow node"]
```

</details>

## Where the cut goes

The cut is made on the node the slow reference points at: its next reference is set to nothing, and the node after it becomes the head of the second half. For an odd chain that gives the first half one more node than the second, which is the arrangement the sort wants, because a merge of halves that differ by one is still one pass.

The cut is one write. It is also the step that makes the two halves independent, and a sort that forgets it hands the merge a chain that still runs into the other half.

## The two middle conventions

An even chain has two middles, and the row takes the second half as the one that starts after the slow node. The chapter's middle lesson states both conventions and the split; this row needs only the one, and it needs it for one purpose, which is to make two chains whose lengths differ by at most one.

## What to take away

- One reference at one step and another at two steps finds the middle in one walk.
- The loop stops when the fast reference can no longer take two steps.
- The cut is one write on the slow node, and the node after it heads the second half.
- The halves differ in length by at most one, which is what the merge needs.
