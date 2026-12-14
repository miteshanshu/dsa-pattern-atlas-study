[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 108. Convert Sorted Array to Binary Search Tree

## The statement

Given an array in increasing order, build a height-balanced search tree and return its root. Any height-balanced tree is accepted.

## Hints

1. The middle of the array has as many values below it as above, so it is the root that keeps the two sides even.
2. Carry the range as two indexes rather than copying the halves.
3. Recursing on the two halves gives a balanced tree without ever measuring a height.

## The solution

```java
/** LeetCode 108. Convert Sorted Array to Binary Search Tree. */
public final class Q108 {

    private Q108() {
    }

    /**
     * Builds a height-balanced search tree from an array in increasing order.
     *
     * <p>The middle of each range becomes the node, so the two halves differ in size by at most
     * one and the finished tree is balanced. Any balanced answer is accepted, which is why the
     * choice between the lower and the upper middle does not matter.</p>
     */
    public static BstNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private static BstNode build(int[] nums, int low, int high) {
        if (low > high) {
            return null;
        }
        int middle = (low + high) >>> 1;
        BstNode node = new BstNode(nums[middle]);
        node.left = build(nums, low, middle - 1);
        node.right = build(nums, middle + 1, high);
        return node;
    }
}
```

## What it costs

One read per value and one node per value, so the time is the length of the array, and the space is the height of the tree for the recursion.

## On the official examples

- The array -10, -3, 0, 5 and 9 builds a tree of height three whose order in order is the array. The statement prints 0, -3, 9, -10 and 5 and says that 0, -10, 5, -3 and 9 is also accepted, which is exactly the difference between the two middles.
- The array 1 and 3 builds either value as the root, and the statement says both are accepted.

## Why the shift is safe

The middle is computed with an unsigned shift, which is the same as halving for the sizes this problem allows and cannot overflow on a range that large. The range is carried as two indexes, so no half is ever copied.

![Diagram: the array reading](../diagrams/bal-solution-108.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Take the range low to high] --> B{Low above high}
  B -->|yes| C[Return nothing]
  B -->|no| D[Take the middle value as the node]
  D --> E[Recurse on both halves]
```

</details>

## Where to read next

- [The guide behind the split](../../patterns/divide-and-conquer-analysis.md)
- [The list reading next door](convert-sorted-list-to-binary-search-tree-109.md)
- [The row that teaches the build](../notes/17-sorted-array-to-bst.md)
