[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 530. Minimum Absolute Difference in BST

## The statement

Given the root of a search tree, return the smallest absolute difference between the values of any two different nodes.

## Hints

1. The walk in order reads the values sorted, so the closest pair must be neighbours in that order.
2. Keep the value read just before the current one and compare the two.
3. The first value has no predecessor, so start comparing from the second.

## The solution

```java
public final class Q530 {

    private static int best;
    private static int previous;
    private static boolean seen;

    private Q530() {
    }

    public static int getMinimumDifference(BstNode root) {
        best = Integer.MAX_VALUE;
        previous = 0;
        seen = false;
        walk(root);
        return best;
    }

    private static void walk(BstNode node) {
        if (node == null) {
            return;
        }
        walk(node.left);
        if (seen && node.value - previous < best) {
            best = node.value - previous;
        }
        previous = node.value;
        seen = true;
        walk(node.right);
    }
}
```

## What it costs

One visit per node, so linear time, and the extra space is the height of the recursion. A sorted list of the values would answer the same question in the same time and more space.

## On the official examples

- `[4, 2, 6, 1, 3]` gives one, from the pair four and three.
- `[1, 0, 48, null, null, 12, 49]` gives one, from the pair forty-eight and forty-nine.

The lesson tree of this row, seven values from twenty to eighty, gives ten.

## What to watch

- Comparing a value with its parent instead of its predecessor: the closest pair can be two cousins.
- Starting the comparison at the first value, which compares it with a placeholder.
- Building the sorted list first when one variable is enough.

![Diagram: the closest neighbours](../diagrams/bp-solution-530.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the left subtree first] --> B[Keep the previous value]
  B --> C[Compare with the current one]
  C --> D[Remember the smallest gap]
  D --> E[Official answer is one]
```

</details>

## Where to read next

[669](../solutions/trim-a-binary-search-tree-669.md) uses the other half of the rule, the bounds.
