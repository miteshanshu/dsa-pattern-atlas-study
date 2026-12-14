[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 236. Lowest Common Ancestor of a Binary Tree

## The statement

Given a general binary tree and two values that exist in it, return the node that is the lowest common ancestor of the two, where a node counts as a descendant of itself.

## Hints

1. Without an ordering there is no side to take, so the answer has to be assembled from what the children report.
2. A node reports itself when it is one of the two values, and reports nothing when its subtree holds neither.
3. The first node that hears a report from both sides is the answer, and any node that hears from one side passes that report up.

## The solution

```java
/**
 * 236. Lowest Common Ancestor of a Binary Tree.
 *
 * <p>Without the rule there is no side to take, so the answer is found from below: a node reports
 * itself when it is one of the two values, and the first node that hears from both sides is the
 * lowest common ancestor.</p>
 */
public final class Q236 {

    private Q236() {
    }

    /** The lowest node that holds both values below it, one of them possibly itself. */
    public static BstNode lowestCommonAncestor(BstNode root, int p, int q) {
        if (root == null || root.value == p || root.value == q) {
            return root;
        }
        BstNode left = lowestCommonAncestor(root.left, p, q);
        BstNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}
```

## What it costs

Every node is visited once, because no subtree can be ruled out without the ordering rule. The time is the size of the tree and the space is the depth of the recursion.

## On the official examples

- The values five and one answer three, the root of the judge's tree.
- The values five and four answer five, because five is an ancestor of four.
- The values one and two in the two-node tree answer one.

## What to watch

- Adding a parent pointer, which the tree does not have.
- Comparing values rather than nodes, which answers for a value that appears twice in a general tree.
- Reporting a found value as if the other value existed, when the judge guarantees both do and a missing one would return the node that was found.

## Where to read next

[235](../solutions/lowest-common-ancestor-of-a-binary-search-tree-235.md) is the same question with the rule that makes it cheap.

![Diagram: the report comes from below](../diagrams/lca-solution-236.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A node reports itself] --> B[Collect from both sides]
  B --> C[Two reports: this is the answer]
  C --> D[One report: pass it up]
```

</details>
