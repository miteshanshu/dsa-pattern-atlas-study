[Trees](../README.md) | [Repository root](../../README.md)

# 1372. Longest ZigZag Path in a Binary Tree

## The statement

A zigzag path starts anywhere, moves to a child, and turns at every step. Return the number of edges in the longest such path.

## Hints

1. Carry the direction the next step must take, and move only that way to continue a path.
2. Let the walk also start a fresh path at every node, in both directions, because the best path may begin below the root.
3. Keep the best length seen anywhere, and count edges rather than nodes.

## The solution

```java
public final class Q1372 {

    private static int best;

    private Q1372() {
    }

    public static int longestZigZag(SymNode root) {
        best = 0;
        step(root, true);
        step(root, false);
        return best;
    }

    private static int step(SymNode node, boolean toLeft) {
        if (node == null) {
            return -1;
        }
        int fromLeft = step(node.left, false);
        int fromRight = step(node.right, true);
        best = Math.max(best, Math.max(fromLeft, fromRight) + 1);
        return toLeft ? fromLeft + 1 : fromRight + 1;
    }
}
```

## Why it is right

A call returns the length of the longest zigzag that starts at its node and leaves in a given direction, so the value passed up is built from the one child that continues the turn. The best length is updated at every node from both directions, which covers every possible start, and a missing child returns minus one so that a leaf contributes a length of zero.

## Cost

Every node is visited a constant number of times, so the cost is linear in the nodes, and the extra space is the height of the recursion.

## Edges

- The first example answers `3`, with the path right, left, right.
- The second example answers `4`, with the path left, right, left, right.
- A single node answers `0`, because a path of one node has no edges.

![Diagram: turn at every step](../diagrams/sym-solution-1372.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the direction down] --> B[Continue only by turning]
  B --> C[Keep the best length]
  C --> D[Every node is a start]
```

</details>
