[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 235. Lowest Common Ancestor of a Binary Search Tree

## The statement

Given a search tree and two values that exist in it, return the node that is the lowest common ancestor of the two, where a node counts as a descendant of itself.

## Hints

1. At any node the rule tells you which side both values are on, so only one case needs a second look.
2. When the two values are on different sides, or one of them is the node, nothing deeper can hold both.
3. The answer is therefore the first node that does not send both values the same way, and the walk stops there.

## The solution

```java
/**
 * 235. Lowest Common Ancestor of a Binary Search Tree.
 *
 * <p>The rule names one side per step, so the answer is the first node that does not send both
 * values the same way.</p>
 */
public final class Q235 {

    private Q235() {
    }

    /** The lowest node that has both values below it, one of them possibly itself. */
    public static BstNode lowestCommonAncestor(BstNode root, int p, int q) {
        BstNode node = root;
        while (node != null) {
            if (p < node.value && q < node.value) {
                node = node.left;
            } else if (p > node.value && q > node.value) {
                node = node.right;
            } else {
                return node;
            }
        }
        return null;
    }
}
```

## What it costs

One comparison per level for the values that go the same way, and two for the level that decides. The time is the depth of the answer, and the space is one reference, because the walk keeps no list.

## On the official examples

- The values two and eight in the judge's tree answer six, which is the root.
- The values two and four answer two, because two is an ancestor of four and a node is its own descendant.
- The values two and one in the two-node tree answer two, which is the root again.

## What to watch

- Descending both sides at once, which turns a depth question into a walk of the whole tree.
- Testing for equality only at the end, which misses the case where one value is the answer.
- Returning a value instead of the node, when the judge asks for the node with its subtree.

## Where to read next

[236](../solutions/lowest-common-ancestor-of-a-binary-tree-236.md) asks the same question with the rule taken away.

![Diagram: the descent answers 235](../diagrams/lca-solution-235.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare both values with the node] --> B[Same side: go there]
  B --> C[Different sides: answer]
  C --> D[A node is its own descendant]
```

</details>
