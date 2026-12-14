[Trees](../README.md) | [Repository root](../../README.md)

# The robber's two states

## Why one number is not enough

A node may be robbed only if its parent was not, so a subtree's worth depends on something outside it. The subtree therefore reports both cases: what it is worth when its root is robbed, and what it is worth when its root is not.

The node above then has everything it needs. If it robs itself, both children must be skipped, so it adds their skipped entries to its own value. If it skips itself, each child may do whichever is better, so it adds the larger entry of each child.

## Why the table is small

Only the parent's decision matters, and it has two values, so two entries per subtree are enough. Nothing further up the tree needs to know anything else about the subtree, which is why the table stays at two numbers no matter how deep the tree is.

## What the counters say

On the lesson tree the walk reports five visits and five tables, one per node, and a haul of seven. The answer is the larger of the root's two entries.

## Where it goes wrong

- Returning only the best value, which loses the difference between robbed and skipped.
- Adding the children's best values when this node is robbed, which allows two joined houses.
- Reading the root's first entry as the answer instead of the larger of the two.
- Reusing a table between calls, so a second tree inherits the first one's numbers.

![Diagram: taken and skipped](../diagrams/tdp-rob.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each subtree returns two numbers] --> B[Taken: this node is robbed]
  B --> C[Skipped: this node is not robbed]
  C --> D[Taken adds the children's skipped values]
  D --> E[Skipped takes the better of each child]
```

</details>
