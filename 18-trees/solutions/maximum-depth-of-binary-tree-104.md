[Trees](../README.md) | [Repository root](../../README.md)

# 104. Maximum Depth of Binary Tree

## The statement

Given the root of a binary tree, return its maximum depth, which is the number of nodes along the longest path from the root down to the farthest leaf.

## Hints

1. A node's depth is one more than the deeper of its two subtrees.
2. An empty tree is zero deep, which is what stops the recursion.
3. A queue can answer the same question by counting how many levels it drains.

## The solution

```java
public final class Q104 {

    private Q104() {
    }

    public static int maxDepth(DepthNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
```

## Why it is right

Every node answers with the longest path below it, which is one plus the larger of its children's answers, and an empty subtree answers zero. By induction from the leaves up, the root's answer is the longest path in the tree, which is the depth the statement asks for.

## Cost

One visit per node, so the cost is linear. The extra space is the height of the tree, because the calls nest as deep as the tree goes.

## Edges

- `[3, 9, 20, null, null, 15, 7]` answers `3`.
- `[1, null, 2]` answers `2`, and the empty tree answers `0`.
- A single node answers `1`, not `0`.
- A chain answers its number of nodes.

![Diagram: empty, ask, add one](../diagrams/md-solution-104.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[An empty tree answers zero] --> B[Ask the left subtree]
  B --> C[Ask the right subtree]
  C --> D[Take the larger and add one]
  D --> E[Return it to the node above]
```

</details>
