[Trees](../README.md) | [Repository root](../../README.md)

# The stack form

## Push the left spine, then pop

Inorder cannot record a node until its left subtree is finished, so the stack form pushes every node it descends past. It starts at the root and walks left, pushing as it goes, until it reaches a node with no left child. That node is the first value in the order, so it is popped and recorded, and the walk turns to its right subtree, which is then descended the same way.

The stack therefore holds the left spine of the part of the tree not yet read: the nodes whose left subtrees are finished but which have not been recorded. On the lesson tree the stack holds one, two, four at its fullest, which is three nodes.

## What the counters say

The walk pushes six nodes, one per node, and never holds more than three. The maximum is the height of the tree, because the spine can only be as long as the deepest path. The visits are also six, one per node, and the two numbers agree because every node is pushed once and popped once.

## Why it matters

The stack form is the one that can be paused. Because the pending work is an explicit array, a caller can stop after one value and keep the stack for later, which is exactly what an iterator does. The recursion cannot be paused that way without the language's help.

## Where it goes wrong

- Popping while the left spine still has nodes, which skips the smallest values.
- Forgetting to descend the right subtree after recording, which stops after the first value.
- Recording a node when it is pushed, which is preorder.
- Treating an empty stack as the end while a node is still being descended.

![Diagram: push the spine, pop, go right](../diagrams/in-iterative.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk down pushing every node] --> B[When there is no left child, pop]
  B --> C[Record the popped node]
  C --> D[Then walk its right subtree]
  D --> E[The stack holds the left spine]
```

</details>
