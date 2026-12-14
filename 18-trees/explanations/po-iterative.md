[Trees](../README.md) | [Repository root](../../README.md)

# The explicit stack

## One array instead of frames

The stack walk keeps the pending nodes in an array rather than in call frames. It starts by pushing the root, then repeats: pop the top, record it, push its right child, push its left child. Because a stack hands back the last thing pushed, the left child comes back first, which is the order preorder wants.

The reversal is the whole trick. A reader who pushes left then right gets node, right, left, which is a different walk, and the mistake is invisible on a single-node tree. The rule to remember is that the stack reverses whatever order you push in.

## What the counters say

On the lesson tree the stack walk pushes six nodes, one per node, and never holds more than three at once. At its fullest it holds one node from each level: after reading one it holds three and two, after reading two it holds three, five and four. The maximum is the widest frontier the walk ever has, which on a tree is bounded by the height, not by the node count.

## Why it is worth writing

The stack form has no recursion depth of its own, so it survives a chain of any length as long as there is memory for the array. It also makes the frontier visible, which is what a later row needs when the walk has to be paused, resumed or bounded.

## Where it goes wrong

- Pushing the left child first, which reverses the order.
- Recording a node when it is pushed, so a node with two children is recorded twice.
- Popping without checking that the stack is empty first.
- Measuring the stack's size after the pushes rather than before the pops, which reports a frontier the walk never had.

![Diagram: push right, then left](../diagrams/po-iterative.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the root] --> B[Pop the top and record it]
  B --> C[Push the right child first]
  C --> D[Push the left child second]
  D --> E[The left child comes back first]
```

</details>
