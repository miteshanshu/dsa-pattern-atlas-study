[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 654. Maximum Binary Tree

## The statement

Given an array of distinct values, build the tree whose root is the largest value, whose left subtree is built from the part before it and whose right subtree is built from the part after it.

## Hints

1. Find the largest value of the range, and make it the root.
2. Recurse on the part to its left and on the part to its right.
3. An empty range has no node, which is the base case.

## The solution

```java
public final class Q654 {

    private Q654() {
    }

    public static BstNode constructMaximumBinaryTree(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private static BstNode build(int[] nums, int low, int high) {
        if (low > high) {
            return null;
        }
        int best = low;
        for (int i = low + 1; i <= high; i++) {
            if (nums[i] > nums[best]) {
                best = i;
            }
        }
        BstNode node = new BstNode(nums[best]);
        node.left = build(nums, low, best - 1);
        node.right = build(nums, best + 1, high);
        return node;
    }
}
```

## What it costs

Finding the maximum of a range costs the length of that range, and the ranges shrink as the recursion deepens, so the time is quadratic in the worst case and the space is the height of the recursion.

## On the official examples

- `[3, 2, 1, 6, 0, 5]` gives `[6, 3, 5, null, 2, 0, null, null, 1]`, because six is the largest and splits the array into three, two, one and zero, five.
- `[3, 2, 1]` gives `[3, null, 2, null, 1]`, a right chain, because every value is smaller than the one before it.

## What to watch

- Assuming the result is a search tree: its walk in order returns the original array order, not a sorted one.
- Recomputing the maximum of every range from scratch when a stack would do it in one pass.
- Getting the split wrong by including the maximum in one of the parts.

![Diagram: six becomes the root](../diagrams/ext-solution-654.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Find the maximum of the range] --> B[It becomes the root]
  B --> C[The left part is its left subtree]
  C --> D[The right part is its right subtree]
  D --> E[Six becomes the root]
```

</details>

## Where to read next

[The practice route](../problem-sets/ext-practice.md) lists both problems in the order this row recommends.
