# Solution: Binary Tree Paths (257)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 257](../diagrams/multiple-recursive-choices-solution-257.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the root with empty text"] --> B
 B["Missing node: return"] --> C
 C["Add the value to the text"] --> D
 D["Leaf: record the text"] --> E
 E["Else call for each child"]
```

</details>

## Problem and contract

[Problem 257](https://leetcode.com/problems/binary-tree-paths/) gives the root of a binary tree and asks for all root-to-leaf paths in any order. A leaf is a node with no children. Official examples: the tree `1 2 3 null 5` gives `["1->2->5","1->3"]` and the tree `1` gives `["1"]`. Official constraints: the number of nodes is from 1 to 100, and values are from -100 to 100.

## Approach

A call is given a node and the text of the path above it. A call for a missing node returns at once. Otherwise it adds the value of its node to the text. If the node is a leaf, it records the text. If not, it makes a call for the left child and a call for the right child, each with the text and an arrow. Strings do not change, so a call never has to take anything back. The calls are at most `2n + 1` for `n` nodes, and the depth is at most 101 by the official limit. The paths are in left to right order, which the official statement does not require.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call is given a node and the text of the path above it. It adds the value of its node to the text. At a leaf it records the text. Otherwise it makes one call for each child that exists, the left child first. */
public final class BinaryTreePaths {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> found = new ArrayList<>();
        walk(root, "", found);
        return found;
    }

    private void walk(TreeNode node, String above, List<String> found) {
        if (node == null) return;
        String here = above + node.val;
        if (node.left == null && node.right == null) {
            found.add(here);
            return;
        }
        walk(node.left, here + "->", found);
        walk(node.right, here + "->", found);
    }
}
```

## Complexity

Time O(n * h) for `n` nodes and height `h`, since each text is built from the text above it. Space O(h) for the calls plus the texts of the answer.

## What was tested

The official examples above, a path with a negative value, 800 random trees of up to 100 nodes against a stack of nodes with their path texts, and a chain of 100 nodes, in the module tests, plus 6000 random trees from a separate harness (seed 1054) against a stack on arrays. The oracle is a different method from the recursion. It is not a submission to an online judge.

## Mistakes to avoid

- Recording a node that has one child as if it were a leaf.
- Adding the arrow after the last node, or before the first.
- Forgetting the missing child, which reads a field of nothing.
- Using one shared text and not taking the value off after the calls.
- Calling for the right child before the left and then comparing with an answer in another order.
