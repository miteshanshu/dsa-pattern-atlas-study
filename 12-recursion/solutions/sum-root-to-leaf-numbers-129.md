# Solution: Sum Root to Leaf Numbers (129)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 129](../diagrams/tail-recursion-solution-129.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the root with number 0"] --> B
 B["Missing node: return 0"] --> C
 C["Add the digit to the number"] --> D
 D["Leaf: return the number"] --> E
 E["Else add the two answers"]
```

</details>

## Problem and contract

[Problem 129](https://leetcode.com/problems/sum-root-to-leaf-numbers/) gives the root of a binary tree of digits and asks for the sum of the numbers that the root-to-leaf paths make. A leaf has no children. Official examples: `1 2 3` gives 25 and `4 9 0 5 1` gives 1026. Official constraints: 1 to 1000 nodes, digits from 0 to 9, a depth of at most 10, and the answer fits in an int.

## Approach

A call is given a node and the number that the digits above it make. A missing node gives 0. Otherwise the call makes the number ten times larger and adds its digit. At a leaf it returns that number. Otherwise it returns the sum of the calls for the left and the right child. The accumulator goes down, but the sum of two calls waits, so this is accumulator passing and not a tail call. By induction on the height, a call returns the sum of the numbers of the paths below its node, each read with the number it was given as its start. With a depth of at most 10 the stack is not a problem.

## Native code

```java
/** Standalone solution: a call is given a node and the number that the digits above it make. It makes the number one digit longer with its own digit. At a leaf that number is added to the answer, and otherwise the answers of the two children are added. */
public final class RootLeafNumbers {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public int sumNumbers(TreeNode root) {
        return walk(root, 0);
    }

    private int walk(TreeNode node, int above) {
        if (node == null) return 0;
        int here = above * 10 + node.val;
        if (node.left == null && node.right == null) return here;
        return walk(node.left, here) + walk(node.right, here);
    }
}
```

## Complexity

Time O(n) for `n` nodes. Space O(h) for the calls, which is at most 10 by the official limits.

## What was tested

The official examples above, a tree with the single digit 0, a root 0 with the single child 5, a chain of 10 ones that gives 1111111111, and 800 random trees of up to 6 levels against a stack that reads the text of each path, in the module tests, plus 6000 random trees from a separate harness (seed 1055) against a stack that carries the number as a BigInteger. No online verdict is claimed.

## Mistakes to avoid

- Adding the digit and then making the number larger, so each digit is multiplied once too often.
- Counting a node with one child as a leaf.
- Adding the numbers of the inner nodes as well as of the leaves.
- Returning the digit of a leaf and not the whole number at a leaf.
- Using int for a depth beyond the official limits.
