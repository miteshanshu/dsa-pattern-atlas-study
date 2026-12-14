[Trees](../README.md) | [Repository root](../../README.md)

# 951. Flip Equivalent Binary Trees

## The statement

A flip swaps the left and right subtrees of any node. Two trees are flip equivalent when some number of flips makes them equal.

## Hints

1. Compare the two roots, and answer true when both are empty and false when only one is.
2. Compare the values, because a flip never changes a value.
3. Try the aligned pairing and the crossed pairing, and answer true if either one holds.

## The solution

```java
public final class Q951 {

    private Q951() {
    }

    public static boolean flipEquiv(SymNode one, SymNode other) {
        if (one == null || other == null) {
            return one == other;
        }
        if (one.value != other.value) {
            return false;
        }
        return (flipEquiv(one.left, other.left) && flipEquiv(one.right, other.right))
                || (flipEquiv(one.left, other.right) && flipEquiv(one.right, other.left));
    }
}
```

## Why it is right

At each node the two trees must hold the same value, since a flip only moves subtrees. Below that node there are exactly two ways to pair the children: aligned, if no flip is made here, and crossed, if one is. A flip at a node is independent of the flips below it, so trying both pairings and accepting either covers every combination, and the empty pair is the base case that ends each branch.

## Cost

Every node of the smaller tree is compared at most a constant number of times per pairing, so the cost is linear in the nodes in the worst case, and the extra space is the height of the recursion.

## Edges

- The first example answers `true`, with flips at one, three and five.
- Two empty trees answer `true`, and one empty tree against one node answers `false`.
- Two trees with different root values answer `false` at once.

![Diagram: two pairings at every node](../diagrams/sym-solution-951.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values must match] --> B[Try the same pairing]
  B --> C[Try the crossed pairing]
  C --> D[Either one may succeed]
```

</details>
