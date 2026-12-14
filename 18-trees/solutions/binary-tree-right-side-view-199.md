[Trees](../README.md) | [Repository root](../../README.md)

# 199. Binary Tree Right Side View

## The statement

Given the root of a binary tree, return the values visible from the right side, ordered from top to bottom.

## Hints

1. Each depth contributes exactly one value, the rightmost node on that depth.
2. Walk the right child before the left, so the first node met at a depth is the rightmost one.
3. Record a value when the walk reaches a depth the answer does not have yet.

## The solution

```java
public final class Q199 {

    private Q199() {
    }

    public static List<Integer> rightSideView(BndNode root) {
        List<Integer> found = new ArrayList<>();
        if (root != null) {
            walk(root, 0, found);
        }
        return found;
    }

    private static void walk(BndNode node, int depth, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (depth == found.size()) {
            found.add(node.value);
        }
        walk(node.right, depth + 1, found);
        walk(node.left, depth + 1, found);
    }
}
```

## Why it is right

The walk reaches the nodes of a depth in right to left order, because it always descends the right side first. The first node of a depth is therefore the rightmost, and recording it once, when the answer's size equals the depth, keeps exactly that node.

Every depth that holds a node is reached, so the answer has one value per level and no more.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the height of the tree.

## Edges

- `[1, 2, 3, null, 5, null, 4]` answers `[1, 3, 4]`.
- `[1, 2, 3, 4, null, null, null, 5]` answers `[1, 3, 4, 5]`.
- `[1, null, 3]` answers `[1, 3]`, and the empty tree answers an empty list.

![Diagram: the right view](../diagrams/bnd-solution-199.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Visit the right child first] --> B[The first node at a depth is seen]
  B --> C[Record it and go deeper]
  C --> D[So each depth gives one value]
```

</details>
