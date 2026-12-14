[Trees](../README.md) | [Repository root](../../README.md)

# 24. Flatten Binary Tree

## The problem in one line

Flattening turns a tree into one right chain that keeps the preorder, so every node loses its left child and points its right child at the next node of that order.

## What has to be kept

The values must appear in the same order a preorder reads them, and the result must be a chain: every node has no left child and at most one right child. Nothing may be copied, so every node of the original tree appears in the chain, rewired rather than rebuilt.

## Two ways to do it

The first way walks the tree in reverse preorder, which is right, then left, then the node. A node met last in that order is the last in the chain, so each node points its right child at the node processed just before it. The chain is then the tail of the walk.

The second way stays iterative and needs no extra memory. At each node with a left child, find the rightmost node of that left subtree, hang the node's right subtree under it, then move the left subtree to the right and clear the left reference. The preorder survives because the left subtree's values come before the right subtree's, and the rightmost node of the left subtree is exactly where the right subtree belongs.

## On the lesson tree

The lesson tree holds one at the root, two and five below it, three and four under the two, and six as the right child of the five. Its preorder is one, two, three, four, five, six, and the flattened chain is the same six values in that order.

The reverse walk visits six nodes and writes six right references. The iterative form takes six steps, one per node, and writes six references: three for the two subtrees it moves at the root, and three more for the two it moves at the two. A left chain of three nodes costs three steps and six references, and an empty tree costs nothing.

## The code

The reverse preorder walk:

```java
    private void walk(FlatNode node) {
        if (node == null) {
            return;
        }
        visits++;
        walk(node.right);
        walk(node.left);
        node.left = null;
        node.right = tail;
        links++;
        tail = node;
    }
```

The engine with both forms, the chain reader and the array forms is in [Flatten](../src/main/java/atlas/atflat/Flatten.java) and the files beside it.

## What it costs

The reverse walk touches every node once, so its time is linear and its extra space is the height of the recursion. The iterative form also touches every node once, but the inner walk to the rightmost node of a left subtree adds steps, so its time is linear in the nodes when the tree is balanced and quadratic on a left chain. Its extra space is constant, which is the reason to choose it.

## Where it goes wrong

- Walking in preorder and writing links as you go, which loses the right subtree before it is used.
- Keeping the left child in place, so the result is not a chain.
- Hanging the right subtree on the left subtree's root instead of its rightmost node, which breaks the order.
- Forgetting to clear the left reference after moving the subtree.
- Returning the first node of the reverse walk, which is the last node of the chain.
- Assuming a right chain stays unchanged: the iterative form still walks it, and the reverse walk still rewrites it.

The [reverse walk page](../explanations/flat-reverse.md) and the [rewiring page](../explanations/flat-rewire.md) take the two forms apart, the [comparison](../comparisons/flat-forms.md) sets them side by side, the [flatten ledger](../worked-examples/flat-ledger.md) follows every link of the lesson, and the guides carry the two techniques: [reverse preorder DFS](../../patterns/reverse-preorder-dfs.md) and [iterative rewiring](../../patterns/iterative-rewiring.md).

![Diagram: flattening to one chain](../diagrams/24-flatten-binary-tree.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep the preorder] --> B[Reverse preorder walk]
  B --> C[Each node points at the tail]
  C --> D[Or rewire the left subtree]
  D --> E[One right chain]
```

</details>
