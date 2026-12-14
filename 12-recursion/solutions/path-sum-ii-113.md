# Solution: Path Sum II (113)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 113](../diagrams/tree-traversal-solution-113.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start with an empty path"] --> B
 B["Add the value, lower the sum"] --> C
 C["At a leaf: sum 0, copy the path"] --> D
 D["Else call for each child"] --> E
 E["Remove the value, return"]
```

</details>

## Problem and contract

[Problem 113](https://leetcode.com/problems/path-sum-ii/) gives the root of a binary tree and an integer `targetSum`, and asks for all root-to-leaf paths where the sum of the node values equals the target. Each path is a list of node values, and the paths may be in any order. A leaf is a node with no children. Official examples: the tree `5 4 8 11 null 13 4 7 2 null null 5 1` with target 22 gives `[[5,4,11,2],[5,8,4,5]]`, the tree `1 2 3` with target 5 gives `[]`, and the tree `1 2` with target 0 gives `[]`. Official constraints: the number of nodes is from 0 to 5000, node values are from -1000 to 1000, and the target is from -1000 to 1000.

## Approach

A call for a missing node returns at once. Otherwise it adds the value of its node to the shared path and subtracts it from the sum still needed. If the node is a leaf and nothing is still needed, it records a copy of the path. If the node is not a leaf, it makes a call for each child. Before it returns, it removes its own value from the end of the path. That undo is what keeps the shared path exact for the next call, and the copy is what keeps a recorded path from changing later. Values can be negative, so a sum that is too large or too small at a node proves nothing, and the call does not stop early. A node with one child is not a leaf, so the call for its missing child just returns. The depth is at most 5000 by the official limit. That is deep for a default stack, and the tests run it on a larger one.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call adds its value to the path and takes it from the remaining sum. At a leaf it records a copy of the path when nothing remains. It removes its value from the path before it returns, so the path is exact for the next call. */
public final class PathSumTwo {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> found = new ArrayList<>();
        walk(root, targetSum, new ArrayList<>(), found);
        return found;
    }

    private void walk(TreeNode node, int remaining, List<Integer> path, List<List<Integer>> found) {
        if (node == null) return;
        path.add(node.val);
        remaining -= node.val;
        if (node.left == null && node.right == null) {
            if (remaining == 0) found.add(new ArrayList<>(path));
        } else {
            walk(node.left, remaining, path, found);
            walk(node.right, remaining, path, found);
        }
        path.remove(path.size() - 1);
    }
}
```

## Complexity

Time O(n) calls, plus the copies. Each recorded path is copied once, at most `h` values, so the worst case is O(n^2), for example a long chain with many leaves at its end. Space O(h) for the calls and the path, plus the output.

## What was tested

The official examples above, 800 random trees of up to 59 nodes against a stack of partial paths, a single node with a negative target, and a chain of 5000 nodes with target 5000 and 4999 on a thread with a 64 MB stack, in the module tests, plus 6000 random trees from a separate harness (seed 1052), half with values from -3 to 3 and half with values from -1000 to 1000. The oracle is a different method from the recursion. It is not a submission to an online judge.

## Mistakes to avoid

- Recording the path without a copy.
- Forgetting to remove the value before returning.
- Counting a node with one child as a leaf, so paths end where they should not.
- Stopping when the sum goes past the target, which is wrong for negative values.
- Checking the sum at every node and not only at a leaf.
- Assuming the default stack holds 5000 calls.
