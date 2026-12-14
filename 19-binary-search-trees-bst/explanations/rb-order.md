[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why the order is the part worth keeping

## Two things in one tree

A search tree is a set of values and a shape that holds them. The shape decides the height, and the order in order decides the values. A balance question says the shape is wrong and the values are right, so the order is what has to survive.

| Reading | What it is | What a rebuild does with it |
| --- | --- | --- |
| The order in order | the values, sorted | keeps it exactly |
| The order before | the shape, written down | replaces it |
| The links | who points at whom | replaces them |

## The chain, read and rebuilt

The chain is 1, 2, 3, 4, 5, 6 and 7.

| Step | What comes out |
| --- | --- |
| the order read | 1, 2, 3, 4, 5, 6, 7 |
| the middle taken | 4 |
| the two halves | 1, 2, 3 and 5, 6, 7 |
| the order before, rebuilt | 4, 2, 1, 3, 6, 5, 7 |
| the height | 3, where the chain was 7 |

The values are the same seven in the same increasing order, and only the shape changed.

## Why the rebuilt shape is the smallest possible

The middle of a range leaves two halves that differ by at most one, and each half is rebuilt the same way, so no shape of seven values can be shorter than three levels: a tree of two levels holds at most three values.

| Count | Smallest height | What the rebuild gives |
| --- | --- | --- |
| 3 | 2 | 2 |
| 7 | 3 | 3 |
| 15 | 4 | 4 |

## The mistakes the invariant catches

- Rebuilding by inserting the sorted values one at a time, which recreates a chain.
- Keeping the old links and only reordering the values, which is not possible when the value of a node never changes.
- Measuring the height after the rebuild and calling that balance, when the split already guarantees it.

![Diagram: why the order is kept](../diagrams/rb-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A tree is values plus a shape] --> B[The order in order keeps the values]
  B --> C[The shape is what a balance replaces]
  C --> D[The same values come back in the same order]
  D --> E[The chain of seven becomes height three]
```

</details>

## Where to read next

- [The cost of the rebuild](rb-cost.md)
- [Rebuild, rotate or insert in order](../comparisons/rb-forms.md)
- [The row that teaches the rebuild](../notes/18-balance-bst.md)
