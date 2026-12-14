[Patterns](../README.md) | [Repository root](../README.md)

# Tree Shape Vocabulary

## Central idea and why it works

A tree is nodes joined by edges, and six words describe where each node sits: the root is the node with nothing above it, a parent is the node directly above another, a child is a node directly below another, a leaf is a node with no children, the depth of a node is the number of edges from the root down to it, and the height of a node is the number of edges from it down to its deepest leaf. Once those six are fixed, every later question about a tree can be asked precisely, and the code that answers it is a walk that carries two numbers: the depth it has reached and the height it returns.

The rules:

- Count edges, not nodes, so the root has depth zero and a leaf has height zero.
- Start depth at the root and add one per step down.
- Start height at a leaf with zero and return one more than the taller child.
- Decide a leaf by its own two links, not by its position.
- Pass the side down when the answer depends on whether a node is a left or a right child.
- Treat an empty tree as having no root, no leaves and a height of minus one.

## Complexity and when to choose it

One visit per node reads all six words at once, so the cost is linear in the number of nodes and the extra space is the depth of the recursion. Choose this vocabulary for every tree question: it decides what a loop counts, what a return value means, and whether a case is an edge at all. Prefer an explicit stack when the tree may be a long chain, because the recursion then goes as deep as the tree is tall.

## Template implementation

The row's engine: one walk that counts the nodes, the leaves and the height, carrying the depth it has reached.

```java
    private void walk(TreeNode node, int depth) {
        if (node == null) {
            return;
        }
        nodes++;
        steps++;
        if (depth > height) {
            height = depth;
        }
        if (node.left == null && node.right == null) {
            leaves++;
        }
        walk(node.left, depth + 1);
        walk(node.right, depth + 1);
    }
```

## Where it goes wrong

- Counting nodes instead of edges, which makes the root's depth one and every height one too large.
- Reporting the height of a leaf as one, when there are no edges below a leaf.
- Taking the shorter child's height, which reports the shortest path instead of the longest.
- Calling a node with one child a leaf.
- Forgetting that the root is never a left child, which adds the root to a sum of left leaves.
- Letting an empty tree report a height of zero, when no path exists.

The six words are taken apart on the [first lesson](../18-trees/notes/01-tree-terminology.md), and the [parent and child page](../18-trees/explanations/tt-parents.md) and the [height and depth page](../18-trees/explanations/tt-height-depth.md) show each pair at work.

![Diagram: the six words of a tree](diagrams/tree-shape-vocabulary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A tree is nodes joined by edges] --> B[One node is the root]
  B --> C[Every other node has one parent]
  C --> D[Nodes below a parent are its children]
  D --> E[A leaf has no children]
  E --> F[Depth counts up to the root]
  F --> G[Height counts down to a leaf]
```

</details>
