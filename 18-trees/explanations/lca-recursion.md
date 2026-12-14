[Trees](../README.md) | [Repository root](../../README.md)

# The answer that comes back up

## What each subtree reports

A subtree can say one of three things: it holds neither value, it holds one of them, or it has already found the meeting point. The walk asks both children and combines their answers.

If both children report something, this node is where the two paths part, so it is the answer. If only one reports, that report is passed up unchanged. If neither does, nothing is passed up.

## Why it works

The two values lie in exactly one place each, so the meeting point is the first node whose two subtrees each contain one of them. Everything above that node has both values on the same side, so it passes the answer up rather than replacing it.

## What the counters say

On the lesson tree the walk reports six visits for each query, and four and five answer two while four and six answer one.

## Where it goes wrong

- Returning the node as soon as one value matches, without asking the other side.
- Combining the reports by preferring the left one, which loses the meeting point when both report.
- Forgetting that a node may be one of the two values, so it is also a candidate answer.
- Running the whole walk once per query when several queries share a tree.

![Diagram: the recursion](../diagrams/lca-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the left subtree] --> B[Ask the right subtree]
  B --> C[Both report a node: this is the answer]
  C --> D[One reports: pass it up]
```

</details>
