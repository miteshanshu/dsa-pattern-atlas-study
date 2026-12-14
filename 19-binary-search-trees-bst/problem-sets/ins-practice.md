[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: insert, then count the orders

Both problems are free on the judge. The first is the insert itself, and the second asks how many arrival orders build the same tree.

## 701. Insert into a Binary Search Tree

Insert one value and return the root. The new value arrives as a leaf on the empty reference where the descent stopped, and the root only changes when the tree was empty.

- Difficulty: Medium.
- What it teaches: the insert is a search that fails, and the parent is the last node compared.
- What to watch: the answer is the root of the whole tree, not the new node.

## 1569. Number of Ways to Reorder Array to Get Same BST

The first value of a stream is always the root, so every reordering that keeps the same tree must keep that root first and keep the relative order of the values that go left and the values that go right. The left and right sequences can then interleave freely, which is a choice count.

- Difficulty: Hard.
- What it teaches: the arrival order decides the shape, so counting the orders that agree counts the shapes that can be built.
- What to watch: the original order is one of the counted ones and has to be removed, and the count is taken modulo a prime.

## The order to try them

1. Read [the note](../notes/03-insert-in-bst.md) and write both forms of the insert from memory.
2. Do 701 first, because it is the descent alone.
3. Do 1569 second, because it uses the same first-value-is-the-root fact that the insert relies on.
4. Compare both against the [ledger](../worked-examples/ins-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/ins-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Insert and return the root] --> B[The new value becomes a leaf]
  B --> C[Insertion order builds the shape]
  C --> D[Count the orders that agree]
  D --> E[Left and right interleave]
```

</details>

## Where to read next

[701](../solutions/insert-into-a-binary-search-tree-701.md) and [1569](../solutions/number-of-ways-to-reorder-array-to-get-same-bst-1569.md) each have three hints before their solution.
