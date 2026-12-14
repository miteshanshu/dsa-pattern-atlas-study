[Trees](../README.md) | [Repository root](../../README.md)

# 1026. Maximum Difference Between Node and Ancestor

## The statement

Given the root of a binary tree, return the largest difference between the values of two different nodes where one is an ancestor of the other.

## Hints

1. A node's ancestors are exactly the nodes on the path above it, so the walk already holds them.
2. Carry the smallest and the largest value seen above, and the widest gap at this node is the larger of the two differences.
3. Widen those bounds with the current value before descending, so a node is never compared with itself.

## The solution

```java
public final class Q1026 {

    private Q1026() {
    }

    public static int maxAncestorDiff(RunNode root) {
        if (root == null) {
            return 0;
        }
        return spread(root, root.value, root.value);
    }

    private static int spread(RunNode node, int low, int high) {
        int best = Math.max(high - node.value, node.value - low);
        int nextLow = Math.min(low, node.value);
        int nextHigh = Math.max(high, node.value);
        if (node.left != null) {
            best = Math.max(best, spread(node.left, nextLow, nextHigh));
        }
        if (node.right != null) {
            best = Math.max(best, spread(node.right, nextLow, nextHigh));
        }
        return best;
    }
}
```

## Why it is right

The smallest and largest values above a node decide its widest gap, because the difference is largest against one of the two extremes. Carrying those two numbers down keeps them true for every node: the node compares against them, then passes them widened by its own value.

By induction down the tree, every ancestor pair is considered at the lower of the two nodes, and the largest difference found anywhere is returned.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the height of the tree for the call frames.

## Edges

- `[8, 3, 10, 1, 6, null, 14, null, null, 4, 7, 13]` answers `7`, from eight and one.
- `[1, null, 2, null, null, null, 0, null, null, null, null, null, null, 3]` answers `3`, from zero and three.
- A single node answers `0`, because the two nodes must be different.
- The empty tree answers `0`.

![Diagram: the bounds carried down](../diagrams/run-solution-1026.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the low and the high] --> B[Take the larger gap here]
  B --> C[Pass the wider bounds down]
  C --> D[The best survives the return]
```

</details>
