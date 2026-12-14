[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 17. Sorted Array to BST

## The problem in one line

Values that are already in order build a height-balanced search tree by taking the middle of each range as its root, so the two halves are as even as the count allows.

## The middle does the balancing

A sorted sequence gives the tree away. The middle value has as many values below it as above it, so making it the root leaves two halves of nearly equal size, and recursing on each half gives two subtrees of nearly equal height.

| Step | What the range gives | What the recursion does |
| --- | --- | --- |
| take the middle | one value, two halves | make it the node |
| the left half | values below the node | recurse on it |
| the right half | values above the node | recurse on it |

The tree is balanced by construction rather than by repair, and every value is read once.

## The lesson array

The array is -10, -3, 0, 5 and 9.

| Reading | Value |
| --- | --- |
| The order before, lower middle | 0, -10, -3, 5, 9 |
| The order before, upper middle | 0, -3, -10, 9, 5 |
| The order in order | -10, -3, 0, 5, 9 |
| Values read | 5 |
| Recursive calls | 11 |
| Height | 3 |

Both choices of middle give a tree of height three, and both are accepted by the judge, which asks only for a height-balanced tree.

## Lower middle and upper middle

The two rules differ by one place, and on an odd count they can agree.

| Count | Lower middle | Upper middle |
| --- | --- | --- |
| 5 values | 0 becomes the root | 0 becomes the root |
| 7 values | 4 becomes the root | 4 becomes the root |
| the left half of five | -10 becomes a node | -3 becomes a node |

That last row is where the two trees part company: the printed example of the judge matches the upper middle, and the lower middle is accepted all the same.

## The code

```java
private BstNode build(int low, int high, boolean upper) {
    calls++;
    if (low > high) {
        return null;
    }
    int middle = upper ? (low + high + 1) / 2 : (low + high) / 2;
    BstNode node = new BstNode(values[middle]);
    nodes++;
    node.left = build(low, middle - 1, upper);
    node.right = build(middle + 1, high, upper);
    return node;
}
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| The whole build | one read per value | the height, for the recursion |
| The height | the logarithm of the count | nothing beyond the tree |

The calls are one per slot of the shape, so eleven for five values: five nodes and six empty ranges.

## The list form

A linked list cannot be indexed, so the shape is built from the count and the values are filled in afterwards, in the order the recursion visits the nodes. That is one pass over the list and the same tree, which is the second practice problem.

![Diagram: the middle that balances the tree](../diagrams/17-sorted-array-to-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The values are already in order] --> B[Take the middle of the range]
  B --> C[Make it the node]
  C --> D[Recurse on the left half]
  C --> E[Recurse on the right half]
  D --> F[Both halves differ by at most one]
  E --> F
```

</details>

## Where to read next

- [Why the middle balances the tree](../explanations/bal-middle.md)
- [The cost of the build](../explanations/bal-cost.md)
- [The array, the list and the insertion](../comparisons/bal-forms.md)
- [The ledger of this row](../worked-examples/bal-ledger.md)
- [Practice route](../problem-sets/bal-practice.md)
- [The guide this row reuses](../../patterns/divide-and-conquer-analysis.md)
