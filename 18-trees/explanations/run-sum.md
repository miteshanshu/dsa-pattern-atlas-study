[Trees](../README.md) | [Repository root](../../README.md)

# The sum that travels down

## Why the sum can travel

A root-to-leaf path grows one node at a time, so the sum of the path so far is known before the next node is visited. The walk passes that sum to each child along with the node itself, and the child adds its own value before passing it on.

At a leaf there is nothing more to add, so the sum is the sum of the whole path. Comparing it with the target and counting the matches is the entire answer, and no value has to travel back up.

## Why it is one pass

Every node is visited once, and each visit does one addition and at most one comparison. The same sum reaches both children of a node, but each child receives it with its own value added, so the two branches never see each other's numbers.

## What the counters say

On the lesson tree the walk reports six visits and three leaves, and a target of eight is hit once, on the path one, two, five.

## Where it goes wrong

- Comparing before adding the node, which leaves every path one value short.
- Comparing at internal nodes, which counts prefixes as paths.
- Keeping the sum in a field, so the right subtree starts from the left subtree's total.
- Treating a node with one child as a leaf.

![Diagram: the sum travels down](../diagrams/run-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Start the sum at zero] --> B[Add each node on the way down]
  B --> C[At a leaf the sum is finished]
  C --> D[Count the paths that match]
```

</details>
