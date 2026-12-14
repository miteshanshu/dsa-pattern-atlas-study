[Trees](../README.md) | [Repository root](../../README.md)

# 1457. Pseudo-Palindromic Paths in a Binary Tree

## The statement

A binary tree holds digits from one to nine. A root-to-leaf path is pseudo-palindromic when some rearrangement of its digits reads the same both ways. Return how many root-to-leaf paths are pseudo-palindromic.

## Hints

1. A rearrangement is a palindrome exactly when at most one digit appears an odd number of times.
2. Carry the odd counts down the path, one bit per digit, and flip the bit of the node you are on.
3. At a leaf, count the set bits: one or none means the path passes.

## The solution

```java
public final class Q1457 {

    private Q1457() {
    }

    public static int pseudoPalindromicPaths(RunNode root) {
        if (root == null) {
            return 0;
        }
        return descend(root, 0);
    }

    private static int descend(RunNode node, int mask) {
        int next = mask ^ (1 << node.value);
        if (node.left == null && node.right == null) {
            return Integer.bitCount(next) <= 1 ? 1 : 0;
        }
        int found = 0;
        if (node.left != null) {
            found += descend(node.left, next);
        }
        if (node.right != null) {
            found += descend(node.right, next);
        }
        return found;
    }
}
```

## Why it is right

The mask holds one bit per digit, set when that digit has been seen an odd number of times on the path. Flipping the current digit's bit keeps that true for the extended path, and passing the mask by value means each branch works on its own copy.

A palindrome may have at most one digit with an odd count, so a leaf passes exactly when the mask has at most one set bit. Every root-to-leaf path reaches exactly one leaf, so adding the passing leaves counts the passing paths.

## Cost

One visit per node, so the cost is linear in the nodes, and the extra space is the height of the tree. The mask is one integer, so it adds nothing per level.

## Edges

- `[2, 3, 1, 3, 1, null, 1]` answers `2`.
- `[2, 1, 1, 1, 3, null, null, null, null, null, 1]` answers `1`.
- `[9]` answers `1`, because a single digit is its own palindrome.
- The empty tree answers `0`, and two equal digits on a path answer `1`.

![Diagram: the parity mask](../diagrams/run-solution-1457.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry a parity mask] --> B[Flip this digit's bit]
  B --> C[At a leaf count the bits]
  C --> D[One or none passes]
```

</details>
