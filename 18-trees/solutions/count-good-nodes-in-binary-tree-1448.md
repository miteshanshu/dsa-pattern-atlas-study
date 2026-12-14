[Trees](../README.md) | [Repository root](../../README.md)

# 1448. Count Good Nodes in Binary Tree

## The statement

A node is good when no node on the path from the root to it holds a larger value. Return how many good nodes the tree has.

## Hints

1. Carry the largest value seen so far down the recursion, starting with the smallest possible value.
2. Count a node when its value is not smaller than that largest value.
3. Pass the larger of the two into both children, so each path keeps its own record.

## The solution

```java
public final class Q1448 {

    private Q1448() {
    }

    public static int goodNodes(LrvNode root) {
        return count(root, Integer.MIN_VALUE);
    }

    private static int count(LrvNode node, int best) {
        if (node == null) {
            return 0;
        }
        int found = node.value >= best ? 1 : 0;
        int top = Math.max(best, node.value);
        return found + count(node.left, top) + count(node.right, top);
    }
}
```

## Why it is right

Every call knows the largest value on the path above it, so a node is good exactly when its own value is at least that number. The root is always good, because nothing above it is larger and the starting value is the smallest an int can hold. Passing the larger of the two values down means each subtree sees the true maximum of its own path, and the counts of the two subtrees add to the whole.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the height of the tree for the recursion.

## Edges

- `[3, 1, 4, 3, null, 1, 5]` answers `4`, where three, four, five and the lower three are good.
- `[3, 3, null, 4, 2]` answers `3`, where two fails because three sits above it.
- A single node answers `1`, and an empty tree answers `0`.

![Diagram: the largest value on the path](../diagrams/lrv-solution-1448.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the largest value down] --> B[Count a node that is not smaller]
  B --> C[Pass the larger value on]
  C --> D[Add both subtrees]
```

</details>
