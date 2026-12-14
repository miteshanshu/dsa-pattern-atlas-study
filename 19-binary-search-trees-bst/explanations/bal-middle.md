[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why the middle balances the tree

## What balance means here

A tree is height-balanced when every node's two subtrees differ in height by at most one. The build in this row never checks that: it produces it, because the value it picks has as many values below it as above.

| Range | Middle | Values below | Values above |
| --- | --- | --- | --- |
| 5 values | the third | 2 | 2 |
| 7 values | the fourth | 3 | 3 |
| 4 values | the second | 1 | 2 |

The worst a range can be is one value apart on the two sides, which is exactly what the balance rule allows.

## Why the height is logarithmic

Each call splits its range into two halves, so the depth of the recursion is the number of times a count can be halved before it reaches zero. That is the logarithm of the count, which is the smallest height a search tree of that many values can have.

| Values | Height |
| --- | --- |
| 5 | 3 |
| 7 | 3 |
| 15 | 4 |

## Why two middles both work

When a range has an even count there is no exact middle, so the build has to choose one of the two central values. Either choice leaves halves that differ by one, which the balance rule allows.

| Choice | Left half of 5 | The tree it builds |
| --- | --- | --- |
| lower middle | -10 becomes a node | 0, -10, -3, 5, 9 |
| upper middle | -3 becomes a node | 0, -3, -10, 9, 5 |

The judge accepts both, and its printed example matches the upper middle. That is worth saying out loud, because a learner who compares their answer with the printed one will otherwise think the lower middle is wrong.

## The mistakes the invariant catches

- Copying the halves instead of passing two indexes, which makes the work quadratic.
- Taking the first value of the range as the node, which builds a chain and throws the balance away.
- Recursing on the middle value itself, which never shrinks the range and never ends.
- Comparing the height of the two sides after the build and calling that balancing, when the build already guarantees it.

![Diagram: why the middle balances the tree](../diagrams/bal-middle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The middle has as many values below as above] --> B[The two halves differ by at most one]
  B --> C[Each call halves the range]
  C --> D[The depth is the logarithm of the count]
  D --> E[The tree is balanced by construction]
```

</details>

## Where to read next

- [The cost of the build](bal-cost.md)
- [The array, the list and the insertion](../comparisons/bal-forms.md)
- [The row that teaches the build](../notes/17-sorted-array-to-bst.md)
