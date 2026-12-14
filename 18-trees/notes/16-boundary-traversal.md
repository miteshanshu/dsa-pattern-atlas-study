[Trees](../README.md) | [Repository root](../../README.md)

# 16. Boundary Traversal

## The problem in one line

The boundary of a tree is read in three parts: the left edge from the top down, every leaf from left to right, and the right edge from the bottom up.

## Why three parts

The [previous row](15-lowest-common-ancestor.md) asked where two paths meet. This row walks the outline of the tree, and the outline has three different shapes, so it takes three walks.

The left edge goes down, always preferring the left child, and stops at a leaf. The leaves are read by one walk over the whole tree, left side first, adding a node only when it has no children. The right edge goes down the same way from the right side, and its values are written in reverse so the outline runs anticlockwise.

## Why no value is repeated

A node on the left edge that is also a leaf is skipped by the edge walk and added by the leaf walk, so it appears once. The root is added first and never again, and the two edge walks start below it. Without those rules a corner node would be printed twice, which is the mistake this row exists to prevent.

## On the lesson tree

The lesson tree has one at the root, two and three below it, four and five under two, and six under three's right.

Its boundary is one, two, four, five, six, three: one is the root, two is the left edge, four, five and six are the leaves, and three closes the right edge. One left step, three leaves and one right step.

## The code

The edge walk, which skips leaves and prefers its own side:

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

The engine with the leaf walk, the array-form oracle and the two practice problems are in [Boundary](../src/main/java/atlas/atbnd/Boundary.java), [BndOracle](../src/main/java/atlas/atbnd/BndOracle.java), [Q199](../src/main/java/atlas/atbnd/Q199.java) and [Q513](../src/main/java/atlas/atbnd/Q513.java).

## What it costs

Each of the three parts visits a different set of nodes, and no node is visited by more than one of them, so the cost is linear in the nodes. The extra space is the height of the tree for the edge walks.

## Where it goes wrong

- Adding a corner leaf in both the edge walk and the leaf walk, so it appears twice.
- Starting the edge walk at the root, which prints the root twice.
- Reading the right edge top-down, which reverses the anticlockwise order.
- Treating the root as a leaf when the tree has one node, so the boundary is longer than the tree.
- Forgetting that the left edge follows the right child when there is no left child.

The [left edge page](../explanations/bnd-left.md) and the [leaf page](../explanations/bnd-leaves.md) take two of the parts apart, and the [comparison](../comparisons/bnd-forms.md) sets three edge questions side by side.

![Diagram: three parts of one outline](../diagrams/16-boundary-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the root] --> B[Walk the left edge down]
  B --> C[Read every leaf left to right]
  C --> D[Walk the right edge up]
  D --> E[No value appears twice]
```

</details>
