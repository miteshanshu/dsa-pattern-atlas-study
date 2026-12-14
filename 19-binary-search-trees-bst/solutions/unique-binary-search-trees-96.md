[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 96. Unique Binary Search Trees

## The statement

Given an integer n, return the number of structurally different search trees that hold exactly n distinct values, taken as one to n.

## Hints

1. The root of such a tree can be any of the n values, and each choice leaves a left range and a right range.
2. Each range is itself a search tree of the same kind, and its count depends only on how many values it holds, not on which ones.
3. So the answer for n values is the sum, over every choice of root, of the counts for the two ranges it leaves.

## The solution

```java
/** LeetCode 96. Unique Binary Search Trees. */
public final class Q96 {

    private Q96() {
    }

    /**
     * How many shapes a search tree of n distinct values can take.
     *
     * <p>Choosing the root splits the remaining values into a left range and a right range, and
     * each range is a smaller search tree of the same kind, so the counts multiply. The same rule
     * that lets a range walk skip a whole subtree also makes the count a product of two smaller
     * counts.</p>
     */
    public static int numTrees(int n) {
        int[] shapes = new int[n + 1];
        shapes[0] = 1;
        for (int size = 1; size <= n; size++) {
            long total = 0;
            for (int left = 0; left < size; left++) {
                total += (long) shapes[left] * shapes[size - 1 - left];
            }
            shapes[size] = (int) total;
        }
        return shapes[n];
    }
}
```

## What it costs

The table fills one entry per size, and filling one entry tries every split, so the time is the square of n and the space is n entries. The largest input the judge allows is nineteen, whose answer is 1767263190.

## On the official examples

- One value answers 1, because there is one tree of one node.
- Three values answer 5: the root can be the smallest, the middle or the largest, and the five shapes are the ones the question draws.
- Five values answer 42, and nineteen answers 1767263190, which fits in the range of an int.

## Why the range matters and not the values

The rule of a search tree says that everything left of the root is smaller and everything right is larger, so choosing the root splits the values into two ranges and each range is a smaller search tree of the same kind. The number of shapes a range allows therefore depends on its length alone, which is why one table over the length answers every range.

![Diagram: the shapes a range allows](../diagrams/rs-solution-96.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Choose the root] --> B[A left range and a right range]
  B --> C[Each range is a smaller search tree]
  C --> D[Multiply the two counts]
  D --> E[Add over every choice of root]
```

</details>

## Where to read next

- [The guide behind the rule](../../patterns/dfs-bst-pruning.md)
- [The count that picks a side](kth-smallest-element-in-a-bst-230.md)
- [The row that teaches the rule](../notes/20-range-sum-of-bst.md)
