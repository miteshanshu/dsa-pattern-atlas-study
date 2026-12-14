[Trees](../README.md) | [Repository root](../../README.md)

# 872. Leaf-Similar Trees

## The statement

Two binary trees are leaf-similar if their leaves, read from left to right, hold the same values. Given the roots of two trees, return true when they are leaf-similar.

## Hints

1. A leaf is a node with no children, so the walk records a value only at such a node.
2. Reading the left child before the right gives the leaves in left-to-right order.
3. Compare the two lists once both are built, or walk both trees at the same time and stop at the first difference.

## The solution

```java
public final class Q872 {

    private Q872() {
    }

    public static boolean leafSimilar(PostNode first, PostNode second) {
        return leaves(first).equals(leaves(second));
    }

    private static List<Integer> leaves(PostNode root) {
        List<Integer> found = new ArrayList<>();
        collect(root, found);
        return found;
    }

    private static void collect(PostNode node, List<Integer> found) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            found.add(node.value);
            return;
        }
        collect(node.left, found);
        collect(node.right, found);
    }
}
```

## Why it is right

The walk adds a value exactly at the nodes with no children, and it visits the left subtree before the right, so the list is the leaves in left-to-right order. Two trees are leaf-similar exactly when those two lists are equal, which is what the comparison asks.

## Cost

One visit per node of each tree, so the cost is linear in the two sizes, and the lists take as much space as there are leaves. Walking both trees together would use space proportional to the two heights instead.

## Edges

- The two official examples answer true and false.
- Two empty trees are leaf-similar, because both have no leaves.
- An empty tree and a single node are not, because one list is empty and the other is not.
- Two single nodes with the same value are leaf-similar.

![Diagram: compare the leaf lists](../diagrams/ps-solution-872.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the left child] --> B[Walk the right child]
  B --> C[Record the value if it is a leaf]
  C --> D[Compare the two lists]
```

</details>
