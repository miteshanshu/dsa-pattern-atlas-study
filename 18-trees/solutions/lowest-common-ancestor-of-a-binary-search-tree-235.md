[Trees](../README.md) | [Repository root](../../README.md)

# 235. Lowest Common Ancestor of a Binary Search Tree

## The statement

Given a binary search tree and two of its nodes, return the lowest node that has both as descendants, where a node counts as a descendant of itself.

## Hints

1. In a search tree every value has one side, so the two values tell you where to go.
2. If both values are smaller than the current node, the answer is somewhere to the left; if both are larger, it is to the right.
3. The first node where they are not both on one side is where the two paths part, so it is the answer.

## The solution

```java
public final class Q235 {

    private Q235() {
    }

    public static int lowestCommonAncestor(LcaNode root, int first, int second) {
        LcaNode at = root;
        while (at != null) {
            if (first < at.value && second < at.value) {
                at = at.left;
            } else if (first > at.value && second > at.value) {
                at = at.right;
            } else {
                return at.value;
            }
        }
        return -1;
    }
}
```

## Why it is right

While both values are smaller, both lie in the left subtree, so the answer cannot be the current node. The same holds on the right. When one value is on each side, or one of them is the current node, the current node is the lowest that holds both, so the descent stops.

Because the tree is a search tree, each step discards one side entirely, so the descent follows one path and never looks at both.

## Cost

One step per level, so the cost is the height of the tree, and the extra space is one reference.

## Edges

- `[6, 2, 8, 0, 4, 7, 9, null, null, 3, 5]` with `2` and `8` answers `6`.
- The same tree with `2` and `4` answers `2`, because a node is a descendant of itself.
- `[2, 1]` with `2` and `1` answers `2`, and two values inside one subtree answer that subtree's root.

![Diagram: descending a search tree](../diagrams/lca-solution-235.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare both values with the node] --> B[Both smaller: go left]
  B --> C[Both larger: go right]
  C --> D[Otherwise this node is the answer]
```

</details>
