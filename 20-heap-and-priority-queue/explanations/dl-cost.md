[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# What a removal costs

## One comparison per child on the path

A removal compares the moved value with its two children at each level, so it makes two comparisons per level while both children exist and one at the last node that has only a left child.

| Shape | Comparisons | Swaps |
| --- | --- | --- |
| The heap of seven, first removal | 4 | 2 |
| The heap of seven, last removal | 0 | 0 |
| A pair | 0 | 0 |

The counts are the same shape as the repair of the first row, because it is the same walk: what changed is where it starts, which is the root rather than an arbitrary index.

## Emptying the whole heap

Seven removals on the heap of seven cost 4, 4, 3, 2, 1, 0 and 0 comparisons, which is fourteen in total, and they give the values in order. That is a heap sort: a heap is built once and then emptied, and the values come out sorted.

| Reading | Work | What it produces |
| --- | --- | --- |
| One removal | the height | the smallest value, and a heap of the rest |
| Every removal | the count times the logarithm | the values in order |
| A push | the height | a heap with one more value |

## Why the array never moves

The removal copies one value and then swaps along one path, so no other value changes its index. That is what keeps the shape: the array is exactly as long as the heap, and every index still means the same node of the complete tree.

![Diagram: the logarithm per removal](../diagrams/dl-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One comparison per existing child on the path] --> B[The path is as long as the height]
  B --> C[The height is the logarithm of the count]
  C --> D[So a removal costs the logarithm]
  D --> E[And the array never moves]
```

</details>

## Where to read next

- [Why the last value fills the hole](dl-move.md)
- [A push, a removal or a build](../comparisons/dl-forms.md)
- [The ledger of this row](../worked-examples/dl-ledger.md)
