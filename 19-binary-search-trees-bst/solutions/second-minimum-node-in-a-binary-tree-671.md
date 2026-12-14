[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 671. Second Minimum Node In a Binary Tree

## The statement

Given a special binary tree where every node's children are at least as large as the node, return the second smallest value, or minus one if every value is the same.

## Hints

1. The root holds the smallest value, so the answer is the smallest value larger than the root.
2. Walk down from the root and stop at the first node whose value is larger, because everything below such a node is at least as large.
3. Take the smaller of the two sides, and answer minus one when neither side offers one.

## The solution

```java
public final class Q671 {

    private Q671() {
    }

    public static int findSecondMinimumValue(BstNode root) {
        if (root == null) {
            return -1;
        }
        long found = smallestAbove(root, root.value);
        return found == Long.MAX_VALUE ? -1 : (int) found;
    }

    private static long smallestAbove(BstNode node, int floor) {
        if (node == null) {
            return Long.MAX_VALUE;
        }
        if (node.value > floor) {
            return node.value;
        }
        long left = smallestAbove(node.left, floor);
        long right = smallestAbove(node.right, floor);
        return Math.min(left, right);
    }
}
```

## What it costs

Each node is read at most once, and a side stops as soon as a larger value is met, so the time is linear in the worst case and the space is the height of the recursion.

## On the official examples

- `[2, 2, 5, null, null, 5, 7]` gives five, because five is the smallest value above the root's two.
- `[2, 2, 2]` gives minus one, because every value is two.

## What to watch

- Sorting the values first, which ignores the shape the problem gives.
- Answering the root's child instead of the smallest larger value, which is wrong when one side is deeper.
- Forgetting the minus one case, which happens whenever the tree holds a single distinct value.

![Diagram: the smallest value above the root](../diagrams/ext-solution-671.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The root is the smallest] --> B[Look for a larger value]
  B --> C[Stop at the first larger one]
  C --> D[Take the smaller of both sides]
  D --> E[None means minus one]
```

</details>

## Where to read next

[654](../solutions/maximum-binary-tree-654.md) takes the largest value of a range instead.
