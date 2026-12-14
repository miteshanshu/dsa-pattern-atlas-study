[Trees](../README.md) | [Repository root](../../README.md)

# Height against depth

## Two counts, one path

Both words count edges on a path between the root and a leaf, and both start at zero. What separates them is the end they start from and what they describe.

| Question | Depth | Height |
| --- | --- | --- |
| Starts at | The root | The node itself |
| Counts | Edges down to the node | Edges down to a leaf |
| A leaf answers | Its distance from the root | Zero |
| The root answers | Zero | The tree's height |

## Reading the table on the lesson tree

Node four sits two edges below the root, so its depth is two, and it has nothing below it, so its height is zero. Node two sits one edge below the root and has children that are leaves, so its depth is one and its height is one. Node one is the root, so its depth is zero, and the longest path below it is two edges, so its height is two.

The pair that looks like a coincidence is node two. Its depth and its height are both one, but for opposite reasons: one edge above it and one edge below it. That is the trap in the pair, because a single node can agree on both counts while the two definitions stay different.

## Which one a question wants

A question about how far a node is from the top wants depth, such as a level order walk or a column index. A question about how tall a subtree is wants height, such as whether a tree is balanced or how deep a recursive call will go. A question about the tree as a whole wants the root's height, and the largest depth is the same number.

## Where it goes wrong

- Answering depth when the question asked how tall a subtree is, which is right only on a chain.
- Taking the height of a leaf as one, which counts nodes instead of edges.
- Reporting a tree's height from its deepest node's depth without saying that the two are the same number.

![Diagram: two counts, one path](../diagrams/tt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two counts on the same path] --> B[Depth looks up to the root]
  B --> C[Height looks down to a leaf]
  C --> D[They are equal only on a chain]
  D --> E[A leaf carries the deepest depth and the smallest height]
```

</details>
