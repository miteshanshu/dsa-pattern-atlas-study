[Trees](../README.md) | [Repository root](../../README.md)

# The queue that stops at the first leaf

## Reading only as far as it must

A queue reads a tree level by level, and a level is further from the root than the one before it. The first node it meets that has no children is therefore on the shortest path to any leaf, so its level is the answer, and no deeper level needs reading at all.

That is the whole advantage of this form: on a tree where one branch is short, the queue stops early and never looks at the rest.

## What the counters say

On the lesson tree the queue reports two levels, a largest queue of two, and three visits out of five nodes, because it met the leaf three at the second level and stopped. The recursion on the same tree reads all five nodes to reach the same answer.

## Why a level is the answer

The queue reads levels in order, so the first leaf it finds is at the smallest possible depth. There is no way for a later level to hold a shallower leaf, which is why the walk can return immediately instead of finishing the tree.

## Where it goes wrong

- Finishing the whole tree instead of returning at the first leaf, which throws the advantage away.
- Treating a node with one child as a leaf, which returns a depth that is too small.
- Reading the queue's size inside the loop, which mixes two levels and miscounts.

![Diagram: stop at the first leaf](../diagrams/mind-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Put the root in a queue] --> B[Read one level]
  B --> C[Stop at the first node with no children]
  C --> D[Its level is the minimum depth]
  D --> E[No deeper level needs reading]
```

</details>
