[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 04. Delete in BST

## The problem in one line

Removing a value starts with the same descent as a search, and what happens at the node depends on how many children it has: a leaf is one link cleared, a node with one child lifts that child, and a node with two children is replaced by its successor, which is then removed from the right subtree where it has no left child.

## Three shapes, three answers

The descent is the one the previous two rows taught. The difference is what the removal does once the node is found.

- A leaf has no children, so the link that points at it becomes null and nothing else moves.
- A node with one child cannot be dropped without losing a subtree, so its child takes its place.
- A node with two children cannot lift either child, because both sides would then be on the wrong side of the other. Its value is replaced by the smallest value of its right subtree, which is larger than everything on the left and smaller than everything else on the right, and that value is then removed from the right subtree, where it is a node with no left child and therefore easy.

## Why the successor

The successor of a value is the smallest value larger than it. In a search tree that value is the leftmost node of the right subtree, so it is larger than everything on the left of the removed node and smaller than everything else on the right. Putting it in the removed node's place keeps both sides correct, which is the whole reason the replacement works.

The predecessor, the largest value of the left subtree, is the mirror case and gives another valid tree with the same values. Both are correct, and they produce different shapes.

## The lesson tree

The seven values of the previous rows are built again: fifty, thirty, seventy, twenty, forty, sixty and eighty.

| Removal | Result | Cost |
| --- | --- | --- |
| 20, a leaf | 30 to 80 without 20 | 3 steps, 0 replaced |
| 30, two children | 20, 40, 50, 60, 70, 80 | 3 steps, 1 replaced |
| 50, the root | the same six values, root 60 | 4 steps, 1 replaced |
| 50, by predecessor | the same six values, root 40 | 4 steps, 1 replaced |
| 45, not present | unchanged | 3 steps, 0 replaced |

The root's removal is the one that changes the tree's top, and it is also the case that shows why the replacement has to be removed again: sixty moves up and the right subtree loses its smallest value.

## The code

The removal, with the replacement made before the recursion continues:

```java
    private BstNode remove(BstNode node, int value, boolean successor) {
        if (node == null) {
            return null;
        }
        steps++;
        path.add(node.value);
        if (value < node.value) {
            node.left = remove(node.left, value, successor);
            return node;
        }
        if (value > node.value) {
            node.right = remove(node.right, value, successor);
            return node;
        }
        if (node.left == null) {
            return node.right;
        }
        if (node.right == null) {
            return node.left;
        }
        replacements++;
        if (successor) {
            int next = smallest(node.right);
            BstNode lifted = new BstNode(next, node.left, node.right);
            lifted.right = remove(lifted.right, next, successor);
            return lifted;
        }
        int previous = largest(node.left);
        BstNode lifted = new BstNode(previous, node.left, node.right);
        lifted.left = remove(lifted.left, previous, successor);
        return lifted;
    }
```

The two directions, the neighbour queries and the counters are in [BstDelete](../src/main/java/atlas/atbst/BstDelete.java).

## What it costs

| Removal | Time | Space |
| --- | --- | --- |
| A leaf or one child | the depth | the depth |
| Two children | the depth plus one descent | the depth |

![Diagram: the three shapes of removal](../diagrams/04-delete-in-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the node to remove] --> B[A leaf is one link set to null]
  B --> C[One child is lifted into place]
  C --> D[Two children need a replacement]
  D --> E[The successor keeps the order]
  E --> F[Remove the successor in turn]
```

</details>

## Where this row leads

The next row finds the two extremes at the ends of the same edges, and the rows after that read the order for the kth value and the neighbours. Read [the three shapes](../explanations/del-shapes.md) and [why the successor works](../explanations/del-successor.md) before the two practice problems.
