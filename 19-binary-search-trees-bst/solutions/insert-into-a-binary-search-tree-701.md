[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 701. Insert into a Binary Search Tree

## The statement

Given the root of a search tree and a value that is not in it, insert the value and return the root of the tree.

## Hints

1. Follow the rule down: smaller goes left, larger goes right.
2. Stop at the first empty reference, because that is the only place the value can go.
3. The root changes only when the tree was empty.

## The solution

```java
public final class Q701 {

    private Q701() {
    }

    public static BstNode insertIntoBST(BstNode root, int val) {
        if (root == null) {
            return new BstNode(val);
        }
        BstNode node = root;
        while (true) {
            if (val < node.value) {
                if (node.left == null) {
                    node.left = new BstNode(val);
                    return root;
                }
                node = node.left;
            } else {
                if (node.right == null) {
                    node.right = new BstNode(val);
                    return root;
                }
                node = node.right;
            }
        }
    }
}
```

## What it costs

One comparison per level, so the time is the depth of the tree and the extra space is one reference. A chain costs as many comparisons as it is tall.

## On the official examples

- `[4, 2, 7, 1, 3]` with five compares four, then seven, and hangs five on seven's empty left link, giving `[4, 2, 7, 1, 3, 5]`.
- `[40, 20, 60, 10, 30, 50, 70]` with twenty-five compares forty, twenty and thirty, and hangs twenty-five on thirty's empty left link.

## What to watch

- Returning the new node instead of the root, which loses the tree.
- Comparing with the parent rather than the current node, which sends a value down the wrong side.
- Treating a value that is already there as an insert, which would break the rule for one of its sides.

![Diagram: five lands under seven](../diagrams/ins-solution-701.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Descend from the root] --> B[Stop at an empty link]
  B --> C[Hang the new node]
  C --> D[Return the same root]
  D --> E[Five lands under seven]
```

</details>

## Where to read next

[1569](../solutions/number-of-ways-to-reorder-array-to-get-same-bst-1569.md) counts the orders that build one tree.
