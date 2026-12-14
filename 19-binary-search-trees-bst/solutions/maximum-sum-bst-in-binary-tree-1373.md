[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1373. Maximum Sum BST in Binary Tree

## The statement

Given a binary tree, return the largest sum of the values of any subtree that is also a search tree, counting an empty search tree as zero.

## Hints

1. A subtree is a search tree when both of its subtrees are and the node's value sits between the largest value of the left subtree and the smallest of the right one.
2. Ask the children first and report back: whether the subtree is a search tree, its size, its smallest and largest values and its sum.
3. Keep the best sum seen so far, and start it at zero because an empty search tree is allowed.

## The solution

```java
/** LeetCode 1373. Maximum Sum BST in Binary Tree. */
public final class Q1373 {

    private static int best;

    private Q1373() {
    }

    /**
     * The largest sum of any subtree that is a search tree, counting an empty one as zero.
     *
     * <p>Each call reports whether its subtree is a search tree, its size, its smallest and largest
     * values and its sum, and a node is a search tree when both children are and its own value sits
     * between the largest value of the left subtree and the smallest of the right one.</p>
     */
    public static int maxSumBST(BstNode root) {
        best = 0;
        walk(root);
        return best;
    }

    private static int[] walk(BstNode node) {
        if (node == null) {
            return new int[] {1, 0, Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }
        int[] left = walk(node.left);
        int[] right = walk(node.right);
        int sum = left[4] + right[4] + node.value;
        if (left[0] == 1 && right[0] == 1 && left[3] < node.value && node.value < right[2]) {
            if (sum > best) {
                best = sum;
            }
            return new int[] {1, left[1] + right[1] + 1, Math.min(left[2], node.value),
                Math.max(right[3], node.value), sum};
        }
        return new int[] {0, 0, 0, 0, sum};
    }
}
```

## What it costs

One visit per node and a constant amount of work at each, so the time is the number of nodes and the space is the height of the recursion.

## On the official examples

- The tree 1, 4, 3, 2, 4, 2, 5, 4, 6 answers 20, the sum of the search subtree rooted at 3.
- The tree 4, 3, 1, 2 answers 2, a single node, because no larger subtree is a search tree.
- Three negative values answer 0, because the empty tree is a search tree and every non-empty sum is negative.

## Why the empty tree is allowed

The statement asks for a subtree that is a search tree, and an empty tree satisfies the definition with a sum of zero. Starting the best sum at zero is therefore not a trick: it is the answer for a tree whose values are all negative.

![Diagram: the sum reading](../diagrams/lb-solution-1373.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the children] --> B{Both are search trees}
  B -->|no| C[Report not a search tree]
  B -->|yes| D{The value sits between the range}
  D -->|no| C
  D -->|yes| E[Record the sum and report the range]
```

</details>

## Where to read next

- [The guide behind the report](../../patterns/postorder-tree-dp.md)
- [The camera reading next door](binary-tree-cameras-968.md)
- [The row that teaches the report](../notes/19-largest-bst-in-binary-tree.md)
