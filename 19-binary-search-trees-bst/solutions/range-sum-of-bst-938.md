[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 938. Range Sum of BST

## The statement

Given the root of a binary search tree and two integers, return the sum of the values of all nodes whose value lies in the closed range from the lower one to the upper one.

## Hints

1. A value below the range cannot be in the answer, and neither can anything on its left, because everything there is smaller still.
2. A value above the range cannot be in the answer, and neither can anything on its right, for the same reason.
3. So a value outside the range sends the reading to one side, and only a value inside it asks for both.

## The solution

```java
public final class Q938 {

    private Q938() {
    }

    /**
     * The sum of the values inside the closed range, with the bounds deciding which side to read.
     *
     * <p>A value below the range rules out its own left subtree, because everything there is
     * smaller still, and a value above the range rules out its right subtree for the same reason.
     * Only a value inside the range needs both sides read.</p>
     */
    public static int rangeSumBST(BstNode root, int low, int high) {
        return rangeSumBST(root, low, high, new int[1]);
    }

    /** The same sum, counting every node read into the first slot of the given array. */
    public static int rangeSumBST(BstNode root, int low, int high, int[] reads) {
        if (root == null) {
            return 0;
        }
        reads[0]++;
        if (root.value < low) {
            return rangeSumBST(root.right, low, high, reads);
        }
        if (root.value > high) {
            return rangeSumBST(root.left, low, high, reads);
        }
        return root.value + rangeSumBST(root.left, low, high, reads)
                + rangeSumBST(root.right, low, high, reads);
    }

    /** The same sum read without the bounds, which visits every node of the shape. */
    public static int rangeSumEverywhere(BstNode root, int low, int high) {
        if (root == null) {
            return 0;
        }
        int inside = root.value >= low && root.value <= high ? root.value : 0;
        return inside + rangeSumEverywhere(root.left, low, high) + rangeSumEverywhere(root.right, low, high);
    }
}
```

## What it costs

A value outside the range is read once and sends the reading to one child, so only the paths that could hold values in the range are followed. A value inside the range costs both children, so a wide range reads the whole tree and a range that excludes every value reads a single path.

## On the official examples

- `[10, 5, 15, 3, 7, null, 18]` with the range 7 to 15 gives 32, because seven, ten and fifteen are inside, and five of the six nodes are read.
- `[10, 5, 15, 3, 7, 13, 18, 1, null, 6]` with the range 6 to 10 gives 23, because six, seven and ten are inside, and six of the nine nodes are read.

## What to watch

- Reading both sides of a value outside the range, which costs the whole tree for the same answer.
- Using a closed range on one side and an open one on the other, which drops a value that equals an end.
- Adding the value before checking the range, which adds values that were only on the path.

![Diagram: the bounds decide the side](../diagrams/val-solution-938.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare the value with the range] --> B[Below it: read only the right]
  B --> C[Above it: read only the left]
  C --> D[Inside it: add and read both]
  D --> E[The sum of what is inside]
```

</details>

## Where to read next

[99](recover-binary-search-tree-99.md) uses the walk in order to find the two values that are out of place.
