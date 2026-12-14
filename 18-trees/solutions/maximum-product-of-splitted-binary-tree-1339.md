[Trees](../README.md) | [Repository root](../../README.md)

# 1339. Maximum Product of Splitted Binary Tree

## The statement

Removing one edge splits a tree into two subtrees. Return the largest product of their sums, reduced modulo one billion and seven only at the end.

## Hints

1. A split is decided by the edge, so the two sums are the subtree's sum and the total minus it.
2. One pass reads every subtree's sum, and the total is the sum at the root.
3. Choose the best product on the full numbers, and reduce only the answer.

## The solution

```java
public final class Q1339 {

    private static long whole;
    private static long best;

    private Q1339() {
    }

    public static int maxProduct(DpNode root) {
        whole = sum(root);
        best = 0;
        gather(root);
        return (int) (best % 1000000007L);
    }

    private static long sum(DpNode node) {
        if (node == null) {
            return 0;
        }
        return node.value + sum(node.left) + sum(node.right);
    }

    private static long gather(DpNode node) {
        if (node == null) {
            return 0;
        }
        long below = node.value + gather(node.left) + gather(node.right);
        long product = below * (whole - below);
        if (product > best) {
            best = product;
        }
        return below;
    }
}
```

## Why it is right

Every edge separates a subtree from the rest, so the two parts of a split are exactly that subtree and everything else. Their sums are the subtree's sum and the total minus it, which is why one pass of subtree sums gives every candidate product. Taking the largest of them and reducing afterwards answers the question, and reducing first would compare remainders rather than products.

## Cost

Two passes over the nodes, one for the total and one for the sums, so the time is linear, and the extra space is the height for the recursion.

## Edges

- The first example answers one hundred and ten, from a subtree of eleven and a rest of ten.
- The second example answers ninety.
- Two nodes answer the product of their two values.
- The values are positive, so a larger sum always means a larger product for the same rest.

![Diagram: the best split](../diagrams/dp-solution-1339.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the total] --> B[Sum every subtree]
  B --> C[Multiply each by the rest]
  C --> D[Best first, then reduce]
```

</details>
