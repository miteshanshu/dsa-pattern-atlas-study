[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 98. Validate Binary Search Tree

## The statement

Decide whether a tree is a search tree: every value in the left subtree is smaller than the node and every value in the right subtree is larger. The tree can be empty.

## Hints

1. Read the tree in order. A search tree gives a strictly increasing sequence there, so the question becomes whether any adjacent pair fails to increase.
2. Keep one remembered value instead of a range: the order visits values in increasing order, so the previous value is the only bound that matters.
3. A node whose own children look right can still break the rule higher up, which is why the remembered value has to come from the walk rather than from the parent.

## The solution

```java
/** LeetCode 98. Validate Binary Search Tree, read as a question about the order in order. */
public final class Q98 {

    private static boolean increasing;
    private static long previous;
    private static boolean seen;

    private Q98() {
    }

    /**
     * Whether the tree is a search tree, judged by the order rather than by bounds.
     *
     * <p>The walk in order of a search tree increases strictly, so the tree is a search tree
     * exactly when no adjacent pair in that order fails to increase. The bounds reading carries a
     * range down the recursion; this reading carries one remembered value across the whole walk,
     * which is the same information once the walk is in order.</p>
     */
    public static boolean isValidBST(BstNode root) {
        increasing = true;
        seen = false;
        previous = 0L;
        walk(root);
        return increasing;
    }

    private static void walk(BstNode node) {
        if (node == null || !increasing) {
            return;
        }
        walk(node.left);
        if (seen && node.value <= previous) {
            increasing = false;
            return;
        }
        previous = node.value;
        seen = true;
        walk(node.right);
    }
}
```

## What it costs

One visit per node and one comparison per adjacent pair, so the time is the size of the tree and the space is its height. The walk stops at the first failure, which is why the check reads the flag before it descends.

## On the official examples

- The tree 2 with children 1 and 3 is a search tree, and its order 1, 2, 3 increases.
- The tree 5 with children 1 and 4, where 4 has children 3 and 6, is not: its order is 1, 5, 3, 4, 6, and the pair 5 and 3 descends.
- The deeper trap 5 with 4 and 6, where 6 has children 3 and 7, also fails, at the pair 5 and 3, even though every parent and child pair on its own looks right.

## The other reading

The bounds reading carries a range down the recursion and rejects a value outside it. It answers the same question with the same cost. The two readings agree on every shape this row checked, which is a useful cross-check: a disagreement would mean a shape where the walk and the range disagree, and there is none.

![Diagram: the validation reading](../diagrams/sw-solution-98.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk in order] --> B[Remember the previous value]
  B --> C{The new value is larger}
  C -->|yes| D[Keep walking]
  C -->|no| E[Not a search tree]
```

</details>

## Where to read next

- [The pass behind this reading](../../patterns/inorder-inversion-detection.md)
- [The mode question next door](find-mode-in-binary-search-tree-501.md)
- [The row that teaches the pass](../notes/15-recover-swapped-bst.md)
