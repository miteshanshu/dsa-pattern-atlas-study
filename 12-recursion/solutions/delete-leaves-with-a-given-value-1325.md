# Solution: Delete Leaves With a Given Value (1325)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1325](../diagrams/tree-traversal-solution-1325.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start from the root"] --> B
 B["Missing node: return nothing"] --> C
 C["Clean the left child, store it"] --> D
 D["Clean the right child, store it"] --> E
 E["Leaf with the target? return nothing"]
```

</details>

## Problem and contract

[Problem 1325](https://leetcode.com/problems/delete-leaves-with-a-given-value/) gives a binary tree `root` and an integer `target`, and asks to delete every leaf node with value `target`. A parent that becomes a leaf with value `target` after its child is deleted must be deleted too, and so on until nothing more can be deleted. Return the root. Official examples: the tree `1 2 3 2 null 2 4` with target 2 gives `1 null 3 null 4`, the tree `1 3 3 3 2` with target 3 gives `1 3 null null 2`, and the tree `1 2 null 2 null 2` with target 2 gives `1`. Official constraints: the number of nodes is from 1 to 3000, and node values and the target are from 1 to 1000.

## Approach

A call for a missing node returns nothing. Otherwise the call cleans the left subtree and stores what the call returns as the left child, then does the same for the right child. Only then does it look at its own node. If it now has no child and its value is the target, it returns nothing, and its parent stores that. Otherwise it returns itself. Because a node is looked at after its children, a parent that has just lost its last child is a leaf when it is looked at, so the chain of deletions needs no second pass. This is the postorder form of the lesson, and it is the reason the node is decided last. The depth is at most 3000 by the official limit, and the tests run it on a larger stack. The solution changes the tree it is given.

## Native code

```java
/** Standalone solution: a call first cleans its left subtree and its right subtree, and only then looks at its own node. If the node is now a leaf with the target value, the call returns null so the parent drops it. A parent that becomes a leaf is looked at after its children, so the chain of deletions needs no second pass. */
public final class DeleteLeaves {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public TreeNode removeLeafNodes(TreeNode root, int target) {
        if (root == null) return null;
        root.left = removeLeafNodes(root.left, target);
        root.right = removeLeafNodes(root.right, target);
        if (root.left == null && root.right == null && root.val == target) return null;
        return root;
    }
}
```

## Complexity

Time O(n), one call per node and one per missing child. Space O(h) for the calls, at most 3000 deep by the official limit.

## What was tested

The official examples above, 800 random trees of up to 60 nodes with values from 1 to 3 against repeated removal of leaves on a copy of the tree, a single node that is removed, and chains of 3000 nodes, one all removed and one all kept, on a thread with a 64 MB stack, in the module tests, plus 6000 random trees from a separate harness (seed 1052) against repeated removal on arrays. The oracle is a different method from the recursion. It is not a submission to an online judge.

## Mistakes to avoid

- Looking at the node before cleaning its children, so a parent that becomes a leaf stays.
- Forgetting to store what the call returns as the child.
- Removing only the leaves that exist at the start, which misses the new leaves.
- Forgetting that the root itself can be removed, so the answer can be empty.
- Assuming the default stack holds 3000 calls on every machine.
