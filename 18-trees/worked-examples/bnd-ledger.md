[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one outline

## The tree

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

## The three parts

The root is added first, so the boundary starts with one.

The left edge starts at two. Two is not a leaf, so it is added, and the walk moves to its left child, four, which is a leaf, so the edge stops. The left part is two.

The leaf walk visits four, five and six in that order and adds all three, because each has no children.

The right edge starts at three. Three is not a leaf, so it is added, and the walk moves to its right child, six, which is a leaf, so the edge stops. Reversed, the right part is three.

## The answer

The boundary is one, two, four, five, six, three. One left step, three leaves and one right step, six values for six nodes, so nothing is repeated and nothing is missing.

## The same walk on two other questions

The right view of the same tree is one, three, six, because six is the only node on the deepest row and three is the rightmost of the second. The bottom left is four, the leftmost node of the deepest row.

## The same answers from the array form

The tree as slots is `[1, 2, 3, 4, 5, gap, 6]`, and the array-form walk gives the same boundary, the same right view and the same bottom left.

## What the ledger proves

The three parts and the array form agree, and the counters say what the walk cost: one appearance per node. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the outline](../diagrams/bnd-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One is the root] --> B[Two is the left edge]
  B --> C[Four, five and six are the leaves]
  C --> D[Three closes the right edge]
```

</details>
