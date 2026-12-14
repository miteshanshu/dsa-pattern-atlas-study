[Trees](../README.md) | [Repository root](../../README.md)

# 1123. Lowest Common Ancestor of Deepest Leaves

## The statement

Given the root of a binary tree, return the lowest node whose subtree holds every deepest leaf of the tree.

## Hints

1. A subtree can report the depth of its deepest leaf together with the node that is the shared ancestor of those leaves.
2. The deeper of the two children's reports is passed up with its depth increased by one.
3. When both depths are equal, this node is the shared ancestor of the deepest leaves below it.

## The solution

```java
public final class Q1123 {

    private Q1123() {
    }

    public static int lcaDeepestLeaves(LcaNode root) {
        if (root == null) {
            return -1;
        }
        return deepest(root).node.value;
    }

    private static Answer deepest(LcaNode node) {
        if (node == null) {
            return new Answer(null, 0);
        }
        Answer left = deepest(node.left);
        Answer right = deepest(node.right);
        if (left.depth > right.depth) {
            return new Answer(left.node, left.depth + 1);
        }
        if (right.depth > left.depth) {
            return new Answer(right.node, right.depth + 1);
        }
        return new Answer(node, left.depth + 1);
    }

    private static final class Answer {
        final LcaNode node;
        final int depth;

        Answer(LcaNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }
}
```

## Why it is right

Every subtree returns the depth of its deepest leaf and the node where all of its deepest leaves meet. If one side is deeper, the deepest leaves of the whole subtree are on that side, so its answer is passed up with one more level. If both sides are equally deep, the deepest leaves lie on both sides, so only this node holds them all.

By induction from the leaves, the root's answer is the shared ancestor of every deepest leaf.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the height of the tree for the call frames.

## Edges

- `[3, 5, 1, 6, 2, 0, 8, null, null, 7, 4]` answers `2`.
- `[1]` answers `1`, because the root is the deepest leaf.
- `[1, 2]` answers `2`, because the deeper leaf is the answer itself.
- `[1, 2, 3]` answers `1`, because the two deepest leaves share the root.

![Diagram: depth and node together](../diagrams/lca-solution-1123.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each subtree returns depth and node] --> B[The deeper side is passed up]
  B --> C[Equal depths: this node is the answer]
  C --> D[So the deepest leaves share it]
```

</details>
