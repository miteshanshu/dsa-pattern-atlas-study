[Patterns](../README.md) | [Repository root](../README.md)

# Left Boundary, Leaves and Right Boundary

## Central idea and why it works

The outline of a binary tree is three different walks joined together. The left edge is followed from the root's left child downward, always preferring the left child, and it stops at a leaf. The leaves are read by one walk over the whole tree, left side first, adding a node only when it has no children. The right edge is followed from the root's right child downward, always preferring the right child, and its values are written in reverse so the outline runs anticlockwise.

The rules that keep every node to one appearance:

- Take the root first and never add it again.
- Skip leaves in both edge walks, because the leaf walk owns them.
- Follow the only child that exists when a side is missing.
- Reverse the right edge, because it is read from the bottom up.

## Complexity and when to choose it

Each node belongs to at most one of the three parts, so the cost is linear in the nodes, and the extra space is the height of the tree for the edge walks. Choose it when the question is about the outline of a tree rather than its contents. For a single edge, one walk with one rule is enough: the right view keeps the last node of each depth, and the bottom left keeps the first node of the last row.

## Template implementation

The row's engine: the edge walk that skips leaves and prefers its own side.

```java
    private void edge(BndNode node, boolean leftSide, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            return;
        }
        found.add(node.value);
        if (leftSide) {
            lefts++;
            edge(node.left != null ? node.left : node.right, true, found);
        } else {
            rights++;
            edge(node.right != null ? node.right : node.left, false, found);
        }
    }
```

## Where it goes wrong

- Adding a corner leaf in an edge walk and in the leaf walk, so it appears twice.
- Starting an edge walk at the root, which prints the root twice.
- Writing the right edge top-down, which reverses the anticlockwise order.
- Counting a one-node tree's root as a leaf, so the boundary is longer than the tree.
- Stopping an edge walk at a node with one child, which leaves part of the edge unread.

The three parts are taken apart on the [left edge page](../18-trees/explanations/bnd-left.md) and the [leaf page](../18-trees/explanations/bnd-leaves.md), and the [first lesson](../18-trees/notes/16-boundary-traversal.md) walks one tree through them.

![Diagram: the three parts](diagrams/boundary-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the left edge down] --> B[Read the leaves in order]
  B --> C[Walk the right edge up]
  C --> D[Each node is added once]
```

</details>
