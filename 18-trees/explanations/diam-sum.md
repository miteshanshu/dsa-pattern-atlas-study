[Trees](../README.md) | [Repository root](../../README.md)

# The same walk answering a sum

## Values instead of edges

The maximum path sum asks for the largest total of node values along any path, and a path may start and end anywhere. The shape of the walk is the same: a postorder pass that returns one number upward and keeps a candidate.

What changes is what the numbers mean. A subtree returns the best gain it can offer a path that passes through its parent, and a gain below zero is worth ignoring, because a path that includes a negative branch is worse than the same path without it. The candidate at each node is the node's value plus both gains, and the value returned upward is the node's value plus the larger gain.

## Why the clamp matters

On a tree of all negative values the answer is the largest single value, because any longer path adds more negatives. Clamping every gain to at least zero is what makes the walk return that value instead of a sum that keeps getting worse.

## What the counters say

On the lesson tree the sum walk reports six visits and a best sum of seventeen, the path five, two, one, three, six. The diameter walk on the same tree reports four edges, so the two questions have different answers from the same pass.

## Where it goes wrong

- Forgetting the clamp, which makes an all-negative tree answer a sum that is too small.
- Starting the best at zero, which hides an all-negative answer.
- Returning both gains upward instead of the larger one.

![Diagram: gains, a clamp and a best](../diagrams/diam-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask each subtree for its best gain] --> B[Ignore a gain below zero]
  B --> C[The path through this node is its value plus both gains]
  C --> D[Keep it if it beats the best sum]
  D --> E[Return the value plus the larger gain]
```

</details>
