[Trees](../README.md) | [Repository root](../../README.md)

# The borrowed reference

## Why a stack is normally needed

An inorder walk reads the left subtree before the node, and it has to come back to the node afterwards. A recursion remembers that by keeping the call frame, and an explicit stack keeps the node itself. Both cost memory proportional to the height.

## What the tree already holds

The rightmost node of a left subtree has an empty right reference, and that node is exactly the last one read before the walk returns to the node above. So the empty reference can be filled with the way home, and the walk needs no frame: the thread is the memory.

## Making and giving back

The walk finds that rightmost node twice. The first time its right reference is empty, so the walk fills it and goes left. The second time it points at the node above, so the walk knows the left subtree is finished: it clears the reference, reads the node and goes right. Each thread is made once and given back once, so the tree ends as it began.

## The search for the rightmost node

The inner loop walks right until the reference is empty or already points at the current node. The second condition is what stops the walk from following its own thread forever, and it is the line that most often goes missing.

## What the tree looks like mid-walk

For a node with a left subtree, the thread points from the last node of that subtree back up. Every other reference is untouched. So a reader that stops the walk halfway sees a tree with a few extra right references and no left ones changed.

![Diagram: the thread](../diagrams/mor-thread.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[An empty right reference] --> B[Points back at the node]
  B --> C[The walk goes left]
  C --> D[It comes back along the thread]
  D --> E[The thread is cleared]
```

</details>
