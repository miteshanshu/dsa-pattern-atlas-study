# Solution: Count Complete Tree Nodes (222)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 222](../diagrams/recursion-tree-solution-222.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call takes a root"] --> B
 B["Walk the left spine, count"] --> C
 C["Walk the right spine, count"] --> D
 D["Equal: perfect, 2 to h minus 1"] --> E
 E["Else 1 plus both children"] --> F
 F["Only one child goes deep"]
```

</details>

## Problem and contract

[Problem 222](https://leetcode.com/problems/count-complete-tree-nodes/) gives the root of a complete binary tree and asks for the number of nodes, in less than O(n) time. In a complete tree every level except possibly the last is full, and the last level has its nodes as far to the left as possible. Official examples: the tree 1 2 3 4 5 6 gives 6, an empty tree gives 0, and the tree 1 gives 1. Official constraints: 0 to 50000 nodes, values from 0 to 50000, and the tree is complete.

## Approach

A call walks down the left edge of its tree and counts the nodes, and then walks down the right edge and counts. In a complete tree the left edge is never shorter than the right edge. When the two counts are equal the tree is perfect and has 2 to the power h, minus 1 nodes, where h is the count. Otherwise the call returns 1 plus the counts of the two children. In a complete tree that is not perfect, one of the two children is perfect, so its call ends at once, and only the other child goes on. So there is at most one call that goes on for each level, which is at most 2h + 1 calls, and each call walks at most 2h nodes. The tree of calls is therefore a chain with a perfect leaf hanging off each step.

## Native code

```java
/** Standalone solution: a call measures the left spine and the right spine of its tree. When they are equally long the tree is perfect and has 2 to the height minus 1 nodes. Otherwise one child is a perfect tree and the other is complete, so the call counts the root and both children. The field steps counts the nodes visited on the spines. */
public final class CountCompleteNodes {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public long steps;

    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        int left = 0, right = 0;
        for (TreeNode x = root; x != null; x = x.left) left++;
        for (TreeNode x = root; x != null; x = x.right) right++;
        steps += left + right;
        if (left == right) return (1 << left) - 1;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}
```

## Complexity

Time O(log squared n) for `n` nodes, from at most 2h + 1 calls of at most 2h steps each, where h is the number of levels. Space O(log n) for the calls. At 50000 nodes the run used 477 spine steps.

## What was tested

The official examples above and every n from 0 to 400 against a queue count, 50000, 32767, 32768 and 49999 with the step bound 2h times 2h + 1, in the module tests, plus 6000 random sizes from a separate harness (seed 1057) against the node count. No online verdict is claimed.

## Mistakes to avoid

- Visiting every node, which gives the right answer in linear time and misses the point of the statement.
- Using the right edge for a tree that is not complete.
- Writing 2 to the h and not 2 to the h minus 1.
- Counting the edges instead of the nodes on a spine.
- Forgetting the empty tree.
