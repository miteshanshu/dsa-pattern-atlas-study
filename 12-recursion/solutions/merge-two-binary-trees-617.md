# Solution: Merge Two Binary Trees (617)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 617](../diagrams/divide-and-conquer-solution-617.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call takes two nodes"] --> B
 B["One missing: return the other"] --> C
 C["Both here: new node with the sum"] --> D
 D["Left child: merge the left children"] --> E
 E["Right child: merge the right children"] --> F
 F["Return the new node"]
```

</details>

## Problem and contract

[Problem 617](https://leetcode.com/problems/merge-two-binary-trees/) gives two binary trees and asks for the tree that is made by putting one over the other. Where both have a node the value is the sum, and where only one has a node that node is used. The merge starts at the roots. Official examples: 1 3 2 5 with 2 1 3 null 4 null 7 gives 3 4 5 5 4 null 7, and 1 with 1 2 gives 2 2. Official constraints: 0 to 2000 nodes in each tree and values from -10000 to 10000.

## Approach

A call is given two nodes. If one is missing, the other is the answer, and that includes the case where both are missing. Otherwise the call makes a new node that holds the sum of the two values, sets its left child to the merge of the two left children and its right child to the merge of the two right children, and returns it. By induction on the height of the taller subtree, each call returns the merge of its two subtrees. A call that has only one node returns that subtree itself, so the result shares those nodes with the input. The tree of calls has a call for each position where both trees have a node, and one call for each missing child of such a position.

## Native code

```java
/** Standalone solution: a call is given two nodes. When one is missing the other is the answer. Otherwise the call splits into the two left children and the two right children, solves each pair by the same method, and combines them under a new node that holds the sum of the two values. */
public final class MergeTrees {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null) return root2;
        if (root2 == null) return root1;
        TreeNode merged = new TreeNode(root1.val + root2.val);
        merged.left = mergeTrees(root1.left, root2.left);
        merged.right = mergeTrees(root1.right, root2.right);
        return merged;
    }
}
```

## Complexity

Time O(m) where m is the number of positions that both trees have, which is at most the smaller tree. Space O(h) for the calls, where h is the larger height, and O(m) for the new nodes.

## What was tested

The official examples above, 800 random pairs of trees, some missing, against the value at every path, and two chains of 2000 nodes that merge to a chain of zeros, in the module tests, plus 6000 random pairs from a separate harness (seed 1058) against the paths. No online verdict is claimed.

## Mistakes to avoid

- Making a new node when only one node exists, which copies a subtree for no reason.
- Forgetting that both inputs can be missing.
- Changing the first tree in place when the caller expected both inputs to stay as they were.
- Adding the values of the children and not of the nodes.
- Using a loop with a queue and forgetting a missing child.
