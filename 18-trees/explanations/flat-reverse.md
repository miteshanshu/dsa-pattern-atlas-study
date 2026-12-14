[Trees](../README.md) | [Repository root](../../README.md)

# The reverse preorder walk

## Why the walk runs backwards

A preorder reads a node, then its left subtree, then its right subtree. To build that order from the end, the walk visits the right subtree first, then the left, then the node, which is the reverse of the order it is writing. Each node met that way is the next one from the end, so a single tail reference is enough to link it to the node that comes after it.

## The three steps

At every node the walk does the same three things, in this order:

- Recurse into the right child.
- Recurse into the left child.
- Point this node's right child at the tail, clear its left child, and make this node the tail.

The order matters: if the node were linked before its subtrees were visited, the tail would still be the node after the right subtree, and the chain would be broken.

## Why the answer is the tail

The last node visited is the first node of the preorder, because the walk ends at the root. So when the walk returns, the tail is the head of the chain, and that is what the method returns.

## The counting

One visit per node and one right reference written per node, which is why the lesson's six nodes cost six visits and six writes. The left references are cleared in the same step, so they cost nothing extra to count, and no node is visited twice.

## Space

The recursion holds one path, so the extra space is the height of the tree. Nothing else is allocated: the chain is made of the original nodes.

![Diagram: the reverse walk](../diagrams/flat-reverse.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Right first] --> B[Then left]
  B --> C[Then the node]
  C --> D[Point it at the tail]
  D --> E[The tail is the head]
```

</details>
