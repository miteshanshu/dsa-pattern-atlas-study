[Trees](../README.md) | [Repository root](../../README.md)

# 513. Find Bottom Left Tree Value

## The statement

Given the root of a binary tree, return the leftmost value in its last row.

## Hints

1. The answer is the first node of the deepest row, so the walk has to know how deep it has been.
2. Walk the left child before the right, so the first node met on a row is its leftmost.
3. Record a value only when the walk reaches a depth deeper than any seen before.

## The solution

```java
public final class Q513 {

    private Q513() {
    }

    public static int findBottomLeftValue(BndNode root) {
        if (root == null) {
            return -1;
        }
        int[] best = {-1, -1};
        walk(root, 0, best);
        return best[1];
    }

    private static void walk(BndNode node, int depth, int[] best) {
        if (node == null) {
            return;
        }
        if (depth > best[0]) {
            best[0] = depth;
            best[1] = node.value;
        }
        walk(node.left, depth + 1, best);
        walk(node.right, depth + 1, best);
    }
}
```

## Why it is right

The walk visits the nodes of a row from left to right, so the first node it meets on a row is that row's leftmost. Recording a value only when the depth is deeper than anything seen so far means each new row replaces the answer exactly once, at its leftmost node, and nodes later on the same row never do.

When the walk ends, the last row recorded is the deepest row, and the value kept is its leftmost.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the height of the tree.

## Edges

- `[2, 1, 3]` answers `1`.
- `[1, 2, 3, 4, null, 5, 6, null, null, null, null, 7]` answers `7`, because the deepest row holds only seven.
- A single node answers its own value, and the empty tree answers nothing.

![Diagram: the bottom left](../diagrams/bnd-solution-513.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Visit the left child first] --> B[Record a value only on a deeper row]
  B --> C[The first node of the last row wins]
  C --> D[So the answer is the deepest leftmost]
```

</details>
