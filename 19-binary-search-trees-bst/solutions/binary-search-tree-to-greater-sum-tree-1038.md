[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 1038. Binary Search Tree to Greater Sum Tree

## The statement

Every value of a search tree becomes itself plus the sum of all the values larger than it. The shape stays the same.

## Hints

1. The largest value has nothing larger than itself, so it becomes itself.
2. Read the values from the largest down and keep a running total: the total at each value is already the answer for that value.
3. Reading from the largest down is the mirror walk, so the addition happens between the right subtree and the left.

## The solution

```java
public final class Q1038 {

    private Q1038() {
    }

    /**
     * Replaces every value with itself plus the sum of the values larger than it.
     *
     * <p>The decreasing order is exactly the order of the additions: read the values from the
     * largest down, keep a running sum, and the sum at each value is already the total of
     * everything larger. So the walk that answers the kth largest value also answers this
     * question, when the running total is written back into the node.</p>
     */
    public static BstNode bstToGst(BstNode root) {
        return convert(root, new int[1]);
    }

    private static BstNode convert(BstNode node, int[] sum) {
        if (node == null) {
            return null;
        }
        BstNode right = convert(node.right, sum);
        sum[0] += node.value;
        BstNode fresh = new BstNode(sum[0]);
        fresh.right = right;
        fresh.left = convert(node.left, sum);
        return fresh;
    }
}
```

## What it costs

Every node is read once and one new node is built for each, so the time is linear in the size and the space is the height of the walk. The value has to be replaced rather than assigned because the node's value is final, which is why the method returns a new root.

## On the official examples

- The nine-value tree becomes `[30, 36, 21, 36, 35, 26, 15, null, null, null, 33, null, null, null, 8]`, because each value carries the total of everything above it.
- `[0, null, 1]` becomes `[1, null, 1]`, because the zero takes the one above it.

## What to watch

- Reading left first, which adds the smaller values before the larger ones.
- Writing the total into the node before the right subtree is converted, which loses the values that have not been added yet.
- Assuming the result is still a search tree: it is not, because the largest value now holds the smallest number.

![Diagram: the running total](../diagrams/lg-solution-1038.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the largest value first] --> B[Add it to a running total]
  B --> C[Write the total into the value]
  C --> D[Then the left subtree]
  D --> E[Every value carries what is above it]
```

</details>

## Where to read next

[703](kth-largest-element-in-a-stream-703.md) keeps the same order without a tree.
