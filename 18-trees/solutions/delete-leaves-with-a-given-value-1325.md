[Trees](../README.md) | [Repository root](../../README.md)

# 1325. Delete Leaves With a Given Value

## The statement

Given a binary tree and a target value, delete every leaf whose value is the target. Once a leaf is deleted, its parent may become a leaf of the target value, and that parent is deleted too, repeatedly, until nothing more can be removed.

## Hints

1. A node can only be judged after its children have been dealt with, which is postorder.
2. Returning nothing for a deleted node is enough: the caller simply stores the empty reference.
3. The repetition needs no loop, because the parent is checked after its children in the same pass.

## The solution

```java
public final class Q1325 {

    private Q1325() {
    }

    /** The tree with every leaf of the given value removed, repeatedly, until none is left. */
    public static PostNode removeLeafNodes(PostNode root, int target) {
        if (root == null) {
            return null;
        }
        root.left = removeLeafNodes(root.left, target);
        root.right = removeLeafNodes(root.right, target);
        if (root.left == null && root.right == null && root.value == target) {
            return null;
        }
        return root;
    }
}
```

## Why it is right

Each node is visited after both of its children have been cleaned, so by the time the test is made, a child that was removed has already left an empty reference. A node that is now a leaf of the target value is removed by returning nothing, and its parent is tested in turn, which is why one pass is enough for a cascade of removals.

## Cost

One visit per node, so the cost is linear, and the recursion is as deep as the tree is tall. No extra structure is needed, because the deletion is expressed by what the call returns.

## Edges

- `[1, 2, 3, 2, null, 2, 4]` with target two answers `[1, null, 3, null, 4]`, because the two becomes a leaf and goes as well.
- `[1, 3, 3, 3, 2]` with target three answers `[1, 3, null, null, 2]`.
- A single node equal to the target answers the empty tree.
- A single node that differs is kept, and a leaf that does not match is never removed.

![Diagram: clean, then judge](../diagrams/ps-solution-1325.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Clean the left child] --> B[Clean the right child]
  B --> C[If this node is now a matching leaf, drop it]
  C --> D[Otherwise keep it and return it]
```

</details>
