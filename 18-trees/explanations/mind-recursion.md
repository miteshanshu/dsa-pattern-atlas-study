[Trees](../README.md) | [Repository root](../../README.md)

# The recursion with three cases

## Why two cases are not enough

The maximum depth needed two cases: empty, and one plus the larger side. The minimum needs three, because a missing child must not be read as a short path.

- No children: the node is a leaf, so the answer is one.
- One child: the only path down goes through that child, so the answer is one plus that child's answer.
- Two children: both paths are real, so the answer is one plus the smaller of the two.

## What happens without the middle case

On a tree whose root has a left subtree two levels deep and no right child, a blind `min` takes zero from the missing side and answers two, while the nearest leaf is three levels down. The middle case is what keeps the answer honest.

## What the counters say

The recursion reads every node of the lesson tree, five visits for a depth of two, because it has to finish both sides of every node before it can compare them. That is the price of the form: it never stops early.

## Where it goes wrong

- Using `min` without the one-child case.
- Returning zero for a node that has a child.
- Forgetting the empty case, which the recursion needs to stop.
- Counting edges instead of nodes.

![Diagram: three cases](../diagrams/mind-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[If one child is missing, follow the other] --> B[Only a node with two children takes the smaller side]
  B --> C[Add one for this node]
  C --> D[An empty tree answers zero]
```

</details>
