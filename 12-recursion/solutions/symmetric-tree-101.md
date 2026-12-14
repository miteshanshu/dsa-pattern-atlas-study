# Solution: Symmetric Tree (101)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 101](../diagrams/recursion-tree-solution-101.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call takes two nodes"] --> B
 B["Both missing: mirror"] --> C
 C["One missing: not a mirror"] --> D
 D["Values differ: not a mirror"] --> E
 E["Outer pair and inner pair"] --> F
 F["Start with the two children"]
```

</details>

## Problem and contract

[Problem 101](https://leetcode.com/problems/symmetric-tree/) gives the root of a binary tree and asks whether it is a mirror of itself. Official examples: the tree 1 / 2 2 / 3 4 4 3 gives true, and the tree 1 / 2 2 / null 3 null 3 gives false. Official constraints: 1 to 1000 nodes and values from -100 to 100. The follow up asks for a recursive and an iterative solution.

## Approach

A call is given two nodes that should mirror each other. Two missing nodes mirror, and one missing node does not. Otherwise the values must be equal, and the left child of the first node must mirror the right child of the second, and the right child of the first must mirror the left child of the second. The first call is given the two children of the root. The tree of calls has a call for each pair, and a pair uses two nodes, so there are at most about n / 2 pair calls plus the calls on missing nodes. This solution is the recursive one and does not solve the iterative follow up.

## Native code

```java
/** Standalone solution: a call is given two nodes that should mirror each other. Two missing nodes mirror, one missing node does not, and two nodes mirror when their values match and the outer pair and the inner pair mirror. Every call that has two nodes uses up two nodes of the tree. */
public final class SymmetricTree {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public boolean isSymmetric(TreeNode root) {
        return root == null || mirror(root.left, root.right);
    }

    private boolean mirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left);
    }
}
```

## Complexity

Time O(n) for `n` nodes, since each call that goes on uses two nodes of the tree. Space O(h) for the calls, where h is the height, at most about 500 pairs at the limit.

## What was tested

The official examples above and a single node, 800 random trees and their mirrors against the level lists of the tree, and two chains of 499 nodes that make 1000 nodes in all, in the module tests, plus 6000 random trees from a separate harness (seed 1057) against the level lists. No online verdict is claimed.

## Mistakes to avoid

- Comparing the left child with the left child and so missing the mirror.
- Comparing only the values and not the missing nodes.
- Treating a missing node and a node with value 0 as equal.
- Starting the first call with the root twice and so doing twice the work.
- Claiming the iterative follow up when only the recursive one is written.
