[Trees](../README.md) | [Repository root](../../README.md)

# 1161. Maximum Level Sum of a Binary Tree

## The statement

The root sits at level one. Return the smallest level whose sum of values is the largest.

## Hints

1. Sum one level at a time, so the queue holds a whole level before the next is built.
2. Keep the best sum with its level number as you go.
3. Take a new level only when its sum is strictly larger, so the smallest level wins a tie.

## The solution

```java
public final class Q1161 {

    private Q1161() {
    }

    public static int maxLevelSum(TopNode root) {
        if (root == null) {
            return 0;
        }
        int best = Integer.MIN_VALUE;
        int bestLevel = 1;
        int level = 1;
        List<TopNode> current = new ArrayList<>();
        current.add(root);
        while (!current.isEmpty()) {
            int sum = 0;
            List<TopNode> next = new ArrayList<>();
            for (TopNode node : current) {
                sum += node.value;
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            if (sum > best) {
                best = sum;
                bestLevel = level;
            }
            current = next;
            level++;
        }
        return bestLevel;
    }
}
```

## Why it is right

Each pass over the current level adds every value on it and builds the next level, so the sums are the level sums in order. Keeping the first level that beats the best sum means a tie never replaces the earlier, smaller level, which is what the statement asks for.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the widest level for the two lists.

## Edges

- `[1, 7, 0, 7, -8, null, null]` answers `2`, where the second level sums to seven and the third to minus one.
- `[989, null, 10250, 98693, -89388, null, null, null, -32127]` answers `2`.
- A single node answers `1`, and a second level of negative values loses to the root.

![Diagram: one level at a time](../diagrams/top-solution-1161.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sum one level at a time] --> B[Compare with the best so far]
  B --> C[Keep the smaller level on a tie]
  C --> D[So the answer is the first best]
```

</details>
