[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The cost of the build

## What the counts mean

The build makes one call per slot of the finished shape, and every value is read exactly once.

| Count | Lesson array | What it counts |
| --- | --- | --- |
| Values read | 5 | the length of the array |
| Nodes made | 5 | one per value |
| Recursive calls | 11 | twice the values plus one |
| Height | 3 | the depth of the recursion |

## Why the time is linear

Each value becomes one node and each range is split once, so the work is one step per value. Nothing is copied and nothing is searched: the array's order is the only thing the build uses, and it uses each value once.

## Why the space is the height

The only extra memory is the recursion, which is as deep as the tree is tall. For a sorted array that is the logarithm of the count, so the build costs almost nothing beyond the tree it returns.

## What the build does not do

It does not check that the array is sorted. A sequence that is not in order builds a shape of the same balanced form whose order in order is the sequence, which is not a search tree: the balance is a property of the shape, and the ordering is a property of the values.

![Diagram: the cost of the build](../diagrams/bal-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One read per value] --> B[One node per value]
  B --> C[Eleven calls for five values]
  C --> D[The space is the height]
  D --> E[The height is the logarithm of the count]
```

</details>

## Where to read next

- [Why the middle balances the tree](bal-middle.md)
- [The ledger of this row](../worked-examples/bal-ledger.md)
- [The row that teaches the build](../notes/17-sorted-array-to-bst.md)
