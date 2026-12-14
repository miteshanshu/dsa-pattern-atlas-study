[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 18. Balance BST

## The problem in one line

Read the tree in order, which gives its values sorted, then rebuild from the middle of that order and the tree comes back balanced with the smallest height its count allows.

## The order is the part worth keeping

A search tree is two things: the values in order, and the shape that holds them. Balancing keeps the first and throws the second away.

| Step | What it produces | What it costs |
| --- | --- | --- |
| Read in order | the values, sorted | one visit per node |
| Rebuild from the middle | a balanced shape | one node per value |
| The result | the same values, the smallest height | the whole order in space |

Nothing is searched and nothing is compared: the order already holds the answer, and the middle of each range keeps the two halves even.

## The lesson chain

The chain is 1, 2, 3, 4, 5, 6 and 7, which is the worst shape a search tree can take.

| Reading | Value |
| --- | --- |
| Height before | 7 |
| Height after | 3 |
| The order read | 1, 2, 3, 4, 5, 6, 7 |
| Nodes made | 7 |
| Recursive calls | 15 |
| The order before, after the rebuild | 4, 2, 1, 3, 6, 5, 7 |

The lesson tree of the chapter, 50, 30, 70, 20, 40, 60 and 80, is already balanced, so its height stays three and its shape stays as it was: the rebuild only changes a shape that was worse than the count requires.

## Rebuild or rotate

A rotation reading keeps the nodes and changes the pointers, so it costs no extra space and pays in the number of rotations. The rebuild reading throws the old shape away, so it costs the whole order in space and pays one pass.

| Reading | Extra space | What it touches |
| --- | --- | --- |
| Rebuild from the order | the whole order | every link, once |
| Rotations | none | only the links on the path |

The rebuild is the shorter answer to write and the easier one to prove, which is why it is the reading this row teaches; the rotation reading is the one to reach for when the tree is too large to copy.

## The code

```java
public BstNode rebalance() {
    order.clear();
    calls = 0;
    nodes = 0;
    collect(root);
    int[] values = new int[order.size()];
    for (int i = 0; i < values.length; i++) {
        values[i] = order.get(i);
    }
    return build(values, 0, values.length - 1);
}
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The whole rebalance | one visit per node, then one node per value | the order, plus the height |
| The height after | the smallest the count allows | nothing beyond the tree |

![Diagram: the order read and the tree rebuilt](../diagrams/18-balance-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the tree in order] --> B[The values come out sorted]
  B --> C[Rebuild from the middle]
  C --> D[The two halves differ by at most one]
  D --> E[The height is the smallest possible]
```

</details>

## Where to read next

- [Why the order is the part worth keeping](../explanations/rb-order.md)
- [The cost of the rebuild](../explanations/rb-cost.md)
- [Rebuild, rotate or insert in order](../comparisons/rb-forms.md)
- [The ledger of this row](../worked-examples/rb-ledger.md)
- [Practice route](../problem-sets/rb-practice.md)
- [The guide this row writes](../../patterns/inorder-balanced-reconstruction.md)
