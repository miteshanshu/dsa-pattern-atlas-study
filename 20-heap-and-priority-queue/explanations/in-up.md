[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the walk goes up

## A new value is always a leaf

The array is complete, so the next free slot is the last position of the last level, which has no children. Nothing below a leaf can break the rule, so the only pair worth checking is the value and its parent.

| Question | Answer |
| --- | --- |
| Can a child of the new value break the rule | no, because a new value has no children |
| Can the new value break the rule with its parent | yes, if the parent is larger |
| Which pair does the repair check | only that one, then the same question one level up |

## What the swap does to the rest of the tree

A swap with the parent moves the value up and the parent down into the slot the value left. The parent was no larger than the value's siblings, because it was already a parent in a heap, so putting it into a leaf's slot cannot break anything below. That is why the walk never has to look at the other subtree.

## The counts on the lesson stream

| Push | Comparisons | Swaps | What happened |
| --- | --- | --- | --- |
| 50 | 0 | 0 | the heap was empty |
| 30 | 1 | 1 | one level up |
| 70 | 1 | 0 | the parent was smaller |
| 20 | 2 | 2 | two levels up |
| 40 | 1 | 0 | the parent was smaller |
| 60 | 2 | 1 | one level up after a stop |
| 80 | 1 | 0 | the parent was smaller |

Every push compares one pair per level it touches, and the number of swaps is the number of levels it actually climbed. That is why the counts differ even when the comparisons are the same.

![Diagram: only one path can be wrong](../diagrams/in-up.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A new value is always a leaf] --> B[Only its path to the root can be wrong]
  B --> C[So the repair walks up and never down]
  C --> D[The other subtrees are untouched]
  D --> E[One comparison per level]
```

</details>

## Where to read next

- [What a push costs](in-cost.md)
- [Insert, remove or build](../comparisons/in-forms.md)
- [The row that teaches the push](../notes/03-heap-insertion.md)
