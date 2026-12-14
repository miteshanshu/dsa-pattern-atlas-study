[Trees](../README.md) | [Repository root](../../README.md)

# 1609. Even Odd Tree

## The statement

A tree is even-odd when every even-indexed level holds odd values in strictly increasing order and every odd-indexed level holds even values in strictly decreasing order.

## Hints

1. Walk one level at a time, because every rule is a statement about a single level.
2. Keep the previous value of the level, so the order can be checked as you go.
3. Stop at the first value that fails its parity or its order, and answer true only after the last level passes.

## The solution

```java
public final class Q1609 {

    private Q1609() {
    }

    public static boolean isEvenOddTree(LrvNode root) {
        if (root == null) {
            return true;
        }
        List<LrvNode> level = new ArrayList<>();
        level.add(root);
        int depth = 0;
        while (!level.isEmpty()) {
            Integer previous = null;
            for (LrvNode node : level) {
                int value = node.value;
                if (depth % 2 == 0) {
                    if (value % 2 == 0) {
                        return false;
                    }
                    if (previous != null && value <= previous) {
                        return false;
                    }
                } else {
                    if (value % 2 != 0) {
                        return false;
                    }
                    if (previous != null && value >= previous) {
                        return false;
                    }
                }
                previous = value;
            }
            List<LrvNode> next = new ArrayList<>();
            for (LrvNode node : level) {
                if (node.left != null) {
                    next.add(node.left);
                }
                if (node.right != null) {
                    next.add(node.right);
                }
            }
            level = next;
            depth++;
        }
        return true;
    }
}
```

## Why it is right

Each round handles exactly one level, and the depth counter says whether that level must hold odd or even values. Inside the round the previous value is compared with the current one, so increasing and decreasing are both checked in the same pass, and strictness is enforced because an equal value fails. The walk stops at the first failure and answers true only when every level has passed.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the widest level for the two lists.

## Edges

- `[1, 10, 4, 3, null, 7, 9, 12, 8, 6, null, null, 2]` answers `true`, with odd levels rising and even levels falling.
- `[5, 4, 2, 3, 3, 7]` answers `false`, because the third level repeats a value.
- `[5, 9, 1, 3, 5, 7]` answers `false`, because the second level holds odd values.

![Diagram: check each level in one pass](../diagrams/lrv-solution-1609.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk one level at a time] --> B[Check the parity of the level]
  B --> C[Check the order inside it]
  C --> D[Stop at the first failure]
```

</details>
