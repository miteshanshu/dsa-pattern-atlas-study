[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 10. Inorder Successor

## The problem in one line

The successor of a value is the next value of the order: the leftmost value of its right subtree when it has one, and otherwise the lowest ancestor on whose left it lies.

## The two cases

The rule of a search tree makes the order of a node's values plain. Everything on a node's right is larger, so the next value is somewhere there, and the smallest of those values is the leftmost of the right subtree. When the node has no right subtree, the next value is above it: it is the first ancestor larger than the node whose left side holds the node, and every ancestor smaller than the node is ruled out.

The descent can track that ancestor while it looks for the value, so one pass answers the question in both cases.

## The lesson tree

The seven values of the earlier rows are built again.

| Value | Successor | Steps | Predecessor | Steps |
| --- | --- | --- | --- | --- |
| 50 | 60 | 2 | 40 | 2 |
| 40 | 50 | 3 | 30 | 3 |
| 20 | 30 | 3 | none | 3 |
| 80 | none | 3 | 70 | 3 |
| 45 | none | 3 | none | 3 |

The successor of fifty is the sixty below its right child, because the seventy has a left child and the leftmost of that subtree is the sixty. The successor of forty is the fifty above it, because forty has no right subtree and the first ancestor larger than it is the fifty.

## What the two cases cost

The right-subtree case costs one step to the right and then the length of the left edge below it. The ancestor case costs the depth of the node, because the answer is on the path the descent already took.

| Case | Cost | Where the answer is |
| --- | --- | --- |
| A right subtree | one step plus its left edge | below the node |
| No right subtree | the depth of the node | above the node |

The two costs are why a search tree answers a successor question without a walk: the answer is always on the path or one edge off it.

## The value that is not there

A value that is not in the tree has no successor and no predecessor, because neither is defined for it. The row reports a missing neighbour rather than the next value that happens to be near, and the largest and smallest values of the tree have one neighbour missing each.

## The code

The successor, which tracks the last ancestor it went left from:

```java
    public Integer successor(BstNode root, int value) {
        BstNode node = root;
        BstNode ancestor = null;
        while (node != null) {
            steps++;
            path.add(node.value);
            if (value < node.value) {
                ancestor = node;
                node = node.left;
            } else if (value > node.value) {
                node = node.right;
            } else {
                if (node.right != null) {
                    return leftmost(node.right);
                }
                return ancestor == null ? null : ancestor.value;
            }
        }
        return null;
    }
```

The predecessor is the same loop with the two sides exchanged, and both share the two helpers that walk an edge to its end.

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The successor or the predecessor | the depth of the value plus one edge | one reference |
| Both of one value | two descents | one reference |
| The same from a walk | one visit per node | the height |

![Diagram: the two cases of a successor](../diagrams/10-inorder-successor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the value] --> B[Has a right subtree?]
  B --> C[Yes: the leftmost value below it]
  C --> D[No: the first ancestor larger than it]
  D --> E[The answer is on the path or one edge off it]
```

</details>

## Where this row leads

The next row is the mirror, the predecessor, and the rows after that use both to answer questions about ranges and about the values nearest a target. Read [the two cases](../explanations/sc-cases.md) and [the ancestor](../explanations/sc-ancestor.md) before the two practice problems.
