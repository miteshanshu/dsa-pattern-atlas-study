[Trees](../README.md) | [Repository root](../../README.md)

# The copy that keeps a path

## Why a copy is needed

The buffer is one object that the walk keeps changing. If a leaf stored the buffer itself, every recorded path would point at the same list, and the last thing the walk did to it would be what all of them show.

So a leaf copies the buffer into a new list before the pop. The copy is what makes the recorded paths independent of the walk that produced them.

## Why only at the leaf

Copying at every node would produce a prefix for each node and multiply the work: the same prefix would be copied once per descendant. Copying only where a path is complete keeps the total cost equal to the size of the answer plus one visit per node.

## What the counters say

On the lesson tree the copy count is three, one per leaf, and the visit count is six, one per node. The two numbers together are the whole cost of listing.

## Where it goes wrong

- Adding the buffer itself, so every stored path is the same list.
- Adding a copy but then continuing to use the buffer, which is fine only if the copy is made before the pop.
- Copying at every node, which turns a linear walk into one that repeats each prefix.
- Keeping the copies in a structure that reorders them, when the answer is usually asked in left to right order.

![Diagram: the copy](../diagrams/walk-copies.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The buffer is reused] --> B[So a leaf copies it]
  B --> C[A stored list must not change]
  C --> D[Which is what the copy prevents]
```

</details>
