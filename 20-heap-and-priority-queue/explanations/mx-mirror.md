[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The rule turned round

## One word, two rules

The min heap says a parent is no larger than its children. The max heap says a parent is no smaller. Both are one comparison per edge, and both make the same promise about a subtree: the extreme value of the subtree is at its root.

| Rule | What the root holds | What breaks it |
| --- | --- | --- |
| A parent is no larger | the smallest value of the subtree | a parent larger than its child |
| A parent is no smaller | the largest value of the subtree | a parent smaller than its child |

## The same array under both rules

The lesson array is 50, 30, 70, 20, 40, 60, 80.

| Index | Value | Parent | Min heap | Max heap |
| --- | --- | --- | --- | --- |
| 1 | 30 | 50 | breaks | holds |
| 2 | 70 | 50 | holds | breaks |
| 3 | 20 | 30 | breaks | holds |
| 4 | 40 | 30 | holds | holds |
| 5 | 60 | 70 | holds | breaks |
| 6 | 80 | 70 | holds | breaks |

The min heap reports index 1 and the max heap reports index 2. Neither array is a heap under its own rule, and each rule is silent about the breaks the other one reports.

## Why the shape never changes

The shape of a complete tree is fixed by how many values there are, not by what they are, so the array indexes are the same under both rules. That is why the direction is a choice about comparisons and nothing else: no index moves, no field is added, and the same repair walks the same paths.

![Diagram: the same array under both rules](../diagrams/mx-mirror.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The min heap asks for a parent larger than its child] --> B[The max heap asks for a parent smaller than its child]
  B --> C[The same array can break one rule and hold the other]
  C --> D[The lesson array breaks at index one as a min heap]
  D --> E[And at index two as a max heap]
```

</details>

## Where to read next

- [The repair that moves the largest](mx-repair.md)
- [Two directions, one structure](../comparisons/mx-forms.md)
- [The row that states the rule](../notes/02-max-heap.md)
