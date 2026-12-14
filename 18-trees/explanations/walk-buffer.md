[Trees](../README.md) | [Repository root](../../README.md)

# The buffer that is filled and emptied

## Why one buffer

A path is a sequence, and the walk visits the tree in an order that already spells it out. If the walk pushes a node when it enters and pops it when it leaves, then the list always holds exactly the nodes from the root to the current one.

That is the whole mechanism. There is no second structure to keep in step, and the buffer's size is the depth of the walk rather than the number of paths.

## Why the order matters

The push has to happen before the children are visited, or a child sees a path that does not include its parent. The pop has to happen after both children are done, or the second child inherits the first child's last node.

Both rules are the same rule seen twice: the buffer must describe the current node at every moment.

## What the counters say

On the lesson tree the walk reports six visits, three leaves and three recorded paths, and the buffer never holds more than three values.

## Where it goes wrong

- Pushing after the leaf check, so the leaf itself is missing from its path.
- Popping before the right child is visited, so the right subtree sees a short path.
- Returning early at a leaf without popping, which leaves the buffer one value too long.
- Sharing the buffer between two walks that run at the same time.

![Diagram: the buffer](../diagrams/walk-buffer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the node before descending] --> B[Every child sees the same buffer]
  B --> C[At a leaf the buffer is one path]
  C --> D[Pop before returning]
```

</details>
