[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one tree table

## The tree

```
        3
       / \
      2   3
       \    \
        3    1
```

## Up from the leaves

The leaf three returns taken three, skipped zero. The leaf one returns taken one, skipped zero.

Two has one child on the right. Taken, it is two plus that child's skipped value, which is two. Skipped, it takes the better of the child's two entries, which is three. So two returns two and three.

The right three has one child on the right. Taken, it is three plus one's skipped value, which is three. Skipped, it takes the better of one's entries, which is one. So it returns three and one.

The root has two children. Taken, it is three plus both children's skipped values, three and one, which is seven. Skipped, it takes the better of each child, three and three, which is six. The larger entry is seven, and that is the answer.

Five visits and five tables, one per node.

## The same walk counting coins

Take a different tree, three, zero, zero. Both leaves return minus one, because each needs a coin. The root adds the absolute values, one and one, so the count is two, and returns three minus one plus minus one plus minus one, which is zero.

Three visits and two moves, one for each edge that a coin crossed.

## The same answers from the array form

The robber tree as slots is `[3, 2, 3, gap, 3, gap, 1]`, and the array-form table gives seven. The coin tree is `[3, 0, 0]`, and the array-form count gives two.

## What the ledger proves

Both tables and the array form agree, and the counters say what each cost: one table per node and no subtree measured twice. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the tables combine](../diagrams/tdp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The leaves return their own tables] --> B[Each parent combines them]
  B --> C[The best haul is seven]
  C --> D[The coin tree needs two moves]
```

</details>
