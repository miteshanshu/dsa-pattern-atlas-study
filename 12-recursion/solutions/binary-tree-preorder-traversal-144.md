# Solution: Binary Tree Preorder Traversal (144)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 144](../diagrams/tree-traversal-solution-144.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start from the root"] --> B
 B["Missing node: return"] --> C
 C["Add the value of the node"] --> D
 D["Call for the left child"] --> E
 E["Call for the right child"]
```

</details>

## Problem and contract

[Problem 144](https://leetcode.com/problems/binary-tree-preorder-traversal/) gives the root of a binary tree and asks for the preorder traversal of its values. Official examples: the tree `1 null 2 3` gives `[1,2,3]`, the tree `1 2 3 4 5 null 8 null null 6 7 9` gives `[1,2,4,5,6,7,3,8,9]`, an empty tree gives `[]` and a single node `1` gives `[1]`. Official constraints: the number of nodes is from 0 to 100, and each value is from -100 to 100. The statement has a follow-up that asks for an iterative solution.

## Approach

A call for a node that is missing returns at once. Otherwise it adds the value of the node to the shared list, then makes a call for the left child, then a call for the right child. That is the order of preorder, so the list is right by the proof of the lesson. The calls are `2n + 1` and the depth is at most 101 by the official limit, which is safe for Java. The recursive solution is the one asked for by the lesson. The follow-up is not solved here.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: one call adds the value of its node, then calls for the left child and for the right child. */
public final class PreorderTraversal {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        visit(root, out);
        return out;
    }

    private void visit(TreeNode node, List<Integer> out) {
        if (node == null) return;
        out.add(node.val);
        visit(node.left, out);
        visit(node.right, out);
    }
}
```

## Complexity

Time O(n) for `n` nodes. Space O(h) for the calls, where `h` is the height, at most 100 by the official limit, plus the output list.

## What was tested

The official examples above, 500 random trees of up to 100 nodes against a loop with a stack, and a chain of 100 nodes, in the module tests, plus 6000 random trees from a separate harness (seed 1052) against a stack on arrays. The loop is the iterative version that the follow-up asks for, so for this problem the oracle checks the order and not the idea of the recursion.

## Mistakes to avoid

- Adding the value after the calls, which gives postorder.
- Forgetting the missing node, which reads a field of nothing.
- Building a new list in every call and losing the values of the other calls.
- Calling for the right child before the left child.
- Treating a node with one child as a leaf.
