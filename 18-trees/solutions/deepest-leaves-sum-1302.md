[Trees](../README.md) | [Repository root](../../README.md)

# 1302. Deepest Leaves Sum

## The statement

Given the root of a binary tree, return the sum of the values on its deepest level.

## Hints

1. Walk one level at a time, so the last level the walk reaches is the deepest one.
2. Keep one sum for the level being taken, and replace the answer with it once the level is finished.
3. Stop when the next level is empty, and answer with the sum of the level just taken.

## The solution

```java
public final class Q1302 {

    private Q1302() {
    }

    public static int deepestLeavesSum(BtmNode root) {
        if (root == null) {
            return 0;
        }
        List<BtmNode> level = new ArrayList<>();
        level.add(root);
        int sum = 0;
        while (!level.isEmpty()) {
            int total = 0;
            List<BtmNode> next = new ArrayList<>();
            for (BtmNode node : level) {
                total += node.value;
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            sum = total;
            level = next;
        }
        return sum;
    }
}
```

## Why it is right

Each round sums every value on the current level and builds the next one, so the sums are the level sums in order. The answer is replaced at the end of every round, so when the walk stops the answer is the sum of the last non-empty level, which is the deepest level. Nothing is compared, because depth alone decides which level is kept.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the widest level for the two lists.

## Edges

- `[1, 2, 3, 4, 5, null, 6, 7, null, null, null, null, 8]` answers `15`, where the deepest level holds seven and eight.
- `[6, 7, 8, 2, 7, 1, 3, 9, null, 1, 4, null, null, null, 5]` answers `19`.
- A single node answers its own value, and an empty tree answers `0`.

![Diagram: the last level is the answer](../diagrams/btm-solution-1302.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sum one level at a time] --> B[Replace the sum each level]
  B --> C[Stop when no level is left]
  C --> D[The last sum is the answer]
```

</details>
