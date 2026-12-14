[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The rule the array keeps

## One comparison per edge

The heap rule is stated over a parent and its children, and it is checked the same way: walk the array from index one, compare each value with its parent, and stop at the first parent that is larger.

| Check | What it means | What it does not say |
| --- | --- | --- |
| Parent no larger than child | the smallest value of a subtree is at its root | nothing about two siblings |
| Every index checked | the whole array is a heap | nothing about the order of the values |

The second column is why the check costs one pass: every index except the root has exactly one parent, so the pass makes one comparison per value and no more.

## What the rule buys

Because the smallest value of every subtree sits at the root of that subtree, the smallest value of the whole array sits at index zero. That is a weaker promise than sorting, and it is cheaper to keep: a sorted array would need every pair in order, and a heap needs one comparison per edge.

## Where the rule breaks on the lesson array

The lesson array is 50, 30, 70, 20, 40, 60, 80.

| Index | Value | Parent's value | Holds |
| --- | --- | --- | --- |
| 1 | 30 | 50 | no, so this is the first break |
| 2 | 70 | 50 | yes |
| 3 | 20 | 30 | no |
| 4 | 40 | 30 | yes |
| 5 | 60 | 70 | yes |
| 6 | 80 | 70 | yes |

Two breaks, at index 1 and index 3, and the check reports the first one. A repair from the root can only fix a break on its own path, which is why the row's repair leaves the array still broken.

![Diagram: the check and the first break](../diagrams/hp-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare each index with its parent] --> B[A parent larger than its child breaks the rule]
  B --> C[The first such index names the break]
  C --> D[Siblings are never compared]
  D --> E[So a heap is weaker than sorted order]
```

</details>

## Where to read next

- [One repair down a path](hp-repair.md)
- [The array rule or sorted order](../comparisons/hp-forms.md)
- [The row that states the rule](../notes/01-min-heap.md)
