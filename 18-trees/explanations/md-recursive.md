[Trees](../README.md) | [Repository root](../../README.md)

# The recursion that asks each subtree

## One question, asked twice

A node cannot know its own depth without knowing what is below it, so it asks both subtrees the same question it was asked: how deep are you? Each subtree answers with the longest path inside itself, the node takes the larger of the two answers, and adds one for itself.

The empty case is what stops the recursion: an empty subtree answers zero, so a leaf asks two empty subtrees, gets zero from each, and answers one.

## What the counters say

On the lesson tree the recursion reports six visits, because every node is asked exactly once, and a deepest level of three, which is the depth. The call stack goes as deep as the tree does, so a chain of ten thousand nodes would overflow it, which is the form's real limit.

## Why the larger one

A depth is the longest path, so the answer is the bigger of the two subtrees and not the smaller, and not their sum. Adding them would answer the diameter instead, which is a different question and the subject of [543](../solutions/diameter-of-binary-tree-543.md).

## Where it goes wrong

- Returning zero for a node instead of one plus its larger subtree.
- Adding one to the smaller subtree.
- Forgetting the empty case, which makes the recursion run into a missing child.
- Summing the two subtrees, which answers the diameter rather than the depth.

![Diagram: ask, take the larger, add one](../diagrams/md-recursive.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the left subtree for its depth] --> B[Ask the right subtree for its depth]
  B --> C[Take the larger of the two]
  C --> D[Add one for this node]
  D --> E[An empty subtree answers zero]
```

</details>
