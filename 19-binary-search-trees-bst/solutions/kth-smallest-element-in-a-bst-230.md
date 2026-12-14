[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 230. Kth Smallest Element in a BST

## The statement

Given the root of a binary search tree and an integer k, return the kth smallest value of all the values in the tree, counting from one.

## Hints

1. The walk in order emits the values sorted, so the kth value the walk emits is the answer, but that reads up to k values.
2. The tree already knows how many values each subtree holds, so a count answers the question without emitting anything.
3. If the left subtree holds exactly k minus one values, the node is the answer. If it holds more, the answer is on the left with the same k. If it holds fewer, the answer is on the right with k reduced.

## The solution

```java
/** LeetCode 230. Kth Smallest Element in a BST. */
public final class Q230 {

    private Q230() {
    }

    /**
     * The kth smallest value, found by counting instead of walking.
     *
     * <p>Every node is told how many values its subtree holds, and that count decides which side
     * the answer is on: if the left subtree holds fewer than k-1 values the answer is the node, and
     * otherwise the walk descends one side and the other side is never entered.</p>
     */
    public static int kthSmallest(BstNode root, int k) {
        int left = size(root.left);
        if (k == left + 1) {
            return root.value;
        }
        if (k <= left) {
            return kthSmallest(root.left, k);
        }
        return kthSmallest(root.right, k - left - 1);
    }

    private static int size(BstNode node) {
        return node == null ? 0 : 1 + size(node.left) + size(node.right);
    }
}
```

## What it costs

Each step counts the values of one subtree and then descends one side, so the work is the sizes of the subtrees the walk passes and the space is the height of the recursion. Nothing is emitted, so the kth value is found without reading the values before it.

## On the official examples

- The tree 3, 1, 4, null, 2 with k of one answers 1, the leftmost value.
- The tree 5, 3, 6, 2, 4, null, null, 1 with k of three answers 3.
- The lesson tree answers 40 for k of three, 20 for k of one and 80 for k of seven.

## Why the count and not the walk

The ordered walk answers the same question in k visits and a stack of pending nodes. The count answers it in one descent with no stack beyond the recursion, which is why the question asks for it and why the follow-up asks what changes when the tree is modified often.

![Diagram: the count that picks a side](../diagrams/rs-solution-230.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count the values of the left subtree] --> B[The count plus one is k, so the node answers]
  B --> C[The count is larger, so go left with k unchanged]
  C --> D[The count is smaller, so go right with k reduced]
```

</details>

## Where to read next

- [The guide behind the rule](../../patterns/dfs-bst-pruning.md)
- [The shapes the same rule counts](unique-binary-search-trees-96.md)
- [The row that teaches the rule](../notes/20-range-sum-of-bst.md)
