[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 700. Search in a Binary Search Tree

## The statement

Given the root of a search tree and a value, return the node that holds it, with everything below it, or return nothing if no node holds it.

## Hints

1. Compare once per level and move to the side the rule names.
2. The node you stop on is the answer, because its own subtree comes with it.
3. A value that is not there ends at an empty reference, so the loop returns nothing.

## The solution

```java
public final class Q700 {

    private Q700() {
    }

    public static BstNode searchBST(BstNode root, int val) {
        BstNode node = root;
        while (node != null && node.value != val) {
            node = val < node.value ? node.left : node.right;
        }
        return node;
    }
}
```

## What it costs

One comparison per level, so the time is the depth of the tree and the extra space is a single reference. A balanced tree of `n` values costs the logarithm of `n`, and a chain costs `n`.

## On the official examples

- `[4, 2, 7, 1, 3]` asked for two answers `[2, 1, 3]`, which is the node and both of its children.
- The same tree asked for five answers nothing, because five belongs between four and seven and that reference is empty.

## What to watch

- Returning the value instead of the node, which drops the subtree the answer asks for.
- Comparing with the parent instead of the current node.
- Building the tree from a level-order array in the slot form: `[1, 3, 5]` in that form puts three on the left of one, which is not a search tree.

![Diagram: the subtree found](../diagrams/sr-solution-700.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare and move] --> B[Stop on a match]
  B --> C[Return that subtree]
  C --> D[A miss returns nothing]
  D --> E[Four values, two steps]
```

</details>

## Where to read next

[1305](../solutions/all-elements-in-two-binary-search-trees-1305.md) uses the order instead of a single path.
