[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap sort or another sort

## The four sorts of the chapter's neighbours

| Sort | Extra space | Worst case |
| --- | --- | --- |
| insertion | none | the count squared |
| merge | a second array | the count times the logarithm |
| quick | none | the count squared |
| heap | none | the count times the logarithm |

Heap sort is the only one of the four that promises the logarithm bound and asks for no second array. Merge sort keeps the bound and pays the space; insertion sort keeps the space and pays the bound; quick sort keeps both on average and loses the bound in the worst case.

## What heap sort gives up

It is not stable: two equal values can come out in either order, because the swap that places the largest value jumps it over everything in between. It also reads and writes memory far apart, since a repair jumps from a parent to a child rather than walking neighbours, which is why it is slower in practice than a merge sort of the same values on a machine with caches.

| Question | Reading |
| --- | --- |
| Order matters for equal keys | a stable sort |
| No extra array allowed | heap sort |
| Only the first k values wanted | take k from a heap |
| Values nearly in order | insertion sort |

## The two directions

| Heap | Array comes out |
| --- | --- |
| max heap | smallest first |
| min heap | largest first |

Both are the same code with the comparison reversed, and the chapter uses the max heap because ascending order is what the practice problems want.

![Diagram: what heap sort keeps and gives up](../diagrams/hs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Heap sort needs no second array] --> B[And it stays inside the logarithm bound]
  B --> C[But equal values may come out in either order]
  C --> D[And its reads jump between parent and child]
  D --> E[So a merge sort is often faster in practice]
```

</details>

## Where to read next

- [What the sort costs](../explanations/hs-cost.md)
- [Why the two phases fit together](../explanations/hs-two-phases.md)
- [The row that teaches the sort](../notes/06-heap-sort.md)
